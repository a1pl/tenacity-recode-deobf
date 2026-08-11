package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.network.SendPacketEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AntiDesync extends Module {
    private int f2549;
    private static int f2550;
    private transient int f2551;
    private static String f2552 = ByteBuffer.wrap(m2631()).asCharBuffer().toString();
    private static String[] f2553 = new String[19];

    public AntiDesync() {
        super("AntiDesync", Category.MISC, "pervents desync client side");
        int var7 = 1618220717 ^ 1677292388;
        
        String var2 = "AntiDesync";
        Category var3 = Category.MISC;
        String var4 = "pervents desync client side";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 55872737:
                    var7 = 1128691514 ^ var7;
                case 1451333413:
                    var7 = 945987535 ^ 1984534062 ^ Integer.parseInt("249568018");
                    this.f2551 = 926103489 ^ f2550;
                    var7 = 1806267568 ^ var7;
                    var7 = 617125589 ^ var7;
                    return;
                case 761738672:
                default:
                    throw new RuntimeException();
                case 1833739155:
            }
        }
    }

    @Override
    public void onPacketSendEvent(SendPacketEvent par0) {
        int var12 = 2026773787 ^ 359093742 ^ 973111565;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1118941246) {
            var12 ^= 1514961171;
            SendPacketEvent var2 = par0;
            Packet var4 = var2.getPacket();
            byte var5 = var4 instanceof C09PacketHeldItemChange;
            if (var5 != (233156843 ^ var12)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1865254744) {
                    var12 ^= 1849392472;
                    AntiDesync var6 = this;
                    SendPacketEvent var3 = par0;
                    Packet var7 = var3.getPacket();
                    C09PacketHeldItemChange var8 = (C09PacketHeldItemChange)var7;
                    int var9 = var8.getSlotId();
                    var6.f2549 = var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 519466395) {
                        var12 = 2062662596 ^ var12;
                        return;
                    }
                }
            } else {
                label46:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                        case 183307042:
                            var12 = 348833436 ^ var12;
                            return;
                        case 705638820:
                            break;
                        case 948679098:
                            return;
                        case 992626077:
                        default:
                            break label46;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 519466395) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1749457933 ^ var12)) {
                int var10000 = 1480378836 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1865254744
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1722915205 ^ var12)) {
                    var10000 = 1957307019 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1118941246
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2078756369 ^ var12)) {
                        var10000 = 1321582439 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -914639944
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (108924757 ^ var12)) {
                            var10000 = 409745457 ^ var12;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onMotionEvent(Location par0) {
        int var20;
        label81: {
            var20 = 1831006482 ^ 660666103 ^ 973111565;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -2112604349) {
                var20 ^= 1328414239;
                AntiDesync var2 = this;
                int var5 = var2.f2549;
                Minecraft var3 = mc;
                EntityPlayerSP var9 = var3.thePlayer;
                InventoryPlayer var10 = var9.inventory;
                int var11 = var10.currentItem;
                if (var5 != var11) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -75774023) {
                        var20 = 1193749966 ^ var20;
                        AntiDesync var6 = this;
                        int var7 = var6.f2549;
                        byte var12 = (byte)(-2018006330 ^ var20);
                        if (var7 == var12) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                    case 151805270:
                                        var20 = 699385629 ^ var20;
                                        return;
                                    case 1043205720:
                                        break;
                                    case 1336974982:
                                    default:
                                        break label81;
                                    case 1600158879:
                                        return;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1035818549) {
                            break label81;
                        }

                        var20 = 320007347 ^ var20;
                        Minecraft var4 = mc;
                        EntityPlayerSP var13 = var4.thePlayer;
                        InventoryPlayer var14 = var13.inventory;
                        int var15 = var14.currentItem;
                        C09PacketHeldItemChange var8 = new C09PacketHeldItemChange(var15);
                        PacketUtils.sendPacketNoEvent(var8);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1523960915) {
                            var20 = 985476014 ^ var20;
                            return;
                        }
                    }
                } else {
                    label72:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                            case 182961457:
                                var20 = 1854466771 ^ var20;
                                return;
                            case 605959429:
                            default:
                                break label72;
                            case 1075982420:
                                break;
                            case 2043072842:
                                return;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -2112604349) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (724916942 ^ var20)) {
                    int var10000 = 1705307963 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1523960915
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (22112154 ^ var20)) {
                        var10000 = 991192972 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -75774023
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1347760574 ^ var20)) {
                            var10000 = 631968170 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1891856094
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (181071441 ^ var20)) {
                                var10000 = 273583906 ^ var20;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1035818549) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != (299249980 ^ var20));

        int var26 = 2514017 ^ var20;
        throw new RuntimeException("double");
    }

    static {
        f2553[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2553[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2553[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2553[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2553[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2553[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2553[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2553[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2553[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2553[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2553[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2553[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2553[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2553[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2553[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2553[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2553[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2553[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2553[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(8598244697525627564L).nextInt();
        f2550 = -868995960 ^ var3;
    }

    public static String gorlzzbmwy(byte[] par0, int par1) {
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
        String var29 = f2552;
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

    private static byte[] m2631() {
        return new byte[0];
    }
}
