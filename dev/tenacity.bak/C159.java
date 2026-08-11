package dev.tenacity;

import java.io.IOException;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.network.OldServerPinger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C159 extends C428 implements C389 {
    public static long SERVER_UPDATE_TIME;
    private final OldServerPinger f926;
    private final Map<String, Long> f927;
    private final Map<String, Boolean> f928;
    private Long f929;
    private static int f930;
    private transient int f931;
    private static byte[] f932 = m761();
    private static String[] f933 = new String[15];

    @Override
    public void onTickEvent(C322 par0) {
        int var7 = 1843642586 ^ 2072478051 ^ 869339157;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 766152033) {
            var7 ^= 2049968096;
            C159 var2 = this;
            Minecraft var3 = Minecraft.getMinecraft();
            ServerData var4 = var3.getCurrentServerData();
            var2.updateManually(var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -64310686) {
                var7 = 1847244879 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 766152033) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1531479108 ^ var7)) {
                int var10000 = 1054654446 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1929416679
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1710065369 ^ var7)) {
                    var10000 = 1809650914 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -64310686
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (245099653 ^ var7)) {
                        var10000 = 1565867017 ^ var7;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public C159() {
        super();
        int var15 = 776043830 ^ 35319233;
        
        
        var15 = 885606430 ^ var15;
        var15 = 1614501333 ^ 1610476984 ^ Integer.parseInt("659841156");
        this.f931 = 1758424503 ^ f930;
        var15 = 931216253 ^ var15;
        var15 = 54882862 ^ var15;
        C159 var3 = this;
        OldServerPinger var2 = new OldServerPinger();
        var3.f926 = var2;
        var15 = 2000909684 ^ var15;
        C159 var4 = this;
        HashMap var9 = new HashMap();
        var4.f927 = var9;
        var15 = 326226036 ^ var15;
        C159 var5 = this;
        HashMap var10 = new HashMap();
        var5.f928 = var10;
        var15 = 1660561334 ^ var15;
        C159 var6 = this;
        Object var11 = null;
        var6.f929 = (Long)var11;
        var15 = 231048743 ^ var15;
        C361 var7 = C361.INSTANCE;
        C385 var8 = var7.getEventProtocol();
        C159 var12 = this;
        var8.register(var12);
        var15 = 1051710498 ^ var15;
    }

    public static String getPing() {
        int var45;
        label256: {
            label264: {
                int var39 = 1242469536 ^ 1975687331 ^ 1528724898;
                var45 = 913646241 ^ var39;
                byte var0 = (byte)(1386697472 ^ var45);
                int var4 = var0;
                label253:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1791322110) {
                    var45 = 1521553038 ^ var45;
                    Minecraft var7 = mc;
                    byte var8 = var7.isSingleplayer();
                    if (var8 == (135683470 ^ var45)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1085467760) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1085467760) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (907957136 ^ var45));

                            int var69 = 1054609974 ^ var45;
                            throw new IllegalAccessException("double");
                        }

                        var45 = 2087343671 ^ var45;
                        Minecraft var9 = mc;
                        EntityPlayerSP var10 = var9.thePlayer;
                        if (var10 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1545577013) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1545577013) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (763285517 ^ var45));

                                int var68 = 1525801610 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 1310035254 ^ var45;
                            Minecraft var11 = mc;
                            NetHandlerPlayClient var12 = var11.getNetHandler();
                            if (var12 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -749980551) {
                                    break label264;
                                }

                                var45 = 1696335665 ^ var45;
                                Minecraft var13 = mc;
                                NetHandlerPlayClient var14 = var13.getNetHandler();
                                Minecraft var1 = mc;
                                EntityPlayerSP var34 = var1.thePlayer;
                                UUID var35 = var34.getUniqueID();
                                NetworkPlayerInfo var15 = var14.getPlayerInfo(var35);
                                NetworkPlayerInfo var5 = var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -72610318) {
                                    break label256;
                                }

                                var45 = 630131771 ^ var45;
                                NetworkPlayerInfo var16 = var5;
                                if (var16 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -673944533) {
                                        break label253;
                                    }

                                    var45 = 1557430434 ^ var45;
                                    NetworkPlayerInfo var17 = var5;
                                    int var18 = var17.getResponseTime();
                                    var4 = var18;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 829450553) {
                                        break label256;
                                    }

                                    var45 = 1400008949 ^ var45;
                                } else {
                                    var45 = 262598743 ^ var45;
                                }

                                C361 var19 = C361.INSTANCE;
                                C159 var20 = var19.getPingerUtils();
                                Long var21 = var20.getServerPing();
                                Long var6 = var21;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1427902829) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1427902829) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (809065330 ^ var45));

                                    int var64 = 1425660119 ^ var45;
                                    throw new IOException("double");
                                }

                                var45 = 1879986536 ^ var45;
                                byte var22 = C339.isOnHypixel();
                                if (var22 != (89271482 ^ var45)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 714171856) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 714171856) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (718529143 ^ var45)) {
                                                int var62 = 1485071579 ^ var45;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -675814744
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1672375993 ^ var45)
                                                    )
                                                 {
                                                    var62 = 1482207437 ^ var45;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    var45 = 1545818403 ^ var45;
                                    int var23 = var4;
                                    byte var36 = (byte)(1500609944 ^ var45);
                                    if (var23 == var36) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -880022326) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -880022326) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (860041297 ^ var45));

                                            int var61 = 1902754509 ^ var45;
                                            throw new IOException("double");
                                        }

                                        var45 = 896654026 ^ var45;
                                        Long var24 = var6;
                                        if (var24 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1610955419) {
                                                break label256;
                                            }

                                            var45 = 991031256 ^ var45;
                                            Long var25 = var6;
                                            long var26 = var25;
                                            long var2 = -1L;
                                            long var75;
                                            int var28 = (var75 = var26 - var2) == 0L ? 0 : (var75 < 0L ? -1 : 1);
                                            if (var28 != (1460750475 ^ var45)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1198898086) {
                                                    break label253;
                                                }

                                                var45 = 697115109 ^ var45;
                                                Long var29 = var6;
                                                int var30 = var29.intValue();
                                                var4 = var30;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -186430605) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -186430605) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                            == (667863549 ^ var45)) {
                                                            int var10000 = 263128314 ^ var45;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 432973306
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45)
                                                                    == (47395 ^ var45)) {
                                                                var10000 = 1019137703 ^ var45;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var45 = 1327171867 ^ var45;
                                            } else {
                                                var45 = 1721116926 ^ var45;
                                            }
                                        } else {
                                            var45 = m763(var45, 1569179430);
                                        }
                                    } else {
                                        var45 = 1760959980 ^ var45;
                                    }
                                } else {
                                    var45 = m763(var45, 886394063);
                                }
                            } else {
                                var45 = m763(var45, 200206074);
                            }
                        } else {
                            var45 = 1174105036 ^ var45;
                        }
                    } else {
                        var45 = m763(var45, 965819899);
                    }

                    int var31 = var4;
                    if (var31 != (830955637 ^ var45)) {
                        var45 = 1328518624 ^ var45;
                        int var32 = var4;
                        String var76 = String.valueOf(var32);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -179852117) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -179852117) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (591607878 ^ var45));

                            int var74 = 756755357 ^ var45;
                            throw new IOException("double");
                        }

                        var45 = 1683884480 ^ var45;
                        return var76;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1942289495) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1942289495) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1871695977 ^ var45));

                        int var73 = 1491639311 ^ var45;
                        throw new IOException("double");
                    }

                    var45 = 597097239 ^ var45;
                    String var33 = mlryrtilvk(m762(), var45);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1869817072) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1869817072) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (633723875 ^ var45));

                        int var72 = 1370055723 ^ var45;
                        throw new IllegalAccessException("double");
                    }

                    var45 = m763(var45, 2020655943);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 236777638) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var40) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                            case 432973306:
                                var45 = 1658538758 ^ var45;
                                break;
                            case 1393213739:
                                var45 = 1266927516 ^ var45;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 253033929) {
                        var45 = 991192044 ^ var45;
                        return var33;
                    }
                    break label264;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1198898086) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2060398271 ^ var45)) {
                        int var57 = 1524663730 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1791322110
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (740433275 ^ var45)) {
                            var57 = 711836087 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -673944533
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (600949414 ^ var45)) {
                                var57 = 252382656 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1393213739
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1852606015 ^ var45)) {
                                    var57 = 184252252 ^ var45;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 253033929) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1167997662 ^ var45)) {
                    int var70 = 480207447 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -749980551
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (991867095 ^ var45)) {
                        var70 = 1060740779 ^ var45;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -72610318) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1633110461 ^ var45)) {
                int var65 = 758340389 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 829450553
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (728868948 ^ var45)) {
                    var65 = 1291864597 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1610955419
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1254071678 ^ var45)) {
                        var65 = 1365770498 ^ var45;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public void updateManually(ServerData par0) {
        int var55;
        label167: {
            label166: {
                label175: {
                    var55 = 1650574398 ^ 430774451 ^ 869339157;
                    label149:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1089365186) {
                        var55 ^= 1025348917;
                        ServerData var2 = par0;
                        if (var2 == null) {
                            var55 = m763(var55, 1472283294);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1476211349) {
                            break label175;
                        }

                        var55 = 1938766720 ^ var55;
                        C159 var8 = this;
                        Map var9 = var8.f927;
                        ServerData var3 = par0;
                        String var34 = var3.serverIP;
                        Object var10 = var9.get(var34);
                        Long var11 = (Long)var10;
                        Long var7 = var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 880480616) {
                            break label166;
                        }

                        label162: {
                            var55 = 429131071 ^ var55;
                            Long var12 = var7;
                            if (var12 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -119850864) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -119850864) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (580724910 ^ var55));

                                    int var10000 = 980865131 ^ var55;
                                    throw new IOException("double");
                                }

                                var55 = 588966613 ^ var55;
                                Long var13 = var7;
                                long var14 = var13;
                                long var4 = SERVER_UPDATE_TIME;
                                long var16 = var14 + var4;
                                long var43 = System.currentTimeMillis();
                                long var71;
                                int var18 = (var71 = var16 - var43) == 0L ? 0 : (var71 < 0L ? -1 : 1);
                                if (var18 > (1006734791 ^ var55)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                            case 71515824:
                                                var55 ^= 390743223;
                                            case 733879068:
                                                break label162;
                                            case 870906090:
                                            default:
                                                break label167;
                                            case 1054387069:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -536056263) {
                                    break label166;
                                }

                                var55 ^= 438274039;
                            } else {
                                var55 = 956656930 ^ var55;
                            }

                            C159 var19 = this;
                            Map var20 = var19.f928;
                            ServerData var35 = par0;
                            String var36 = var35.serverIP;
                            byte var45 = (byte)(639502896 ^ var55);
                            Boolean var46 = Boolean.valueOf((boolean)var45);
                            Object var21 = var20.getOrDefault(var36, var46);
                            Boolean var22 = (Boolean)var21;
                            byte var23 = var22;
                            if (var23 == (639502896 ^ var55)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 821055873) {
                                    break label166;
                                }

                                var55 ^= 1820821558;
                                C159 var24 = this;
                                Map var25 = var24.f928;
                                ServerData var37 = par0;
                                String var38 = var37.serverIP;
                                byte var47 = (byte)(1251574279 ^ var55);
                                Boolean var48 = Boolean.valueOf((boolean)var47);
                                Object var26 = var25.put(var38, var48);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1422659634) {
                                    break label166;
                                }

                                var55 = 1913032528 ^ var55;
                                C159 var49 = this;
                                ServerData var6 = par0;
                                Runnable var50 = () -> {
                                    int var28x;
                                    label161: {
                                        label177: {
                                            label178: {
                                                label167: {
                                                    var28x = 1507599196 ^ 874753364 ^ 869339157;
                                                    label148:
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == -243994390) {
                                                        var28x ^= 578852707;

                                                        try {
                                                            C159 var2x = this;
                                                            OldServerPinger var6x = var2x.f926;
                                                            ServerData var3x = var6;
                                                            var6x.ping(var3x);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -445625357
                                                                )
                                                             {
                                                                break label167;
                                                            }

                                                            var28x ^= 957585926;
                                                        } catch (UnknownHostException var27x) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28x)) {
                                                                case -445625357:
                                                                    var28x = 1825147702 ^ var28x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                        == -2093215168) {
                                                                        var28x ^= 848494524;
                                                                        var27x.printStackTrace();
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                            == 397143969) {
                                                                            var28x ^= 387855595;
                                                                            break label161;
                                                                        }
                                                                        break label177;
                                                                    }
                                                                    break label178;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != 770481090) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                        != 770481090
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                    != (614154160 ^ var28x)
                                                            );

                                                            int var38x = 70289031 ^ var28x;
                                                            throw new IOException("double");
                                                        }

                                                        label155:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28x)) {
                                                                case 119474181:
                                                                    var28x ^= 1472483429;
                                                                case 171493530:
                                                                    break label155;
                                                                case 1437924773:
                                                                    break;
                                                                case 1573803360:
                                                                default:
                                                                    break label148;
                                                            }
                                                        }

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28x) != 63699057) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var26x) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28x)) {
                                                                case -1815209752:
                                                                    var28x = 1785835472 ^ var28x;
                                                                    break;
                                                                case -226061712:
                                                                    var28x = 1717091971 ^ var28x;
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -1069324693) {
                                                            break label177;
                                                        }

                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28x)) {
                                                                case 8647300:
                                                                default:
                                                                    break label178;
                                                                case 143665861:
                                                                    var28x ^= 1306731986;
                                                                    break label161;
                                                                case 1624483739:
                                                                    break;
                                                                case 1932243973:
                                                                    break label161;
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != 15012120) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                            == (59121059 ^ var28x)) {
                                                            int var10000x = 1805018087 ^ var28x;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == -243994390
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                    == (708857099 ^ var28x)) {
                                                                var10000x = 1762444372 ^ var28x;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                        == -1815209752
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                        == (1653435917 ^ var28x)) {
                                                                    var10000x = 10930898 ^ var28x;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                            == -226061712
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                                            == (124726995 ^ var28x)) {
                                                                        var10000x = 2001988188 ^ var28x;
                                                                        throw new RuntimeException();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -445625357) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != (841273459 ^ var28x)
                                                );

                                                int var39x = 1111504748 ^ var28x;
                                                throw new IOException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -2093215168) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != (1040185493 ^ var28x));

                                            int var35x = 663969092 ^ var28x;
                                            throw new IllegalAccessException("double");
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -1069324693) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == (1596930543 ^ var28x)) {
                                                int var36x = 240223412 ^ var28x;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == 397143969
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x)
                                                        == (1679320400 ^ var28x)) {
                                                    var36x = 445960036 ^ var28x;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    C159 var7x = this;
                                    Map var8x = var7x.f928;
                                    ServerData var15 = var6;
                                    String var16x = var15.serverIP;
                                    byte var4x = (byte)(904612127 ^ var28x);
                                    Boolean var19x = Boolean.valueOf((boolean)var4x);
                                    Object var9x = var8x.put(var16x, var19x);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == -1353037575) {
                                        var28x ^= 2022947749;
                                        C159 var10x = this;
                                        Map var11x = var10x.f927;
                                        ServerData var17 = var6;
                                        String var18x = var17.serverIP;
                                        long var20x = System.currentTimeMillis();
                                        Long var22x = var20x;
                                        Object var12x = var11x.put(var18x, var22x);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == 1808242130) {
                                            var28x = 1298419865 ^ var28x;
                                            return;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) != -1353037575) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == (1919825303 ^ var28x)) {
                                            int var33x = 1552329486 ^ var28x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == 1808242130
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28x) == (528261947 ^ var28x)) {
                                                var33x = 1351522864 ^ var28x;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                };
                                Thread var27 = new Thread(var50);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -990352719) {
                                    break label175;
                                }

                                var55 = 225342288 ^ var55;
                                var27.start();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1349783503) {
                                    break label166;
                                }

                                var55 ^= 515553142;
                            } else {
                                var55 = m763(var55, 223724352);
                            }
                        }

                        byte var28 = C339.isOnHypixel();
                        if (var28 != (726387056 ^ var55)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1516129153) {
                                break label166;
                            }

                            var55 = 626819008 ^ var55;
                            ServerData var29 = par0;
                            long var30 = var29.pingToServer;
                            long var51 = 1L;
                            long var72;
                            int var32 = (var72 = var30 - var51) == 0L ? 0 : (var72 < 0L ? -1 : 1);
                            if (var32 == (236435120 ^ var55)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                                        case 189661154:
                                            var55 = 752266627 ^ var55;
                                            return;
                                        case 1086784439:
                                        default:
                                            break label175;
                                        case 1478395597:
                                            return;
                                        case 1539206412:
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1891480960) {
                                break label149;
                            }

                            var55 = 1107053325 ^ var55;
                        } else {
                            var55 ^= 1688220877;
                        }

                        C159 var33 = this;
                        ServerData var39 = par0;
                        long var40 = var39.pingToServer;
                        Long var42 = var40;
                        var33.f929 = var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 2136993258) {
                            var55 = 1831528078 ^ var55;
                            return;
                        }
                        break label167;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1891480960) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1346038121 ^ var55)) {
                            int var60 = 1075341604 ^ var55;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1089365186
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (479250246 ^ var55)) {
                                var60 = 1045086226 ^ var55;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != -1476211349) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1322894322 ^ var55)) {
                        int var69 = 190913474 ^ var55;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -990352719
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1995636935 ^ var55)) {
                            var69 = 650026497 ^ var55;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 1516129153) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1961039837 ^ var55)) {
                    int var63 = 896237261 ^ var55;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 880480616
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1846558603 ^ var55)) {
                        var63 = 1300940652 ^ var55;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 821055873
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (889133967 ^ var55)) {
                            var63 = 1581830007 ^ var55;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -1349783503
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (108575511 ^ var55)) {
                                var63 = 1057594180 ^ var55;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == -536056263
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (1958277919 ^ var55)) {
                                    var63 = 1230623649 ^ var55;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == 1422659634
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) == (659999427 ^ var55)) {
                                        var63 = 191130625 ^ var55;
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
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != 2136993258) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var55) != (426207345 ^ var55));

        int var62 = 1753006649 ^ var55;
        throw new IOException("double");
    }

    public Long getServerPing() {
        int var5 = 2109695861 ^ 2093584405 ^ 869339157;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1791018071) {
            var5 = 88917080 ^ var5;
            C159 var1 = this;
            return var1.f929;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1791018071) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1709570965 ^ var5)) {
                int var10000 = 2081655761 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1084679831
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1653885924 ^ var5)) {
                    var10000 = 735759203 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f933[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f933[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f933[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f933[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f933[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f933[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f933[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f933[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f933[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f933[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f933[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f933[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f933[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f933[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f933[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var6 = 280417735 ^ 1461198537 ^ Integer.parseInt("659841156");
        int var3 = new Random(2226249192250105494L).nextInt();
        f930 = -642424897 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 131423315) {
            var6 = 946092216 ^ var6;
            long var0 = 30000L;
            SERVER_UPDATE_TIME = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 131423315) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1375718074 ^ var6)) {
                    int var10000 = 1839569190 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -990602862
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (66688458 ^ var6)) {
                        var10000 = 1415278977 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String mlryrtilvk(byte[] par0, int par1) {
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
            byte[] var27 = f932;
            int var31 = var7;
            byte[] var34 = f932;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m761() {
        return new byte[]{
            36,
            108,
            122,
            118,
            86,
            80,
            52,
            56,
            4,
            30,
            96,
            49,
            122,
            57,
            33,
            112,
            35,
            66,
            75,
            16,
            113,
            78,
            76,
            89,
            12,
            25,
            66,
            87,
            72,
            30,
            8,
            67,
            83,
            120,
            40,
            57,
            124,
            14,
            88,
            101
        };
    }

    private static byte[] m762() {
        return new byte[]{-23, -93, 73, 120};
    }

    private static int m763(int par0, int par1) {
        return par1 ^ par0;
    }
}
