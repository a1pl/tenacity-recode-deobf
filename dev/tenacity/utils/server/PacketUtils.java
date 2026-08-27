package dev.tenacity.utils.server;
import dev.tenacity.utils.Utils;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.Packet;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.login.client.C00PacketLoginStart;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.network.status.client.C01PacketPing;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class PacketUtils implements Utils {
    private static final PacketUtils.DirectionalBlockage f2141;
    private static final PacketUtils.DirectionalBlockage f2142;
    private static int f2143;
    private transient int f2144;
    private static byte[] f2145 = m2155();
    private static String[] f2146 = new String[15];

    private PacketUtils() {
        super();
        int var4 = 1125578727 ^ 1476908251;
        
        
        var4 = 992069845 ^ var4;
        var4 = 1486448341 ^ 76689702 ^ Integer.parseInt("2084289562");
        this.f2144 = 1763230336 ^ f2143;
        var4 = 1167395314 ^ var4;
    }

    public static void sendPacket(Packet<?> par0) {
        int var9 = 233088325 ^ 598833174 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1308563389) {
            var9 = 938828797 ^ var9;
            Minecraft var1 = mc;
            NetHandlerPlayClient var3 = var1.getNetHandler();
            if (var3 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 229373866) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 229373866) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1199288677 ^ var9)) {
                            int var15 = 1511224298 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -224499806
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1061235053 ^ var9)) {
                                var15 = 197488416 ^ var9;
                                throw new RuntimeException();
                            }
                        }
                    }
                }

                var9 = 1647417284 ^ var9;
                Minecraft var4 = mc;
                NetHandlerPlayClient var5 = var4.getNetHandler();
                NetworkManager var6 = var5.getNetworkManager();
                Packet var2 = par0;
                var6.sendPacket(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 472336777) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 472336777) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1034540909 ^ var9));

                    int var14 = 1213515473 ^ var9;
                    throw new IOException("double");
                }

                var9 = 2111251909 ^ var9;
            } else {
                var9 = 535212545 ^ var9;
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1308563389) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (27638228 ^ var9));

            int var10000 = 1278215344 ^ var9;
            throw new IllegalAccessException("double");
        }
    }

    public static void sendPacketNoEvent(Packet<?> par0) {
        int var9 = 424675073 ^ 1615812110 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 139758241) {
            var9 = 1745528721 ^ var9;
            Minecraft var1 = mc;
            NetHandlerPlayClient var3 = var1.getNetHandler();
            if (var3 == null) {
                var9 = 1675849181 ^ var9;
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1208071722) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1208071722) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (661454756 ^ var9));

                int var15 = 1955772325 ^ var9;
                throw new IOException("double");
            }

            var9 = 562508284 ^ var9;
            Minecraft var4 = mc;
            NetHandlerPlayClient var5 = var4.getNetHandler();
            NetworkManager var6 = var5.getNetworkManager();
            Packet var2 = par0;
            var6.sendPacketWithoutEvent(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1144535499) {
                var9 = 1113873441 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1144535499) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1164694805 ^ var9)) {
                int var10000 = 262847024 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1461377217
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1915528386 ^ var9)) {
                    var10000 = 896699728 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 139758241
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2114912367 ^ var9)) {
                        var10000 = 1325739099 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static PacketUtils.BlockHandle blockOutbound(Object par0, int par1, Predicate<Packet<?>> par2) {
        int var10 = 868917262 ^ 745193819 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1034750066) {
            var10 = 218188383 ^ var10;
            PacketUtils.DirectionalBlockage var3 = f2141;
            Object var4 = par0;
            int var5 = par1;
            Predicate var6 = par2;
            return PacketUtils.DirectionalBlockage.access$100(var3, var4, var5, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1034750066) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2146882943 ^ var10)) {
                int var10000 = 358266509 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1437031050
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1708327974 ^ var10)) {
                    var10000 = 1491084655 ^ var10;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static PacketUtils.BlockHandle blockInbound(Object par0, int par1, Predicate<Packet<?>> par2) {
        int var10 = 1292093914 ^ 247402475 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -582470832) {
            var10 = 538559972 ^ var10;
            PacketUtils.DirectionalBlockage var3 = f2142;
            Object var4 = par0;
            int var5 = par1;
            Predicate var6 = par2;
            return PacketUtils.DirectionalBlockage.access$100(var3, var4, var5, var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -582470832) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1302137390 ^ var10)) {
                int var10000 = 170959799 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -578413455
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (98470900 ^ var10)) {
                    var10000 = 1288180804 ^ var10;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static boolean offerOutbound(Packet<?> par0) {
        int var6 = 878088341 ^ 87871237 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1274871387) {
            var6 = 704537701 ^ var6;
            PacketUtils.DirectionalBlockage var1 = f2141;
            Packet var2 = par0;
            return PacketUtils.DirectionalBlockage.access$200(var1, var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 68148594) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (542375484 ^ var6)) {
                int var10000 = 775975608 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1274871387
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1041142543 ^ var6)) {
                    var10000 = 1836969344 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    public static boolean offerInbound(Packet<?> par0) {
        int var6 = 1155938408 ^ 1263604410 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1122544566) {
            var6 = 2012195569 ^ var6;
            PacketUtils.DirectionalBlockage var1 = f2142;
            Packet var2 = par0;
            return PacketUtils.DirectionalBlockage.access$200(var1, var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 40502209) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (939305246 ^ var6)) {
                int var10000 = 139844120 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1122544566
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1285873443 ^ var6)) {
                    var10000 = 1036151661 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static void reset() {
        int var4 = 1291733355 ^ 1790586532 ^ 1477820507;
        var4 = 71713384 ^ var4;
        PacketUtils.DirectionalBlockage var0 = f2141;
        PacketUtils.DirectionalBlockage.access$300(var0);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -792776733) {
            var4 ^= 1924975427;
            PacketUtils.DirectionalBlockage var1 = f2142;
            PacketUtils.DirectionalBlockage.access$300(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1163490808) {
                var4 = 380405103 ^ var4;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -264413568) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (312639044 ^ var4)) {
                int var10000 = 7337090 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1163490808
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1239435313 ^ var4)) {
                    var10000 = 1047940344 ^ var4;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -792776733
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1269359746 ^ var4)) {
                        var10000 = 135539095 ^ var4;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static boolean isPacketValid(Packet<?> par0) {
        int var14;
        label183: {
            label164: {
                label184: {
                    var14 = 243122029 ^ 1826997739 ^ 1477820507;
                    label138:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -730999063) {
                        var14 = 655040214 ^ var14;
                        Packet var1 = par0;
                        byte var2 = (byte)((var1 instanceof C00PacketLoginStart) ? 1 : 0);
                        if (var2 == (495363083 ^ var14)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -332062632) {
                                break label164;
                            }

                            var14 ^= 1562665966;
                            Packet var3 = par0;
                            byte var4 = (byte)((var3 instanceof C00Handshake) ? 1 : 0);
                            if (var4 == (1084409829 ^ var14)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 85344042) {
                                    break label184;
                                }

                                var14 ^= 1894638337;
                                Packet var5 = par0;
                                byte var6 = (byte)((var5 instanceof C00PacketServerQuery) ? 1 : 0);
                                if (var6 == (810493156 ^ var14)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2105989343) {
                                        break label184;
                                    }

                                    var14 ^= 1626585415;
                                    Packet var7 = par0;
                                    byte var8 = (byte)((var7 instanceof C01PacketPing) ? 1 : 0);
                                    if (var8 == (1354538403 ^ var14)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2048594662) {
                                            break label183;
                                        }

                                        var14 ^= 970735577;
                                        byte var9 = (byte)(1767940731 ^ var14);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1258623955) {
                                            break label184;
                                        }

                                        var14 = 1767841985 ^ var14;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 3902128) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var13) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                                case 33297880:
                                                    var14 = 1237291755 ^ var14;
                                                    break;
                                                case 2103422360:
                                                    var14 = m2156(var14, 1177282019);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1275101826) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -801676125) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14)
                                                        == (1512291724 ^ var14)) {
                                                        int var18 = 126444539 ^ var14;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1275101826
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14)
                                                                == (2048303389 ^ var14)) {
                                                            var18 = 1853590260 ^ var14;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                                case 241718811:
                                                    var14 = 864484548 ^ var14;
                                                    return (var9 != 0);
                                                case 1262254741:
                                                    break;
                                                case 1277789561:
                                                default:
                                                    break label138;
                                                case 1510214690:
                                                    return (var9 != 0);
                                            }
                                        }
                                    }

                                    label154:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                            case 208478679:
                                                var14 ^= 606157164;
                                                break label154;
                                            case 372988738:
                                            default:
                                                break label164;
                                            case 1561397322:
                                                break label154;
                                            case 1859648077:
                                        }
                                    }
                                } else {
                                    label127:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var14)) {
                                            case 228157238:
                                                var14 ^= 1154646059;
                                            case 662794578:
                                                break label127;
                                            case 1158458391:
                                                break;
                                            case 1622346633:
                                            default:
                                                break label183;
                                        }
                                    }
                                }
                            } else {
                                var14 ^= 876569386;
                            }
                        } else {
                            var14 = m2156(var14, 1763377348);
                        }

                        byte var27 = (byte)(1956488399 ^ var14);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1527961989) {
                            var14 = 245057627 ^ var14;
                            return (var27 != 0);
                        }
                        break label184;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -730999063) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (878716577 ^ var14));

                    int var10000 = 350198697 ^ var14;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2105989343) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (345953859 ^ var14)) {
                        int var22 = 2143273979 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1527961989
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (114506653 ^ var14)) {
                            var22 = 1231851289 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 33297880
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1946731685 ^ var14)) {
                                var22 = 1595842282 ^ var14;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 85344042
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1925333511 ^ var14)) {
                                    var22 = 2030207173 ^ var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1258623955
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1818051017 ^ var14)) {
                                        var22 = 1412010140 ^ var14;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -332062632) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1880361426 ^ var14));

            int var21 = 1568756431 ^ var14;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2048594662) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (552425286 ^ var14));

        int var20 = 544624855 ^ var14;
        throw new RuntimeException("double");
    }

    private static void m2154(boolean par0, Packet<?> par1) {
        int var15 = 1020382266 ^ 2130048905 ^ 1477820507;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -779100352) {
            var15 = 1373340915 ^ var15;
            Minecraft var2 = mc;
            NetHandlerPlayClient var4 = var2.getNetHandler();
            if (var4 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1599338714) {
                    var15 = 895310140 ^ var15;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1599338714) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (556098359 ^ var15));

                    int var33 = 452483805 ^ var15;
                    throw new IllegalAccessException("double");
                }
            } else {
                var15 = 650093028 ^ var15;
                byte var5 = (byte)((par0) ? 1 : 0);
                if (var5 != (1834344191 ^ var15)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1789851643) {
                        var15 = 1338464085 ^ var15;
                        Minecraft var6 = mc;
                        NetHandlerPlayClient var7 = var6.getNetHandler();
                        NetworkManager var8 = var7.getNetworkManager();
                        Packet var3 = par1;
                        var8.sendPacketDirect(var3);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 345263441) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 345263441) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1995613159 ^ var15));

                            int var27 = 911124724 ^ var15;
                            throw new RuntimeException("double");
                        }

                        var15 = m2156(var15, 460414829);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 2705858) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var16) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                case -820070855:
                                    var15 = m2156(var15, 889602239);
                                    break;
                                case -191841864:
                                    var15 = 309821775 ^ var15;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1730982848) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1316313775) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (806541697 ^ var15)) {
                                        int var25 = 1859592572 ^ var15;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1730982848
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (14720986 ^ var15)) {
                                            var25 = 1923754245 ^ var15;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var15 = m2156(var15, 987022034);
                            return;
                        }
                    }
                } else {
                    var15 = m2156(var15, 1319331703);
                    Minecraft var9 = mc;
                    NetHandlerPlayClient var10 = var9.getNetHandler();
                    NetworkManager var11 = var10.getNetworkManager();
                    Packet var12 = par1;
                    var11.processPacketDirect(var12);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 532008001) {
                        var15 = 365423906 ^ var15;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -191841864) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1598551655 ^ var15)) {
                        int var28 = 1419121133 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 532008001
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1731954792 ^ var15)) {
                            var28 = 208968538 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1789851643
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (36329982 ^ var15)) {
                                var28 = 2088295507 ^ var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -820070855
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (883147873 ^ var15)) {
                                    var28 = 319969222 ^ var15;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -172412613
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1026468702 ^ var15)) {
                                        var28 = 650756022 ^ var15;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -779100352) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1572548401 ^ var15));

            int var10000 = 1467354577 ^ var15;
            throw new RuntimeException("double");
        }
    }

    static {
        f2146[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2146[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2146[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2146[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2146[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2146[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2146[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2146[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2146[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2146[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2146[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2146[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2146[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2146[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2146[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var11 = 1901276288 ^ 1589124171 ^ Integer.parseInt("2084289562");
        int var8 = new Random(-4792685100793785341L).nextInt();
        f2143 = 195872636 ^ var8;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1635490166) {
            var11 = 48729315 ^ var11;
            byte var1 = (byte)(1362559027 ^ var11);
            Object var2 = null;
            PacketUtils.DirectionalBlockage var0 = new PacketUtils.DirectionalBlockage((var1 != 0), var2);
            f2141 = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1984429678) {
                var11 = 1003151330 ^ var11;
                byte var4 = (byte)(1795022800 ^ var11);
                Object var5 = null;
                PacketUtils.DirectionalBlockage var3 = new PacketUtils.DirectionalBlockage((var4 != 0), var5);
                f2142 = var3;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1984429678) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (890538626 ^ var11));

                int var15 = 505976170 ^ var11;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1475280515) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1158881249 ^ var11)) {
                    int var10000 = 1013016337 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1635490166
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1029378573 ^ var11)) {
                        var10000 = 765578496 ^ var11;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String sxrlccnesx(byte[] par0, int par1) {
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
            byte[] var27 = f2145;
            int var31 = var7;
            byte[] var34 = f2145;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2155() {
        return new byte[]{
            70, 84, 110, 25, 84, 17, 25, 83, 123, 54, 117, 38, 103, 29, 39, 8, 42, 81, 84, 1, 97, 45, 108, 60, 2, 93
        };
    }

    private static int m2156(int par0, int par1) {
        return par0 ^ par1;
    }

    public static final class BlockHandle {
        private PacketUtils.DirectionalBlockage f408;
        private Object f409;
        private int f410;
        private Predicate<Packet<?>> f411;
        private boolean f412;
        private static int f413;
        private transient int f414;
        private static byte[] f415 = m284();
        private static String[] f416 = new String[15];

        private BlockHandle(PacketUtils.DirectionalBlockage par0, Object par1, int par2, Predicate<Packet<?>> par3) {
        super();
            int var18 = 1575855301 ^ 2016403651;
            
            

            label25:
            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                    case 153634313:
                        var18 = 474506509 ^ var18;
                    case 1521227655:
                        var18 = 427236133 ^ 329620861 ^ Integer.parseInt("861448019");
                        this.f414 = 2108441518 ^ f413;

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var18)) {
                                case 259758479:
                                    var18 ^= 246565417;
                                    break label25;
                                case 370144482:
                                default:
                                    throw new RuntimeException();
                                case 679040764:
                                    break label25;
                                case 962826601:
                            }
                        }
                    case 294270675:
                        break;
                    case 596300516:
                    default:
                        throw new RuntimeException();
                }
            }

            var18 = 681748177 ^ var18;
            PacketUtils.BlockHandle var7 = this;
            boolean var6 = true;
            var7.f412 = var6;
            var18 = 261653959 ^ var18;
            PacketUtils.BlockHandle var8 = this;
            PacketUtils.DirectionalBlockage var12 = par0;
            var8.f408 = var12;
            var18 = 563097519 ^ var18;
            PacketUtils.BlockHandle var9 = this;
            Object var13 = par1;
            var9.f409 = var13;
            var18 = 734442261 ^ var18;
            PacketUtils.BlockHandle var10 = this;
            int var14 = par2;
            var10.f410 = var14;
            var18 = 400862452 ^ var18;
            PacketUtils.BlockHandle var11 = this;
            Predicate var15 = par3;
            var11.f411 = var15;
            var18 = 1212668391 ^ var18;
        }

        public List<Packet<?>> flushAll() {
            int var9 = 2117528148 ^ 84365229 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 453890098) {
                var9 = 675029058 ^ var9;
                PacketUtils.BlockHandle var1 = this;
                PacketUtils.DirectionalBlockage var5 = var1.f408;
                PacketUtils.BlockHandle var2 = this;
                long var3 = 0L;
                return PacketUtils.DirectionalBlockage.access$1300(var5, var2, var3);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1525469731) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1636931710 ^ var9)) {
                    int var10000 = 615796580 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 453890098
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1744286255 ^ var9)) {
                        var10000 = 1137485629 ^ var9;
                        throw new RuntimeException();
                    }
                }
            }
        }

        public List<Packet<?>> flushOlderThan(long par0) {
            int var14 = 810098719 ^ 1993400664 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -162597437) {
                var14 = 2039540458 ^ var14;
                PacketUtils.BlockHandle var3 = this;
                PacketUtils.DirectionalBlockage var9 = var3.f408;
                PacketUtils.BlockHandle var4 = this;
                long var5 = 0L;
                long var7 = par0;
                long var11 = Math.max(var5, var7);
                return PacketUtils.DirectionalBlockage.access$1300(var9, var4, var11);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -162597437) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (488008174 ^ var14)) {
                    int var10000 = 1235305685 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 986292880
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (896085371 ^ var14)) {
                        var10000 = 346585977 ^ var14;
                        throw new IOException();
                    }
                }
            }
        }

        public void release() {
            int var9 = 858170611 ^ 397319152 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -423557152) {
                var9 ^= 1926134707;
                PacketUtils.BlockHandle var1 = this;
                byte var4 = (byte)((var1.f412) ? 1 : 0);
                if (var4 != (1846958927 ^ var9)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1890769531) {
                        var9 ^= 1511682456;
                        PacketUtils.BlockHandle var5 = this;
                        PacketUtils.DirectionalBlockage var6 = var5.f408;
                        PacketUtils.BlockHandle var2 = this;
                        byte var3 = (byte)(873212631 ^ var9);
                        PacketUtils.DirectionalBlockage.access$1400(var6, var2, (var3 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1604233543) {
                            var9 = 992861655 ^ var9;
                            return;
                        }
                    }
                } else {
                    label46:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                            case 88817407:
                                var9 = 1631038543 ^ var9;
                                return;
                            case 246975475:
                                break;
                            case 946720240:
                            default:
                                break label46;
                            case 1441501376:
                                return;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -423557152) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1972352122 ^ var9)) {
                    int var10000 = 760315778 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1604233543
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1203868349 ^ var9)) {
                        var10000 = 1409551328 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1890769531
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (987667461 ^ var9)) {
                            var10000 = 1920111145 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2031073280
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1681616910 ^ var9)) {
                                var10000 = 1400083124 ^ var9;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        public void discard() {
            int var9 = 723512575 ^ 125311950 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1581300112) {
                var9 = 1985854121 ^ var9;
                PacketUtils.BlockHandle var1 = this;
                byte var4 = (byte)((var1.f412) ? 1 : 0);
                if (var4 != (1651135079 ^ var9)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 324178747) {
                        var9 ^= 632642311;
                        PacketUtils.BlockHandle var5 = this;
                        PacketUtils.DirectionalBlockage var6 = var5.f408;
                        PacketUtils.BlockHandle var2 = this;
                        byte var3 = (byte)(1205799265 ^ var9);
                        PacketUtils.DirectionalBlockage.access$1400(var6, var2, (var3 != 0));
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1056459522) {
                            var9 = 1506887061 ^ var9;
                            return;
                        }
                    }
                } else {
                    label45:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                            case 246259149:
                                var9 = 2086936210 ^ var9;
                                return;
                            case 1718641091:
                                break;
                            case 1797078510:
                                return;
                            case 2014846820:
                            default:
                                break label45;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -260937816) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (257923251 ^ var9)) {
                        int var13 = 1263193356 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1056459522
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1402512571 ^ var9)) {
                            var13 = 1818106146 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 324178747
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (91751405 ^ var9)) {
                                var13 = 483080120 ^ var9;
                                throw new IOException();
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1581300112) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1229505084 ^ var9));

                int var10000 = 1292333770 ^ var9;
                throw new IllegalAccessException("double");
            }
        }

        public boolean hasQueuedPackets() {
            int var10;
            label156: {
                var10 = 1133919895 ^ 462142397 ^ 944775167;
                label126:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 40687275) {
                    var10 = 584293045 ^ var10;
                    PacketUtils.BlockHandle var1 = this;
                    byte var3 = (byte)((var1.f412) ? 1 : 0);
                    if (var3 != (1117651040 ^ var10)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 351273730) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 351273730) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1409702182 ^ var10));

                            int var20 = 1595632821 ^ var10;
                            throw new RuntimeException("double");
                        }

                        var10 = 1707531987 ^ var10;
                        PacketUtils.BlockHandle var4 = this;
                        PacketUtils.DirectionalBlockage var5 = var4.f408;
                        PacketUtils.BlockHandle var2 = this;
                        byte var6 = PacketUtils.DirectionalBlockage.access$1500(var5, var2);
                        if (var6 != (660135603 ^ var10)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 986117529) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 986117529) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2056569163 ^ var10));

                                int var19 = 769750554 ^ var10;
                                throw new IOException("double");
                            }

                            var10 = 1573948867 ^ var10;
                            byte var7 = (byte)(2055754609 ^ var10);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -733832317) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -733832317) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1655819715 ^ var10));

                                int var18 = 1380643930 ^ var10;
                                throw new RuntimeException("double");
                            }

                            var10 = m285(var10, 216193163);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 91101532) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var11) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                                    case -1286316069:
                                        var10 = 704999702 ^ var10;
                                        break;
                                    case 1298489330:
                                        var10 = 365121811 ^ var10;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -478161046) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -478161046) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (153054160 ^ var10));

                                    int var17 = 1343036863 ^ var10;
                                    throw new IOException("double");
                                }
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                    case 51948100:
                                        var10 = 1740677631 ^ var10;
                                        return (var7 != 0);
                                    case 1586778263:
                                        break;
                                    case 1601822493:
                                        return (var7 != 0);
                                    case 1632182617:
                                    default:
                                        break label156;
                                }
                            }
                        }

                        label132:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                                case 205260834:
                                    var10 ^= 927110327;
                                case 1338885350:
                                    break label132;
                                case 1797757191:
                                    break;
                                case 1899941609:
                                default:
                                    break label126;
                            }
                        }
                    } else {
                        var10 = m285(var10, 1384401508);
                    }

                    byte var23 = (byte)(270158340 ^ var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2133700576) {
                        var10 = 733286678 ^ var10;
                        return (var23 != 0);
                    }
                    break label156;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 40687275) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (407967551 ^ var10));

                int var10000 = 51779100 ^ var10;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1298489330) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1248139107 ^ var10)) {
                    int var21 = 332752527 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2133700576
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (637339466 ^ var10)) {
                        var21 = 1282317544 ^ var10;
                        throw new IOException();
                    }
                }
            }
        }

        public boolean isActive() {
            int var5 = 963975222 ^ 494718051 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -489792176) {
                var5 = 1680249422 ^ var5;
                PacketUtils.BlockHandle var1 = this;
                return var1.f412;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -489792176) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (764393639 ^ var5)) {
                    int var10000 = 1293843847 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1006973149
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1992486874 ^ var5)) {
                        var10000 = 1273880872 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }

        public Object getOwner() {
            int var5 = 268110293 ^ 495889607 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1361958761) {
                var5 = 473331229 ^ var5;
                PacketUtils.BlockHandle var1 = this;
                return var1.f409;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1361958761) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1269018388 ^ var5)) {
                    int var10000 = 753041414 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1331796095
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1847357930 ^ var5)) {
                        var10000 = 1983393498 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        public int getPriority() {
            int var5 = 1338343182 ^ 941173337 ^ 944775167;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2086819138) {
                var5 = 187927534 ^ var5;
                PacketUtils.BlockHandle var1 = this;
                return var1.f410;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2086819138) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2029369317 ^ var5)) {
                    int var10000 = 810950760 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 637405746
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (193756389 ^ var5)) {
                        var10000 = 777350 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        static {
            f416[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f416[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f416[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
            f416[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
            f416[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
            f416[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
            f416[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
            f416[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f416[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f416[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f416[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
            f416[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
            f416[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
            f416[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f416[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
            int var3 = new Random(-1436770528930564450L).nextInt();
            f413 = 1910141877 ^ var3;
        }

        public static String yocaytipsz(byte[] par0, int par1) {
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
                byte[] var27 = f415;
                int var31 = var7;
                byte[] var34 = f415;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var28 = var27[var32];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var13[var17] = var23;
                var7++;
            }
        }

        private static byte[] m284() {
            return new byte[]{
                63,
                85,
                2,
                108,
                46,
                63,
                58,
                88,
                27,
                46,
                30,
                86,
                114,
                38,
                75,
                41,
                125,
                70,
                108,
                42,
                119,
                93,
                80,
                6,
                23,
                127,
                15,
                67,
                106,
                40,
                125,
                2,
                9,
                73,
                77,
                45
            };
        }

        private static int m285(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    private static final class DirectionalBlockage {
        private boolean f1061;
        private List<PacketUtils.BlockHandle> f1062;
        private Deque<PacketUtils.QueuedPacket> f1063;
        private static int f1064;
        private transient int f1065;
        private static String[] f1066 = new String[13];

        private DirectionalBlockage(boolean par0) {
        super();
            int var11 = 955787439 ^ 1038129940;
            
            
            var11 = 184995401 ^ var11;
            var11 = 1631500355 ^ 1552468898 ^ Integer.parseInt("866651667");
            this.f1065 = 1717743946 ^ f1064;
            var11 = 1707928430 ^ var11;
            var11 = 1447947768 ^ var11;
            PacketUtils.DirectionalBlockage var4 = this;
            ArrayList var3 = new ArrayList();
            var4.f1062 = var3;
            var11 = 542778931 ^ var11;
            PacketUtils.DirectionalBlockage var5 = this;
            ArrayDeque var7 = new ArrayDeque();
            var5.f1063 = var7;
            var11 = 1281009187 ^ var11;
            PacketUtils.DirectionalBlockage var6 = this;
            boolean var8 = par0;
            var6.f1061 = var8;
        }

        private synchronized PacketUtils.BlockHandle m933(Object par0, int par1, Predicate<Packet<?>> par2) {
            int var18 = 232041810 ^ 351267963 ^ 1257457713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1639954238) {
                var18 = 1482464286 ^ var18;
                PacketUtils.DirectionalBlockage var5 = this;
                Object var6 = par0;
                int var7 = par1;
                Predicate var8 = par2;
                Object var9 = null;
                PacketUtils.BlockHandle var4 = new PacketUtils.BlockHandle(var5, var6, var7, var8, var9);
                PacketUtils.BlockHandle var10 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1554294832) {
                    var18 = 2049522079 ^ var18;
                    PacketUtils.DirectionalBlockage var11 = this;
                    List var12 = var11.f1062;
                    PacketUtils.BlockHandle var15 = var10;
                    boolean var13 = var12.add(var15);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -1913822005) {
                        var18 = 1049564960 ^ var18;
                        return var10;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1913822005) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1281250725 ^ var18)) {
                            int var23 = 1652801348 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 2039864778
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1943903421 ^ var18)) {
                                var23 = 1798568154 ^ var18;
                                throw new RuntimeException();
                            }
                        }
                    }
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1554294832) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (529725660 ^ var18));

                    int var22 = 1438133789 ^ var18;
                    throw new IOException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != -1639954238) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (457589153 ^ var18));

                int var10000 = 841272374 ^ var18;
                throw new IllegalAccessException("double");
            }
        }

        private synchronized boolean m934(Packet<?> par0) {
            int var39 = 770445301 ^ 644794862 ^ 1257457713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 193753426) {
                label223: {
                    label222: {
                        label221: {
                            var39 = 1648547774 ^ var39;
                            ArrayList var2 = new ArrayList();
                            ArrayList var8 = var2;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 429575329) {
                                var39 ^= 1057576571;
                                PacketUtils.DirectionalBlockage var11 = this;
                                List var12 = var11.f1062;
                                Iterator var13 = var12.iterator();
                                Iterator var9 = var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -506429576) {
                                    var39 ^= 747231825;

                                    label217:
                                    while (true) {
                                        Iterator var14 = var9;
                                        byte var15 = (byte)((var14.hasNext()) ? 1 : 0);
                                        if (var15 == (817092030 ^ var39)) {
                                            var39 ^= 1177750942;
                                            ArrayList var16 = var8;
                                            byte var17 = (byte)((var16.isEmpty()) ? 1 : 0);
                                            if (var17 != (1988155424 ^ var39)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1274625789) {
                                                    var39 = 1840657443 ^ var39;
                                                    return (((byte)(456584195 ^ var39)) != 0);
                                                }
                                                break label222;
                                            }

                                            var39 = m941(var39, 182184526);
                                            PacketUtils.DirectionalBlockage var19 = this;
                                            Deque var20 = var19.f1063;
                                            Packet var3 = par0;
                                            long var4 = System.currentTimeMillis();
                                            ArrayList var6 = var8;
                                            Object var7 = null;
                                            PacketUtils.QueuedPacket var34 = new PacketUtils.QueuedPacket(
                                                var3, var4, var6, var7
                                            );
                                            var20.addLast(var34);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -489057421) {
                                                var39 = 438546902 ^ var39;
                                                return (((byte)(1719174073 ^ var39)) != 0);
                                            }
                                            break label221;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -2053198351) {
                                            break;
                                        }

                                        var39 ^= 742618152;
                                        Iterator var22 = var9;
                                        Object var23 = var22.next();
                                        PacketUtils.BlockHandle var24 = (PacketUtils.BlockHandle)var23;
                                        PacketUtils.BlockHandle var10 = var24;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -410710864) {
                                            break label223;
                                        }

                                        var39 ^= 1969582842;
                                        PacketUtils.BlockHandle var25 = var10;
                                        byte var26 = PacketUtils.BlockHandle.access$500(var25);
                                        label205:
                                        if (var26 != (1771426668 ^ var39)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1286511459) {
                                                break label221;
                                            }

                                            var39 ^= 2090231426;
                                            PacketUtils.BlockHandle var27 = var10;
                                            Predicate var28 = PacketUtils.BlockHandle.access$600(var27);
                                            if (var28 != null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1474449552) {
                                                    break label221;
                                                }

                                                var39 ^= 1918956503;
                                                PacketUtils.BlockHandle var29 = var10;
                                                Predicate var30 = PacketUtils.BlockHandle.access$600(var29);
                                                Packet var35 = par0;
                                                byte var31 = (byte)((var30.test(var35)) ? 1 : 0);
                                                if (var31 == (1734559289 ^ var39)) {
                                                    var39 ^= 517202316;
                                                    break label205;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 991572427) {
                                                    break;
                                                }

                                                var39 ^= 1828401759;
                                            } else {
                                                label166:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                        case 146220414:
                                                            var39 ^= 513524104;
                                                        case 613636790:
                                                            break label166;
                                                        case 1219220140:
                                                        default:
                                                            break label223;
                                                        case 1340237978:
                                                    }
                                                }
                                            }

                                            ArrayList var32 = var8;
                                            PacketUtils.BlockHandle var36 = var10;
                                            boolean var33 = var32.add(var36);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1556325168) {
                                                break label223;
                                            }

                                            var39 ^= 1915278291;
                                        } else {
                                            label213:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                    case 210903092:
                                                        var39 ^= 270890201;
                                                        break label213;
                                                    case 835457328:
                                                    default:
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1896726325
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                != (306733453 ^ var39)
                                                        );

                                                        int var45 = 1213315744 ^ var39;
                                                        throw new RuntimeException("double");
                                                    case 1665529143:
                                                        break;
                                                    case 1715719610:
                                                        break label213;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -846905941) {
                                            break;
                                        }

                                        var39 = m941(var39, 2008020435);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 190620090) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var40) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                case -1896726325:
                                                    var39 = m941(var39, 990973176);
                                                    break;
                                                case 1895469872:
                                                    var39 = 1154487943 ^ var39;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1450845962) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1450845962) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (936600800 ^ var39)
                                                );

                                                int var46 = 1309602214 ^ var39;
                                                throw new IOException("double");
                                            }

                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                    case 15851452:
                                                        var39 ^= 2054984031;
                                                    case 45001581:
                                                        continue label217;
                                                    case 1883696165:
                                                        break;
                                                    case 2056933656:
                                                    default:
                                                        break label222;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -846905941) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (122546687 ^ var39)) {
                                    int var50 = 1151162872 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -506429576
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1443614019 ^ var39)) {
                                        var50 = 1189950536 ^ var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 429575329
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2015570572 ^ var39)) {
                                            var50 = 1681895378 ^ var39;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -2053198351
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2036346237 ^ var39)) {
                                                var50 = 1925173470 ^ var39;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 991572427
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1028597865 ^ var39)
                                                    )
                                                 {
                                                    var50 = 894055016 ^ var39;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -642293736) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (455830951 ^ var39)) {
                                int var55 = 449750056 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1474449552
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (192333203 ^ var39)) {
                                    var55 = 1742991081 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1286511459
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1718400941 ^ var39)) {
                                        var55 = 490352334 ^ var39;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -489057421
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (317501090 ^ var39)) {
                                            var55 = 1793815623 ^ var39;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 868490691) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1014361887 ^ var39)) {
                            int var59 = 1634462325 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1274625789
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (169616058 ^ var39)) {
                                var59 = 940586660 ^ var39;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1895469872) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2101333446 ^ var39)) {
                        int var47 = 1333596979 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1556325168
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1365385304 ^ var39)) {
                            var47 = 1672589380 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -410710864
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (441962778 ^ var39)) {
                                var47 = 1512080812 ^ var39;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 193753426) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (514984905 ^ var39));

                int var10000 = 786486126 ^ var39;
                throw new IOException("double");
            }
        }

        private synchronized List<Packet<?>> m935(PacketUtils.BlockHandle par0, long par1) {
            int var49;
            label185: {
                label193: {
                    var49 = 1927409256 ^ 1130166318 ^ 1257457713;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -630000709) {
                        var49 = 649775998 ^ var49;
                        long var4 = System.currentTimeMillis();
                        long var7 = var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -274421686) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -274421686) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1009104957 ^ var49));

                            int var68 = 772945867 ^ var49;
                            throw new IOException("double");
                        }

                        var49 = 1205265195 ^ var49;
                        ArrayList var12 = new ArrayList();
                        ArrayList var9 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -787238640) {
                            break label193;
                        }

                        var49 = 418208817 ^ var49;
                        PacketUtils.DirectionalBlockage var13 = this;
                        Deque var14 = var13.f1063;
                        Iterator var15 = var14.iterator();
                        Iterator var10 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 377049240) {
                            break label185;
                        }

                        var49 ^= 1328998162;

                        while (true) {
                            Iterator var16 = var10;
                            byte var17 = (byte)((var16.hasNext()) ? 1 : 0);
                            if (var17 == (1308216577 ^ var49)) {
                                var49 = 2129022238 ^ var49;
                                PacketUtils.DirectionalBlockage var34 = this;
                                var34.m937();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1728315143) {
                                    var49 = 1828291361 ^ var49;
                                    return var9;
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1728315143) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1664543889 ^ var49));

                                int var59 = 311668439 ^ var49;
                                throw new RuntimeException("double");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1875798026) {
                                break label185;
                            }

                            var49 = 1762414292 ^ var49;
                            Iterator var18 = var10;
                            Object var19 = var18.next();
                            PacketUtils.QueuedPacket var20 = (PacketUtils.QueuedPacket)var19;
                            PacketUtils.QueuedPacket var11 = var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 665591465) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 665591465) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1125987131 ^ var49));

                                int var58 = 1364592250 ^ var49;
                                throw new IOException("double");
                            }

                            var49 = 906230529 ^ var49;
                            PacketUtils.QueuedPacket var21 = var11;
                            List var22 = PacketUtils.QueuedPacket.access$800(var21);
                            PacketUtils.BlockHandle var36 = par0;
                            byte var23 = (byte)((var22.contains(var36)) ? 1 : 0);
                            if (var23 != (318142676 ^ var49)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1749825888) {
                                    break label185;
                                }

                                var49 ^= 1813776091;
                                long var24 = var7;
                                PacketUtils.QueuedPacket var6 = var11;
                                long var40 = PacketUtils.QueuedPacket.access$900(var6);
                                long var26 = var24 - var40;
                                long var42 = par1;
                                long var69;
                                int var28 = (var69 = var26 - var42) == 0L ? 0 : (var69 < 0L ? -1 : 1);
                                if (var28 >= (2129296911 ^ var49)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -145493893) {
                                        break label185;
                                    }

                                    var49 ^= 174315896;
                                    PacketUtils.QueuedPacket var29 = var11;
                                    List var30 = PacketUtils.QueuedPacket.access$800(var29);
                                    PacketUtils.BlockHandle var37 = par0;
                                    boolean var31 = var30.remove(var37);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1538442309) {
                                        break label185;
                                    }

                                    var49 = 888926445 ^ var49;
                                    ArrayList var32 = var9;
                                    PacketUtils.QueuedPacket var38 = var11;
                                    Packet var39 = PacketUtils.QueuedPacket.access$1000(var38);
                                    boolean var33 = var32.add(var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 59948242) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 59948242) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (663666549 ^ var49));

                                        int var10000 = 254377679 ^ var49;
                                        throw new IllegalAccessException("double");
                                    }

                                    var49 = 1517124249 ^ var49;
                                } else {
                                    var49 = 1693799180 ^ var49;
                                }
                            } else {
                                var49 = 149509591 ^ var49;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -788961256) {
                                break;
                            }

                            var49 = m941(var49, 28638959);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 94171442) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var46) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                    case -1920908061:
                                        var49 = 860151878 ^ var49;
                                        break;
                                    case -581001376:
                                        var49 = 1499405110 ^ var49;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 396773074) {
                                    break label193;
                                }

                                var49 = 252511707 ^ var49;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -630000709) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (217721748 ^ var49)) {
                            int var55 = 845284388 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1920908061
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (694200228 ^ var49)) {
                                var55 = 768795444 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -788961256
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1438158485 ^ var49)) {
                                    var55 = 547117432 ^ var49;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -787238640) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2098594424 ^ var49)) {
                        int var66 = 1721296049 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 396773074
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2014618889 ^ var49)) {
                            var66 = 1121341930 ^ var49;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1538442309) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2034626433 ^ var49)) {
                    int var60 = 1101019529 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1749825888
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1561982129 ^ var49)) {
                        var60 = 1575637810 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 377049240
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1599521475 ^ var49)) {
                            var60 = 2016516621 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1875798026
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (139843354 ^ var49)) {
                                var60 = 1829929249 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -581001376
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1880843309 ^ var49)) {
                                    var60 = 1214031005 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -145493893
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1758017772 ^ var49)) {
                                        var60 = 1113351490 ^ var49;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        private synchronized void m936(PacketUtils.BlockHandle par0, boolean par1) {
            int var31 = 1300153868 ^ 338645863 ^ 1257457713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1659442480) {
                label199: {
                    label198: {
                        label197: {
                            label230: {
                                var31 = 317326014 ^ var31;
                                PacketUtils.DirectionalBlockage var3 = this;
                                Deque var7 = var3.f1063;
                                Iterator var8 = var7.iterator();
                                Iterator var5 = var8;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 172424992) {
                                    var31 = 972698677 ^ var31;

                                    label194:
                                    while (true) {
                                        Iterator var9 = var5;
                                        byte var10 = (byte)((var9.hasNext()) ? 1 : 0);
                                        if (var10 == (951249873 ^ var31)) {
                                            var31 = 1526393828 ^ var31;
                                            PacketUtils.BlockHandle var11 = par0;
                                            byte var4 = (byte)(1648885813 ^ var31);
                                            boolean var12 = PacketUtils.BlockHandle.access$502(var11, (var4 != 0));
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 306184619) {
                                                var31 ^= 210878132;
                                                PacketUtils.DirectionalBlockage var13 = this;
                                                List var14 = var13.f1062;
                                                PacketUtils.BlockHandle var26 = par0;
                                                boolean var15 = var14.remove(var26);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1993208843) {
                                                    var31 ^= 1614113958;
                                                    PacketUtils.DirectionalBlockage var16 = this;
                                                    var16.m937();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 2003210552) {
                                                        var31 = 930209422 ^ var31;
                                                        return;
                                                    }
                                                }
                                            }
                                            break label230;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -979935607) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -979935607) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1610688844 ^ var31));

                                            int var44 = 1014450706 ^ var31;
                                            throw new RuntimeException("double");
                                        }

                                        var31 = 2082648341 ^ var31;
                                        Iterator var17 = var5;
                                        Object var18 = var17.next();
                                        PacketUtils.QueuedPacket var19 = (PacketUtils.QueuedPacket)var18;
                                        PacketUtils.QueuedPacket var6 = var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 612554274) {
                                            break label230;
                                        }

                                        var31 = 1862771221 ^ var31;
                                        PacketUtils.QueuedPacket var20 = var6;
                                        List var21 = PacketUtils.QueuedPacket.access$800(var20);
                                        PacketUtils.BlockHandle var27 = par0;
                                        byte var22 = (byte)((var21.remove(var27)) ? 1 : 0);
                                        if (var22 != (731379921 ^ var31)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1556072073) {
                                                break label199;
                                            }

                                            var31 ^= 454998676;
                                            byte var23 = (byte)((par1) ? 1 : 0);
                                            if (var23 != (814301765 ^ var31)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -2075520471) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -2075520471) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (284774697 ^ var31)
                                                    );

                                                    int var37 = 1687165786 ^ var31;
                                                    throw new IOException("double");
                                                }

                                                var31 ^= 2022451079;
                                                PacketUtils.QueuedPacket var24 = var6;
                                                byte var28 = (byte)(1208313283 ^ var31);
                                                boolean var25 = PacketUtils.QueuedPacket.access$1102(var24, (var28 != 0));
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1076571666) {
                                                    break label197;
                                                }

                                                var31 ^= 103313009;
                                            } else {
                                                label186:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                        case 235520236:
                                                            var31 ^= 2124696054;
                                                            break label186;
                                                        case 589038081:
                                                        default:
                                                            break label194;
                                                        case 1043566474:
                                                            break label186;
                                                        case 1333762776:
                                                    }
                                                }
                                            }
                                        } else {
                                            label167:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                    case 74865027:
                                                        var31 ^= 1706750818;
                                                    case 477069544:
                                                        break label167;
                                                    case 1345603222:
                                                    default:
                                                        break label197;
                                                    case 1457708116:
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1902665114) {
                                            break label198;
                                        }

                                        label152:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                case 125241479:
                                                    var31 ^= 897654232;
                                                    break label152;
                                                case 454256795:
                                                    break;
                                                case 940263683:
                                                    break label152;
                                                case 2092002165:
                                                default:
                                                    break label199;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var31) != 261951683) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var32) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var31)) {
                                                case -1777549488:
                                                    var31 ^= 611935966;
                                                    break;
                                                case -580865189:
                                                    var31 ^= 1293215583;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1245214303) {
                                                break label198;
                                            }

                                            var31 = 235543269 ^ var31;
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 172424992) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1594536868 ^ var31));

                                int var38 = 2071401076 ^ var31;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 612554274) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (510579911 ^ var31)) {
                                    int var45 = 787026491 ^ var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 2003210552
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1630638194 ^ var31)) {
                                        var45 = 334517615 ^ var31;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1993208843
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (551788131 ^ var31)) {
                                            var45 = 159136368 ^ var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 306184619
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1965277705 ^ var31)) {
                                                var45 = 1997230941 ^ var31;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1076571666) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (948628006 ^ var31)) {
                                int var39 = 316658479 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1777549488
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1437242860 ^ var31)) {
                                    var39 = 212318993 ^ var31;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1902665114) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1815092203 ^ var31)) {
                            int var42 = 952891877 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1245214303
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (2140420262 ^ var31)) {
                                var42 = 510288862 ^ var31;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1556072073) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1307825378 ^ var31));

                int var41 = 1049953479 ^ var31;
                throw new IllegalAccessException("double");
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1659442480) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1663001733 ^ var31));

                int var10000 = 1812192349 ^ var31;
                throw new RuntimeException("double");
            }
        }

        private void m937() {
            int var23 = 612267537 ^ 695218011 ^ 1257457713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1072204762) {
                var23 = 411498639 ^ var23;

                label139: {
                    label138: {
                        label137:
                        while (true) {
                            PacketUtils.DirectionalBlockage var1 = this;
                            Deque var4 = var1.f1063;
                            byte var5 = (byte)((var4.isEmpty()) ? 1 : 0);
                            if (var5 == (1601956340 ^ var23)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -69251166) {
                                    break label138;
                                }

                                var23 = 971854106 ^ var23;
                                PacketUtils.DirectionalBlockage var6 = this;
                                Deque var7 = var6.f1063;
                                Object var8 = var7.peekFirst();
                                PacketUtils.QueuedPacket var9 = (PacketUtils.QueuedPacket)var8;
                                PacketUtils.QueuedPacket var3 = var9;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 884328307) {
                                    break label139;
                                }

                                var23 = 1866575489 ^ var23;
                                PacketUtils.QueuedPacket var10 = var3;
                                List var11 = PacketUtils.QueuedPacket.access$800(var10);
                                byte var12 = (byte)((var11.isEmpty()) ? 1 : 0);
                                if (var12 == (165090927 ^ var23)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1320727416) {
                                        var23 = 1111879877 ^ var23;
                                        return;
                                    }
                                } else {
                                    var23 ^= 1665020355;
                                    PacketUtils.DirectionalBlockage var13 = this;
                                    Deque var14 = var13.f1063;
                                    Object var15 = var14.removeFirst();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1464417635) {
                                        var23 = 1080212997 ^ var23;
                                        PacketUtils.QueuedPacket var16 = var3;
                                        byte var17 = PacketUtils.QueuedPacket.access$1100(var16);
                                        if (var17 == (713791913 ^ var23)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1415368009) {
                                                break label139;
                                            }

                                            var23 = 510073890 ^ var23;
                                            PacketUtils.DirectionalBlockage var18 = this;
                                            boolean var19 = var18.f1061;
                                            PacketUtils.QueuedPacket var2 = var3;
                                            Packet var20 = PacketUtils.QueuedPacket.access$1000(var2);
                                            PacketUtils.access$1200(var19, var20);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -1486607271) {
                                                break label138;
                                            }

                                            var23 ^= 1831042202;
                                        } else {
                                            var23 = 1933861048 ^ var23;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -830486390) {
                                            var23 = m941(var23, 1461371770);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var23) != 213725178) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var24) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var23)) {
                                                    case -821809159:
                                                        var23 = 981651159 ^ var23;
                                                        break;
                                                    case 1990841176:
                                                        var23 = m941(var23, 230125891);
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 454187328) {
                                                    var23 = m941(var23, 1545183964);
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                                break;
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                                    case 151013939:
                                        var23 = 1343342763 ^ var23;
                                        return;
                                    case 286084531:
                                        return;
                                    case 1370214077:
                                        break;
                                    case 1899532610:
                                    default:
                                        break label137;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1464417635) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1016505574 ^ var23)) {
                                int var30 = 1320182411 ^ var23;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 454187328
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (262449172 ^ var23)) {
                                    var30 = 1776888386 ^ var23;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1320727416
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1813922632 ^ var23)) {
                                        var30 = 334938548 ^ var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -830486390
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1846344103 ^ var23)) {
                                            var30 = 1340685873 ^ var23;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != -69251166) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (1754412297 ^ var23)) {
                            int var36 = 73528238 ^ var23;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == -1486607271
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (298221786 ^ var23)) {
                                var36 = 1587319647 ^ var23;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 884328307) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (145185456 ^ var23)) {
                        int var34 = 846988131 ^ var23;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == 1415368009
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) == (201912764 ^ var23)) {
                            var34 = 1757466348 ^ var23;
                            throw new RuntimeException("double");
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != 1072204762) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23) != (634734764 ^ var23));

                int var10000 = 1651820858 ^ var23;
                throw new RuntimeException("double");
            }
        }

        private synchronized boolean m938(PacketUtils.BlockHandle par0) {
            int var22;
            label140: {
                label148: {
                    var22 = 902963761 ^ 1854103524 ^ 1257457713;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1928220896) {
                        var22 = 1661159781 ^ var22;
                        PacketUtils.DirectionalBlockage var2 = this;
                        Deque var6 = var2.f1063;
                        Iterator var7 = var6.iterator();
                        Iterator var4 = var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1794382837) {
                            break label148;
                        }

                        var22 ^= 635833533;

                        while (true) {
                            Iterator var8 = var4;
                            byte var9 = (byte)((var8.hasNext()) ? 1 : 0);
                            if (var9 == (1464299580 ^ var22)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                        case 152714803:
                                            var22 ^= 139851794;
                                            return (((byte)(1595050030 ^ var22)) != 0);
                                        case 378081807:
                                            return (((byte)(1595050030 ^ var22)) != 0);
                                        case 1397484194:
                                        default:
                                            break label140;
                                        case 1879975737:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1170505246) {
                                break label148;
                            }

                            var22 = 619641370 ^ var22;
                            Iterator var10 = var4;
                            Object var11 = var10.next();
                            PacketUtils.QueuedPacket var12 = (PacketUtils.QueuedPacket)var11;
                            PacketUtils.QueuedPacket var5 = var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1655942861) {
                                break;
                            }

                            var22 = 1535611448 ^ var22;
                            PacketUtils.QueuedPacket var13 = var5;
                            List var14 = PacketUtils.QueuedPacket.access$800(var13);
                            PacketUtils.BlockHandle var3 = par0;
                            byte var15 = (byte)((var14.contains(var3)) ? 1 : 0);
                            if (var15 != (674109470 ^ var22)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1097908465) {
                                    var22 = 399050621 ^ var22;
                                    return (((byte)(1072111458 ^ var22)) != 0);
                                }
                                break label140;
                            }

                            var22 ^= 505327049;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1316639047) {
                                break label148;
                            }

                            label120:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                    case 5938936:
                                    default:
                                        break label148;
                                    case 150885984:
                                        var22 ^= 1494431838;
                                        break label120;
                                    case 414948650:
                                        break;
                                    case 1185833850:
                                        break label120;
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 122981658) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var21) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                    case 1577515619:
                                        var22 = 839668776 ^ var22;
                                        break;
                                    case 2031905867:
                                        var22 = 921634541 ^ var22;
                                        break;
                                    default:
                                        throw new IOException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -832283870) {
                                    break;
                                }

                                var22 = 244054872 ^ var22;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -832283870) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (447748930 ^ var22)) {
                            int var10000 = 190859139 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1655942861
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1749507013 ^ var22)) {
                                var10000 = 1939961383 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1928220896
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (550534921 ^ var22)) {
                                    var10000 = 1605290610 ^ var22;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1794382837) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1557469553 ^ var22)) {
                        int var27 = 1018776312 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -124501646
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (247194526 ^ var22)) {
                            var27 = 1731390002 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1170505246
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1230316754 ^ var22)) {
                                var27 = 1834948267 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1577515619
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (602328995 ^ var22)) {
                                    var27 = 2089886176 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -13042919
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (545669014 ^ var22)) {
                                        var27 = 954402367 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2031905867
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (982857058 ^ var22)) {
                                            var27 = 230723218 ^ var22;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1316639047
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1882820720 ^ var22)) {
                                                var27 = 766012850 ^ var22;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1097908465) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1374206197 ^ var22));

            int var26 = 123941841 ^ var22;
            throw new IllegalAccessException("double");
        }

        private synchronized void m939() {
            int var20 = 1060014879 ^ 106631173 ^ 1257457713;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1674143397) {
                var20 ^= 121915302;
                PacketUtils.DirectionalBlockage var1 = this;
                List var5 = var1.f1062;
                Iterator var6 = var5.iterator();
                Iterator var3 = var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1508596629) {
                    var20 = 1122168252 ^ var20;

                    while (true) {
                        Iterator var7 = var3;
                        byte var8 = (byte)((var7.hasNext()) ? 1 : 0);
                        if (var8 == (908097841 ^ var20)) {
                            var20 = m941(var20, 577534295);
                            PacketUtils.DirectionalBlockage var14 = this;
                            List var15 = var14.f1062;
                            var15.clear();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1570766032) {
                                var20 ^= 98081318;
                                PacketUtils.DirectionalBlockage var16 = this;
                                Deque var17 = var16.f1063;
                                var17.clear();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1935355392) {
                                    var20 = 177109109 ^ var20;
                                    return;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1935355392) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (2137784611 ^ var20)) {
                                    int var35 = 704497181 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1570766032
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (498286797 ^ var20)) {
                                        var35 = 549251149 ^ var20;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        label131: {
                            label130: {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1325151863) {
                                    var20 = 833960883 ^ var20;
                                    Iterator var9 = var3;
                                    Object var10 = var9.next();
                                    PacketUtils.BlockHandle var11 = (PacketUtils.BlockHandle)var10;
                                    PacketUtils.BlockHandle var4 = var11;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1017779216) {
                                        break label130;
                                    }

                                    var20 = 1794429633 ^ var20;
                                    PacketUtils.BlockHandle var12 = var4;
                                    byte var2 = (byte)(1835110467 ^ var20);
                                    boolean var13 = PacketUtils.BlockHandle.access$502(var12, (var2 != 0));
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1795981851) {
                                        break label131;
                                    }

                                    var20 ^= 713934870;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1063436970) {
                                        label122:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                                case 190426312:
                                                    var20 ^= 1477150847;
                                                case 339127685:
                                                    break label122;
                                                case 1829371140:
                                                    break;
                                                case 1874850895:
                                                default:
                                                    break label131;
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var20) != 231816374) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var21) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var20)) {
                                                case -1658205318:
                                                    var20 = 1462890792 ^ var20;
                                                    break;
                                                case -12680880:
                                                    var20 = 460527725 ^ var20;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 614875704) {
                                                var20 = 850702710 ^ var20;
                                                continue;
                                            }
                                            break label130;
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1658205318) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1198652967 ^ var20)) {
                                        int var27 = 42275600 ^ var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1325151863
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1438822576 ^ var20)) {
                                            var27 = 1819518441 ^ var20;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -656993880
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (533158767 ^ var20)) {
                                                var27 = 1064384761 ^ var20;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 1063436970
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (794286319 ^ var20)) {
                                                    var27 = 431206866 ^ var20;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1017779216) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (787941786 ^ var20)) {
                                    int var33 = 280890615 ^ var20;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 614875704
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1809729170 ^ var20)) {
                                        var33 = 1331489510 ^ var20;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != 1795981851) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1850995445 ^ var20)) {
                                int var31 = 1192676203 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -12680880
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1118879606 ^ var20)) {
                                    var31 = 769593246 ^ var20;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1674143397) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1344404485 ^ var20)) {
                    int var10000 = 2116650447 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1508596629
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1869227209 ^ var20)) {
                        var10000 = 1405717100 ^ var20;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        static {
            f1066[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1066[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
            f1066[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
            f1066[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
            f1066[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
            f1066[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
            f1066[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
            f1066[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
            f1066[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
            f1066[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
            f1066[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
            f1066[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
            f1066[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
            int var3 = new Random(-2424980328474951048L).nextInt();
            f1064 = -1433913927 ^ var3;
        }

        public static String tneurxzaps(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m940() {
            return new byte[]{
                22,
                42,
                21,
                1,
                54,
                14,
                60,
                83,
                71,
                100,
                19,
                111,
                17,
                32,
                79,
                8,
                15,
                109,
                111,
                55,
                87,
                60,
                93,
                76,
                24,
                108,
                13,
                78,
                126,
                99,
                51,
                113,
                7,
                76,
                41,
                84,
                114,
                27,
                36,
                52,
                20,
                100,
                3,
                125,
                84,
                46,
                45,
                24,
                97,
                50,
                8,
                93,
                73,
                94,
                8,
                10,
                95,
                28,
                116,
                99,
                12,
                93,
                26,
                70,
                24,
                64,
                15,
                97,
                79,
                83,
                7,
                16,
                63,
                82,
                79,
                22,
                52,
                125,
                83,
                72,
                89,
                106,
                104,
                11,
                43,
                65
            };
        }

        private static int m941(int par0, int par1) {
            return par0 ^ par1;
        }
    }

    private static final class QueuedPacket {
        private Packet<?> f1390;
        private long f1391;
        private List<PacketUtils.BlockHandle> f1392;
        private boolean f1393;
        private static int f1394;
        private transient int f1395;
        private static byte[] f1396 = m1170();
        private static String[] f1397 = new String[15];

        private QueuedPacket(Packet<?> par0, long par1, List<PacketUtils.BlockHandle> par2) {
        super();
            int var15 = 210460517 ^ 481887485;
            
            
            var15 = 1989787529 ^ var15;
            var15 = 1704221865 ^ 328716804 ^ Integer.parseInt("279472828");
            this.f1395 = 1625518859 ^ f1394;
            var15 = m1171(var15, 43387485);
            var15 = 1015388100 ^ var15;
            PacketUtils.QueuedPacket var7 = this;
            Packet var6 = par0;
            var7.f1390 = var6;
            var15 = 2133595728 ^ var15;
            PacketUtils.QueuedPacket var8 = this;
            long var10 = par1;
            var8.f1391 = var10;
            var15 = 1655282682 ^ var15;
            PacketUtils.QueuedPacket var9 = this;
            List var12 = par2;
            var9.f1392 = var12;
            var15 = 464106722 ^ var15;
        }

        static {
            f1397[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1397[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1397[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
            f1397[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
            f1397[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
            f1397[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
            f1397[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
            f1397[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1397[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1397[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1397[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
            f1397[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
            f1397[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
            f1397[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1397[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
            int var3 = new Random(6726766584436088835L).nextInt();
            f1394 = 2144947184 ^ var3;
        }

        public static String aldotwwsdb(byte[] par0, int par1) {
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
                byte[] var27 = f1396;
                int var31 = var7;
                byte[] var34 = f1396;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var28 = var27[var32];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var13[var17] = var23;
                var7++;
            }
        }

        private static byte[] m1170() {
            return new byte[]{124, 3, 89, 85, 71, 107};
        }

        private static int m1171(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
