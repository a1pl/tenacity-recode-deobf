package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.StringUtils;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C339 implements C389 {
    public static ServerData lastServer;
    private static boolean f2147;
    private static int f2148;
    private transient int f2149;
    private static byte[] f2150 = m2160();
    private static String[] f2151 = new String[13];

    public C339() {
        super();
        int var4 = 290082303 ^ 672472039;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 254316433:
                    var4 = 1294659687 ^ var4;
                case 220414203:
                    var4 = 215755587 ^ 690642046 ^ Integer.parseInt("1367593282");
                    this.f2149 = 970395906 ^ f2148;
                    var4 = m2180(var4, 1254863816);
                    return;
                case 287368593:
                    break;
                case 666329598:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public static ArrayList<String> getScoreboardLines() {
        Scoreboard var1;
        ScoreObjective var2;
        label93: {
            int var30;
            label92: {
                var30 = 1755728090 ^ 1360393455 ^ 1361797788;
                var30 = 919436961 ^ var30;
                Minecraft var0 = mc;
                WorldClient var3 = var0.theWorld;
                if (var3 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -223543230) {
                        var30 = 1994982634 ^ var30;
                        return new ArrayList<>();
                    }
                } else {
                    label90:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                            case 91518844:
                                break;
                            case 113621082:
                                var30 ^= 425011406;
                            case 2043806359:
                                Minecraft var5 = mc;
                                WorldClient var6 = var5.theWorld;
                                Scoreboard var7 = var6.getScoreboard();
                                var1 = var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 939804210) {
                                    var30 = 323642180 ^ var30;
                                    Scoreboard var8 = var1;
                                    if (var8 == null) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1571333102) {
                                            var30 = 2065007232 ^ var30;
                                            return new ArrayList<>();
                                        }
                                        break label92;
                                    }

                                    var30 = 99104318 ^ var30;
                                    Scoreboard var9 = var1;
                                    byte var20 = (byte)(1369628093 ^ var30);
                                    ScoreObjective var10 = var9.getObjectiveInDisplaySlot(var20);
                                    var2 = var10;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1927877150) {
                                        var30 = 1935902667 ^ var30;
                                        ScoreObjective var11 = var2;
                                        if (var11 == null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 369808313) {
                                                var30 = 337370586 ^ var30;
                                                return new ArrayList<>();
                                            }
                                            break label92;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var30)) {
                                                case 9003410:
                                                default:
                                                    break label92;
                                                case 56016263:
                                                    var30 = 1652703037 ^ var30;
                                                case 985952893:
                                                    break label93;
                                                case 1702872276:
                                            }
                                        }
                                    }
                                }
                            case 1522796888:
                            default:
                                break label90;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != 939804210) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1571259071 ^ var30)) {
                        int var10000 = 1006442876 ^ var30;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 1172645649
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1584789758 ^ var30)) {
                            var10000 = 659071245 ^ var30;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -223543230
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1033943259 ^ var30)) {
                                var10000 = 878970066 ^ var30;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 2063288337
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1032341848 ^ var30)) {
                                    var10000 = 625452460 ^ var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1927877150
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (794070123 ^ var30)) {
                                        var10000 = 1210646248 ^ var30;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == -1227604631
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (298705046 ^ var30)) {
                                            var10000 = 986124903 ^ var30;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) != -1571333102) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (1299104262 ^ var30)) {
                    int var39 = 850168650 ^ var30;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == 369808313
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var30) == (703704805 ^ var30)) {
                        var39 = 2124493741 ^ var30;
                        throw new IOException("double");
                    }
                }
            }
        }

        Scoreboard var12 = var1;
        ScoreObjective var21 = var2;
        Collection var13 = var12.getSortedScores(var21);
        Stream var14 = var13.stream();
        Scoreboard var22 = var1;
        Function var23 = par1 -> {
            int var11x = 1027939511 ^ 72579711 ^ 1361797788;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == 1105732259) {
                var11x = 1569790153 ^ var11x;
                Scoreboard var2x = var22;
                Score var3x = par1;
                String var6x = var3x.getPlayerName();
                ScorePlayerTeam var4 = var2x.getPlayersTeam(var6x);
                Score var7x = par1;
                String var8x = var7x.getPlayerName();
                return ScorePlayerTeam.formatPlayerName(var4, var8x);
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) != -1386158871) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == (1905708309 ^ var11x)) {
                    int var10000x = 748457633 ^ var11x;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == 1105732259
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11x) == (881129046 ^ var11x)) {
                        var10000x = 1043583951 ^ var11x;
                        throw new IOException();
                    }
                }
            }
        };
        Stream var15 = var14.map(var23);
        Collector var24 = Collectors.toList();
        Object var16 = var15.collect(var24);
        return (ArrayList<String>)var16;
    }

    public static boolean serverCheck(String par0) {
        int var28;
        label279: {
            label278: {
                label277: {
                    label302: {
                        var28 = 1290467179 ^ 1597703352 ^ 1361797788;
                        label275:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 399805050) {
                            var28 ^= 490383412;
                            Minecraft var1 = mc;
                            ServerData var4 = var1.getCurrentServerData();
                            if (var4 == null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -33436710) {
                                    var28 = 444367221 ^ var28;
                                    return (boolean)((byte)(1169995790 ^ var28));
                                }
                                break label302;
                            }

                            label272:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                    case 159658142:
                                        var28 ^= 405236291;
                                    case 254388651:
                                        break label272;
                                    case 752262232:
                                    default:
                                        break label302;
                                    case 1038385433:
                                }
                            }

                            String var6 = par0;
                            String var7 = var6.toLowerCase();
                            String var25 = var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1060805058) {
                                break label277;
                            }

                            var28 ^= 631322530;
                            Minecraft var8 = mc;
                            byte var9 = var8.isSingleplayer();
                            String var18;
                            if (var9 == (1648780442 ^ var28)) {
                                label240:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                        case 241696940:
                                            var28 ^= 833390220;
                                        case 1229514125:
                                            Minecraft var15 = mc;
                                            ServerData var16 = var15.getCurrentServerData();
                                            String var17 = var16.serverIP;
                                            var18 = var17.toLowerCase();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1621684046) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1621684046) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                        == (1447237767 ^ var28)) {
                                                        int var42 = 385386087 ^ var28;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 534614778
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                == (292847612 ^ var28)) {
                                                            var42 = 1915441076 ^ var28;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 770031730
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                    == (2056537808 ^ var28)) {
                                                                var42 = 690839714 ^ var28;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            var28 ^= 1590516502;
                                            break label240;
                                        case 771582770:
                                            break;
                                        case 2040553188:
                                        default:
                                            break label278;
                                    }
                                }
                            } else {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 305341651) {
                                    break label302;
                                }

                                var28 ^= 568489049;
                                var18 = ufafzhegxf(m2161(), var28);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 488670746) {
                                    break label277;
                                }

                                label262:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                        case 51225565:
                                            var28 ^= 1455665169;
                                            break label262;
                                        case 1436728963:
                                            break;
                                        case 1767612214:
                                        default:
                                            break label277;
                                        case 1955317894:
                                            break label262;
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 158913265) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var30) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                        case -1422063984:
                                            var28 = m2180(var28, 1607274604);
                                            break;
                                        case 534614778:
                                            var28 = m2180(var28, 156304097);
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1431668210) {
                                    break label277;
                                }

                                label254:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                        case 11205850:
                                            var28 ^= 1200425406;
                                        case 179016145:
                                            break label254;
                                        case 1077218050:
                                            break;
                                        case 1729144388:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1234413362) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (267899953 ^ var28));

                                            int var10000 = 1848481199 ^ var28;
                                            throw new IOException("double");
                                    }
                                }
                            }

                            String var3 = var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1765656576) {
                                break label279;
                            }

                            var28 ^= 310200220;
                            String var10 = var3;
                            StringBuilder var2 = new StringBuilder();
                            String var23 = ufafzhegxf(m2162(), var28);
                            StringBuilder var19 = var2.append(var23);
                            String var24 = var25;
                            StringBuilder var20 = var19.append(var24);
                            String var21 = var20.toString();
                            byte var11 = var10.endsWith(var21);
                            if (var11 == (526057116 ^ var28)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -86510368) {
                                    break label277;
                                }

                                var28 ^= 2076427945;
                                String var12 = var3;
                                String var22 = var25;
                                byte var13 = var12.equals(var22);
                                if (var13 == (1687762997 ^ var28)) {
                                    var28 = m2180(var28, 829380262);
                                    byte var14 = (byte)(1442213523 ^ var28);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1347193702) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1347193702) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (413813686 ^ var28));

                                        int var35 = 496491341 ^ var28;
                                        throw new IOException("double");
                                    }

                                    var28 = 482613877 ^ var28;
                                    return (boolean)var14;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 617202091) {
                                    break label278;
                                }

                                var28 ^= 1992517534;
                            } else {
                                var28 ^= 218145079;
                            }

                            byte var53 = (byte)(307912618 ^ var28);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1831666344) {
                                break label278;
                            }

                            label223:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                    case 59706113:
                                        var28 ^= 1517686544;
                                        break label223;
                                    case 112449472:
                                    default:
                                        break label275;
                                    case 871935564:
                                        break label223;
                                    case 1250746674:
                                }
                            }

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 198546502) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var29) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                    case -529293727:
                                        var28 ^= 1370588525;
                                        break;
                                    case 1096975834:
                                        var28 ^= 630433306;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1845474571) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                        case 77824104:
                                            var28 = 613253703 ^ var28;
                                            return (boolean)var53;
                                        case 1379664683:
                                        default:
                                            break label279;
                                        case 1629932826:
                                            return (boolean)var53;
                                        case 2139774250:
                                    }
                                }
                            }
                            break label278;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 399805050) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1926984740 ^ var28));

                        int var36 = 976776202 ^ var28;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -33436710) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (482954490 ^ var28)) {
                            int var51 = 312234263 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 305341651
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1315869674 ^ var28)) {
                                var51 = 1603985724 ^ var28;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1431668210) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1679980604 ^ var28)) {
                        int var45 = 1454023330 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -86510368
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (322806171 ^ var28)) {
                            var45 = 2104567451 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -529293727
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (858620621 ^ var28)) {
                                var45 = 679755760 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1096975834
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (428405369 ^ var28)) {
                                    var45 = 2067740392 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1060805058
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1446252893 ^ var28)) {
                                        var45 = 1660230579 ^ var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 488670746
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1255512288 ^ var28)) {
                                            var45 = 199576413 ^ var28;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1831666344) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (931852877 ^ var28)) {
                    int var37 = 778616398 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1422063984
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (160116170 ^ var28)) {
                        var37 = 378326466 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 617202091
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (463512105 ^ var28)) {
                            var37 = 1381206766 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1845474571
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1491936253 ^ var28)) {
                                var37 = 8329556 ^ var28;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1765656576) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1971558342 ^ var28));

        int var41 = 375413143 ^ var28;
        throw new IllegalAccessException("double");
    }

    public static boolean isGeniuneHypixel() {
        int var7;
        label133: {
            label139: {
                var7 = 1187988897 ^ 482821368 ^ 1361797788;
                var7 = 985193215 ^ var7;
                byte var0 = isOnHypixel();
                if (var0 != (832289082 ^ var7)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1931621935) {
                        break label133;
                    }

                    var7 ^= 1740187434;
                    byte var1 = f2147;
                    if (var1 == (1445109264 ^ var7)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1324027774) {
                            var7 ^= 1769922745;
                            byte var2 = (byte)(1063026344 ^ var7);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -85723831) {
                                var7 = 2002001016 ^ var7;

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7) != 194017148) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var6) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7)) {
                                        case -1762968623:
                                            var7 = m2180(var7, 632742165);
                                            break;
                                        case 1078138506:
                                            var7 = 1600382142 ^ var7;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1151585416) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1151585416) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1258096374 ^ var7));

                                        int var10000 = 746281517 ^ var7;
                                        throw new RuntimeException("double");
                                    }

                                    var7 = m2180(var7, 644257221);
                                    return (boolean)var2;
                                }
                            }
                            break label133;
                        }
                        break label139;
                    }

                    label110:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 13553592:
                            default:
                                break label133;
                            case 115557405:
                                var7 ^= 1107608514;
                            case 1285538989:
                                break label110;
                            case 2017970436:
                        }
                    }
                } else {
                    label117:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                            case 1935227:
                                var7 ^= 633201896;
                                break label117;
                            case 1135631520:
                                break;
                            case 1166357734:
                            default:
                                break label139;
                            case 1907306560:
                                break label117;
                        }
                    }
                }

                byte var18 = (byte)(338058706 ^ var7);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1590497648) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1590497648) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (183164326 ^ var7));

                    int var17 = 407745168 ^ var7;
                    throw new IllegalAccessException("double");
                }

                var7 = 623595128 ^ var7;
                return (boolean)var18;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1324027774) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1563657018 ^ var7));

            int var16 = 558323920 ^ var7;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2006409903) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (91123151 ^ var7)) {
                int var12 = 307851426 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1762968623
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1157089835 ^ var7)) {
                    var12 = 822847535 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1931621935
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1569499488 ^ var7)) {
                        var12 = 2083941759 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -85723831
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (958995042 ^ var7)) {
                            var12 = 758793628 ^ var7;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    public static boolean isOnHypixel() {
        int var47 = 347315521 ^ 1667257004 ^ 1361797788;
        var47 = 1791723247 ^ var47;
        Minecraft var0 = mc;
        byte var5 = var0.isSingleplayer();
        if (var5 != (1278421918 ^ var47)) {
            var47 = m2180(var47, 287605503);
            return (boolean)((byte)(1561831777 ^ var47));
        }

        label360: {
            label361: {
                label356: {
                    label337: {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1637440754) {
                            var47 ^= 585880549;
                            Minecraft var6 = mc;
                            ServerData var7 = var6.getCurrentServerData();
                            if (var7 == null) {
                                var47 = m2180(var47, 869224730);
                                return (boolean)((byte)(1561831777 ^ var47));
                            }

                            label293:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1992803291) {
                                var47 ^= 478819111;
                                Minecraft var8 = mc;
                                ServerData var9 = var8.getCurrentServerData();
                                String var10 = var9.serverIP;
                                if (var10 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1835640093) {
                                        var47 = 793076285 ^ var47;
                                        return (boolean)((byte)(1561831777 ^ var47));
                                    }
                                    break label356;
                                }

                                var47 = m2180(var47, 1857579521);
                                ArrayList var11 = getScoreboardLines();
                                ArrayList var2 = var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -413857048) {
                                    break label337;
                                }

                                var47 ^= 1773842483;
                                ArrayList var12 = var2;
                                byte var13 = var12.isEmpty();
                                if (var13 == (1968181614 ^ var47)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1434416269) {
                                        break label360;
                                    }

                                    var47 = 1568782138 ^ var47;
                                    ArrayList var14 = var2;
                                    byte var1 = (byte)(684828244 ^ var47);
                                    Object var15 = var14.get(var1);
                                    String var16 = (String)var15;
                                    String var3 = var16;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1183658657) {
                                        break label361;
                                    }

                                    var47 = 1913613716 ^ var47;
                                    String var17 = var3;
                                    String var40 = ufafzhegxf(m2166(), var47);
                                    byte var18 = var17.equals(var40);
                                    if (var18 != (1524550592 ^ var47)) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                                case 1044506:
                                                    var47 ^= 47507322;
                                                    return (boolean)((byte)(1477061819 ^ var47));
                                                case 473421202:
                                                default:
                                                    break label293;
                                                case 590924419:
                                                    return (boolean)((byte)(1477061819 ^ var47));
                                                case 1472478377:
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -688497150) {
                                        break label360;
                                    }

                                    var47 ^= 1776609208;
                                    String var19 = var3;
                                    String var41 = ufafzhegxf(m2163(), var47);
                                    byte var20 = var19.equals(var41);
                                    if (var20 != (859450488 ^ var47)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1714330687) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1758890330) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (37249397 ^ var47)) {
                                                    int var10000 = 428978965 ^ var47;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1714330687
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                            == (986873274 ^ var47)) {
                                                        var10000 = 847264663 ^ var47;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var47 ^= 1798308034;
                                        return (boolean)((byte)(1477061819 ^ var47));
                                    }

                                    label280:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                            case 54560018:
                                                var47 ^= 147481670;
                                                break label280;
                                            case 652401249:
                                            default:
                                                break label356;
                                            case 736778297:
                                                break;
                                            case 934179092:
                                                break label280;
                                        }
                                    }
                                } else {
                                    label313:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                            case 44774088:
                                            default:
                                                break label337;
                                            case 55268501:
                                                var47 ^= 1319131472;
                                            case 718372732:
                                                break label313;
                                            case 1774794106:
                                        }
                                    }
                                }

                                Minecraft var22 = mc;
                                ServerData var23 = var22.getCurrentServerData();
                                String var24 = var23.serverIP;
                                String var25 = var24.toLowerCase();
                                String var44 = var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -545111567) {
                                    break label356;
                                }

                                var47 = 250398599 ^ var47;
                                String var26 = var44;
                                String var42 = ufafzhegxf(m2164(), var47);
                                byte var27 = var26.contains(var42);
                                if (var27 == (891064249 ^ var47)) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                            case 115827562:
                                                var47 ^= 2068000151;
                                            case 940472098:
                                                return (boolean)((byte)(1314890286 ^ var47));
                                            case 179296683:
                                            default:
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -440283215) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (749159427 ^ var47)
                                                        )
                                                     {
                                                        int var78 = 538871009 ^ var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1929187698
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47)
                                                                == (1333003250 ^ var47)) {
                                                            var78 = 1958366251 ^ var47;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            case 1136699084:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1461420599) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1461420599) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (600261303 ^ var47));

                                    int var77 = 377041519 ^ var47;
                                    throw new IOException("double");
                                }

                                var47 = 2104678333 ^ var47;
                                Minecraft var28 = mc;
                                EntityPlayerSP var29 = var28.thePlayer;
                                if (var29 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1131593762) {
                                        var47 = 2090965351 ^ var47;
                                        return (boolean)((byte)(886030690 ^ var47));
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1131593762) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1589338701 ^ var47));

                                    int var76 = 1660648931 ^ var47;
                                    throw new RuntimeException("double");
                                }

                                var47 = 2037009861 ^ var47;
                                Minecraft var30 = mc;
                                EntityPlayerSP var31 = var30.thePlayer;
                                String var32 = var31.getClientBrand();
                                String var4 = var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2011124215) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2011124215) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (788832821 ^ var47));

                                    int var75 = 1201928234 ^ var47;
                                    throw new IOException("double");
                                }

                                var47 = 144018638 ^ var47;
                                String var33 = var4;
                                if (var33 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -863188871) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1068407342) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1776455613 ^ var47)) {
                                                int var70 = 1406474820 ^ var47;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -863188871
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (445225198 ^ var47)) {
                                                    var70 = 1673654502 ^ var47;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var47 = 1494112826 ^ var47;
                                    String var34 = var4;
                                    String var43 = ufafzhegxf(m2165(), var47);
                                    byte var35 = var34.startsWith(var43);
                                    if (var35 != (1621082933 ^ var47)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 83761579) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 83761579) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (1421217326 ^ var47));

                                            int var69 = 51154800 ^ var47;
                                            throw new RuntimeException("double");
                                        }

                                        var47 = 575502122 ^ var47;
                                        byte var39 = (byte)(1121104926 ^ var47);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 378904826) {
                                            var47 = m2180(var47, 264791348);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var47) != 90421337) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var48) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var47)) {
                                                    case 186079953:
                                                        var47 = 613707794 ^ var47;
                                                        break;
                                                    case 1758890330:
                                                        var47 = 1223445091 ^ var47;
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 800381504) {
                                                var47 = 961454782 ^ var47;
                                                return (boolean)var39;
                                            }
                                        }
                                        break label293;
                                    }

                                    var47 = 1306188636 ^ var47;
                                } else {
                                    var47 = 349471078 ^ var47;
                                }

                                byte var83 = (byte)(759502953 ^ var47);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1781056329) {
                                    var47 = 301801887 ^ var47;
                                    return (boolean)var83;
                                }
                                break label361;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1637440754) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1036907195 ^ var47)) {
                                int var64 = 1682681943 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1992803291
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (532709453 ^ var47)) {
                                    var64 = 84459200 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 186079953
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (734634714 ^ var47)) {
                                        var64 = 2076019029 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 378904826
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1449595981 ^ var47)) {
                                            var64 = 261876655 ^ var47;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 800381504
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1722743014 ^ var47)) {
                                                var64 = 231210171 ^ var47;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -413857048) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != (938380225 ^ var47));

                    int var80 = 1682952674 ^ var47;
                    throw new IOException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1835640093) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1785479851 ^ var47)) {
                        int var81 = 1164544432 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -545111567
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1273703344 ^ var47)) {
                            var81 = 852583450 ^ var47;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1183658657) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (655519049 ^ var47)) {
                    int var72 = 850735436 ^ var47;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1781056329
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1316398279 ^ var47)) {
                        var72 = 926261431 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1501689063
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1638088265 ^ var47)) {
                            var72 = 1133142752 ^ var47;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -688497150) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1164023455 ^ var47)) {
                int var62 = 806049216 ^ var47;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1434416269
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (285555340 ^ var47)) {
                    var62 = 1231241573 ^ var47;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static boolean hasPlayerCountInfo() {
        int var16 = 1509024277 ^ 253156897 ^ 1361797788;
        var16 = 594975931 ^ var16;
        ArrayList var0 = getScoreboardLines();
        Iterator var4 = var0.iterator();
        Iterator var2 = var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 634785945) {
            var16 ^= 2025882998;

            label133:
            while (true) {
                Iterator var5 = var2;
                byte var6 = var5.hasNext();
                if (var6 == (1551517541 ^ var16)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                            case 53261865:
                                var16 ^= 87631747;
                            case 453014750:
                                return (boolean)((byte)(1497587942 ^ var16));
                            case 882046351:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -904198350) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (183014847 ^ var16));

                                int var28 = 1488717878 ^ var16;
                                throw new RuntimeException("double");
                            case 1957131787:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -472761558) {
                    var16 ^= 151265893;
                    Iterator var8 = var2;
                    Object var9 = var8.next();
                    String var10 = (String)var9;
                    String var3 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1410127870) {
                        var16 ^= 1609816268;
                        String var11 = var3;
                        String var1 = ufafzhegxf(m2167(), var16);
                        byte var12 = var11.matches(var1);
                        if (var12 == (177061324 ^ var16)) {
                            var16 = m2180(var16, 1920446169);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -942630741) {
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1439969287) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1048854364 ^ var16)) {
                                        int var26 = 1173763291 ^ var16;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -942630741
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (818835518 ^ var16)) {
                                            var26 = 647063918 ^ var16;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            var16 = m2180(var16, 1375250425);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16) != 259331979) {
                                    throw null;
                                }

                                throw new IllegalAccessException();
                            } catch (IllegalAccessException var17) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                    case 295817961:
                                        var16 = 867363471 ^ var16;
                                        break;
                                    case 1209378657:
                                        var16 = 948200510 ^ var16;
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1942583664) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1942583664) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (860194537 ^ var16));

                                    int var25 = 2071830156 ^ var16;
                                    throw new IOException("double");
                                }

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                        case 32843024:
                                            var16 ^= 1308399543;
                                            continue label133;
                                        case 854256952:
                                            break;
                                        case 1306830336:
                                            continue label133;
                                        case 1742994419:
                                        default:
                                            break label133;
                                    }
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1416490592) {
                            var16 = 1070122035 ^ var16;
                            return (boolean)((byte)(893745662 ^ var16));
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1416490592) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1131161251 ^ var16)) {
                        int var10000 = 2038996597 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1410127870
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2038901715 ^ var16)) {
                            var10000 = 1678130770 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -472761558
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1612648883 ^ var16)) {
                                var10000 = 1817221627 ^ var16;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 634785945) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (301598552 ^ var16));

        int var24 = 1893542120 ^ var16;
        throw new IOException("double");
    }

    public static boolean isPreGame() {
        int var3 = 443115171 ^ 1883953909 ^ 1361797788;
        var3 = 1026069014 ^ var3;
        return hasPlayerCountInfo();
    }

    public static boolean isInLobby() {
        int var49;
        label287: {
            label300: {
                var49 = 1545283160 ^ 1854786191 ^ 1361797788;
                var49 = 776329161 ^ var49;
                Minecraft var0 = mc;
                WorldClient var5 = var0.theWorld;
                if (var5 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1875037202) {
                        var49 = 759932842 ^ var49;
                        return (boolean)((byte)(1622408745 ^ var49));
                    }
                } else {
                    var49 = m2180(var49, 1109523898);
                    ArrayList var6 = getScoreboardLines();
                    Iterator var7 = var6.iterator();
                    Iterator var2 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 2127372736) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 2127372736) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1737807816 ^ var49));

                        int var66 = 1422049901 ^ var49;
                        throw new IOException("double");
                    }

                    var49 = 494525316 ^ var49;

                    label284:
                    while (true) {
                        Iterator var8 = var2;
                        byte var9 = var8.hasNext();
                        if (var9 == (312508348 ^ var49)) {
                            var49 ^= 1129668819;
                            Minecraft var19 = mc;
                            WorldClient var20 = var19.theWorld;
                            List var21 = var20.getLoadedEntityList();
                            List var38 = var21;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1884750982) {
                                break;
                            }

                            var49 = 790931912 ^ var49;
                            byte var22 = (byte)(2127672999 ^ var49);
                            int var39 = var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -158485189) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -158485189) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (209452321 ^ var49));

                                int var65 = 1670763520 ^ var49;
                                throw new IOException("double");
                            }

                            var49 = 39944410 ^ var49;

                            while (true) {
                                int var23 = var39;
                                List var34 = var38;
                                int var35 = var34.size();
                                if (var23 >= var35) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                            case 26547490:
                                                var49 ^= 880227510;
                                                return (boolean)((byte)(1221001931 ^ var49));
                                            case 279396734:
                                                break;
                                            case 796307286:
                                            default:
                                                break label284;
                                            case 1325141889:
                                                return (boolean)((byte)(1221001931 ^ var49));
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -444484629) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -444484629) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1966746461 ^ var49));

                                    int var64 = 1257002866 ^ var49;
                                    throw new RuntimeException("double");
                                }

                                var49 = 1340217676 ^ var49;
                                List var25 = var38;
                                int var36 = var39;
                                Object var26 = var25.get(var36);
                                Entity var27 = (Entity)var26;
                                Entity var40 = var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1701742199) {
                                    break label300;
                                }

                                var49 = 1437939309 ^ var49;
                                Entity var28 = var40;
                                if (var28 != null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 926468835) {
                                        break label284;
                                    }

                                    var49 ^= 742748262;
                                    Entity var29 = var40;
                                    String var30 = var29.getName();
                                    String var37 = ufafzhegxf(m2168(), var49);
                                    byte var31 = var30.equals(var37);
                                    if (var31 != (1252157754 ^ var49)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1427327442) {
                                            var49 = 96064648 ^ var49;
                                            return (boolean)((byte)(1327218099 ^ var49));
                                        }
                                        break label284;
                                    }

                                    var49 = m2180(var49, 872224623);
                                } else {
                                    var49 = m2180(var49, 532178697);
                                }

                                var39 += 2036301396 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -889458005) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1941384170) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (532036835 ^ var49)) {
                                            int var60 = 1459490649 ^ var49;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -889458005
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (578970045 ^ var49)) {
                                                var60 = 411634674 ^ var49;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                label224:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var49)) {
                                        case 187268507:
                                            var49 ^= 1530026184;
                                        case 960255666:
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 45308093) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var44) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                                    case -1229937094:
                                                        var49 = 1060554555 ^ var49;
                                                        break label224;
                                                    case 325661929:
                                                        var49 = 1267594593 ^ var49;
                                                        break label224;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }
                                        case 717570248:
                                            break;
                                        case 1601724187:
                                        default:
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 94368067) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (972828922 ^ var49));

                                            int var59 = 810621207 ^ var49;
                                            throw new RuntimeException("double");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1325834211) {
                                    break label284;
                                }

                                var49 ^= 357623169;
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1794900512) {
                            break;
                        }

                        var49 = 1677165980 ^ var49;
                        Iterator var10 = var2;
                        Object var11 = var10.next();
                        String var12 = (String)var11;
                        String var3 = var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1967140605) {
                            break label300;
                        }

                        var49 = 1281421609 ^ var49;
                        String var13 = var3;
                        String var14 = StringUtils.stripControlCodes(var13);
                        String var15 = var14.toLowerCase();
                        String var4 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -373794743) {
                            break;
                        }

                        var49 = 1830429369 ^ var49;
                        String var16 = var4;
                        String var1 = ufafzhegxf(m2169(), var49);
                        byte var17 = var16.contains(var1);
                        if (var17 != (1345137072 ^ var49)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -2123805310) {
                                var49 = 1493393360 ^ var49;
                                return (boolean)((byte)(154039905 ^ var49));
                            }
                            break label287;
                        }

                        var49 = m2180(var49, 1838166505);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -303512887) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -303512887) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != (1686313952 ^ var49));

                            int var10000 = 2110908739 ^ var49;
                            throw new IllegalAccessException("double");
                        }

                        var49 = 675248487 ^ var49;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var49) != 162302442) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var45) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var49)) {
                                case -1408038416:
                                    var49 = m2180(var49, 351869011);
                                    break;
                                case 1941384170:
                                    var49 = 1326291984 ^ var49;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 198953832) {
                                break label287;
                            }

                            var49 = 333121233 ^ var49;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != 1232319232) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (93346140 ^ var49)) {
                        int var67 = 594803457 ^ var49;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -373794743
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1186190435 ^ var49)) {
                            var67 = 834179707 ^ var49;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1427327442
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1725073631 ^ var49)) {
                                var67 = 2060798225 ^ var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1408038416
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2029693073 ^ var49)) {
                                    var67 = 24523679 ^ var49;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1325834211
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (227076561 ^ var49)) {
                                        var67 = 1032440709 ^ var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1884750982
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (907907943 ^ var49)) {
                                            var67 = 1742730015 ^ var49;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1794900512
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (2084637381 ^ var49)) {
                                                var67 = 1148557404 ^ var49;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 926468835
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1171610086 ^ var49)
                                                    )
                                                 {
                                                    var67 = 162059877 ^ var49;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 1875037202
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49)
                                                            == (6337025 ^ var49)) {
                                                        var67 = 621204558 ^ var49;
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
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -1967140605) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1751662246 ^ var49)) {
                    int var62 = 2120128864 ^ var49;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == -1701742199
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1292562867 ^ var49)) {
                        var62 = 621740221 ^ var49;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) != -2123805310) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (1643071231 ^ var49)) {
                int var57 = 361856497 ^ var49;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == 198953832
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var49) == (9071204 ^ var49)) {
                    var57 = 1566857214 ^ var49;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static boolean isHostsRedirectingHypixel() throws IOException {
        int var24;
        label122: {
            int var22 = 1482283184 ^ 1609492251 ^ 1361797788;
            var24 = 746674023 ^ var22;
            StringBuilder var0 = new StringBuilder();
            String var12 = ufafzhegxf(m2170(), var24);
            String var13 = System.getenv(var12);
            StringBuilder var2 = var0.append(var13);
            String var14 = ufafzhegxf(m2171(), var24);
            StringBuilder var3 = var2.append(var14);
            String var4 = var3.toString();
            byte var15 = (byte)(2048723536 ^ var24);
            String[] var16 = new String[var15];
            Path var5 = Paths.get(var4, var16);
            Path var1 = var5;
            label101:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -790080893) {
                var24 = 1887953262 ^ var24;
                Path var6 = var1;
                byte var17 = (byte)(177924926 ^ var24);
                LinkOption[] var18 = new LinkOption[var17];
                byte var7 = Files.notExists(var6, var18);
                if (var7 == (177924926 ^ var24)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1423399408) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1062082200) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1506652907 ^ var24)) {
                                int var31 = 835145664 ^ var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1423399408
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (2088884217 ^ var24)) {
                                    var31 = 840669874 ^ var24;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var24 = 1567465042 ^ var24;
                    Path var8 = var1;
                    Stream var9 = Files.lines(var8);
                    Predicate var19 = par0 -> {
                        int var7x = 416958334 ^ 1877604315 ^ 1361797788;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 818319817) {
                            var7x = 320377367 ^ var7x;
                            String var1x = par0;
                            String var3x = var1x.toLowerCase();
                            String var2x = ufafzhegxf(m2179(), var7x);
                            return var3x.contains(var2x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1476263567) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (888615356 ^ var7x)) {
                                int var10000x = 1912572186 ^ var7x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == 818319817
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (277637584 ^ var7x)) {
                                    var10000x = 1256928143 ^ var7x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    byte var10 = var9.anyMatch(var19);
                    if (var10 != (1475835244 ^ var24)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1078219934) {
                            break label101;
                        }

                        var24 ^= 1009532091;
                        byte var11 = (byte)(1809533398 ^ var24);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1591365307) {
                            break label122;
                        }

                        var24 = 1377817346 ^ var24;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var24) != 267178552) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var23) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                                case -836446551:
                                    var24 = 1495415777 ^ var24;
                                    break;
                                case 1062082200:
                                    var24 = 1729061863 ^ var24;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 120916387) {
                            break label122;
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                case 197048498:
                                    var24 = 523337145 ^ var24;
                                    return (boolean)var11;
                                case 678914515:
                                    return (boolean)var11;
                                case 1565205588:
                                default:
                                    break label101;
                                case 1831960650:
                            }
                        }
                    }

                    var24 ^= 1314603525;
                } else {
                    var24 = 322362455 ^ var24;
                }

                byte var37 = (byte)(430716777 ^ var24);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -849233080) {
                    var24 = 1719397348 ^ var24;
                    return (boolean)var37;
                }
                break label122;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -836446551) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1732763211 ^ var24)) {
                    int var10000 = 1615958598 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -790080893
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (15797856 ^ var24)) {
                        var10000 = 836219036 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1078219934
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (953469626 ^ var24)) {
                            var10000 = 1126112258 ^ var24;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 120916387) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (188854995 ^ var24)) {
                int var33 = 1742435909 ^ var24;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1591365307
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (2088190924 ^ var24)) {
                    var33 = 1427137348 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -849233080
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1920105891 ^ var24)) {
                        var33 = 1571150731 ^ var24;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -21044117
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (143002708 ^ var24)) {
                            var33 = 80581940 ^ var24;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public static void updateRedirecting() throws IOException {
        int var3 = 1987540548 ^ 824137389 ^ 1361797788;
        var3 = 2008244348 ^ var3;
        boolean var0 = isHostsRedirectingHypixel();
        f2147 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 260116555) {
            var3 = 594245663 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != 260116555) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1557914860 ^ var3)) {
                    int var10000 = 1438019164 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 349884594
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1207073898 ^ var3)) {
                        var10000 = 885703682 ^ var3;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static boolean isOnSameTeam(EntityLivingBase par0) {
        int var10 = 667840393 ^ 758012749 ^ 1361797788;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -564481342) {
            var10 ^= 1710417983;
            EntityLivingBase var1 = par0;
            byte var2 = var1 instanceof EntityPlayer;
            if (var2 == (1043971687 ^ var10)) {
                var10 = 1753363352 ^ var10;
                EntityLivingBase var3 = par0;
                return C296.hasTeamColor(var3);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -238161095) {
                var10 = 498575314 ^ var10;
                EntityLivingBase var5 = par0;
                EntityPlayer var6 = (EntityPlayer)var5;
                return C296.isSameTeam(var6);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -238161095) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (249708825 ^ var10)) {
                int var10000 = 1704485819 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -564481342
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2019458017 ^ var10)) {
                    var10000 = 1957823333 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1243844614
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2093362030 ^ var10)) {
                        var10000 = 1244776449 ^ var10;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static int getBedwarsStatus() {
        int var71;
        label351: {
            label361: {
                var71 = 1830087093 ^ 1430653102 ^ 1361797788;
                var71 = 465127446 ^ var71;
                Minecraft var0 = mc;
                WorldClient var7 = var0.theWorld;
                if (var7 == null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1777967989) {
                        var71 = 1088441902 ^ var71;
                        return (byte)(-840992192 ^ var71);
                    }
                } else {
                    label381: {
                        label347: {
                            label346:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                    case 240515240:
                                        var71 ^= 1754129095;
                                    case 1107156456:
                                        Minecraft var9 = mc;
                                        WorldClient var10 = var9.theWorld;
                                        Scoreboard var11 = var10.getScoreboard();
                                        Scoreboard var2 = var11;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -764851536) {
                                            break label346;
                                        }

                                        var71 ^= 607902183;
                                        Scoreboard var12 = var2;
                                        if (var12 == null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -206076535) {
                                                var71 = 282881380 ^ var71;
                                                return (byte)(-782933462 ^ var71);
                                            }
                                            break label361;
                                        }

                                        var71 ^= 1747119067;
                                        Scoreboard var13 = var2;
                                        byte var1 = (byte)(1448352619 ^ var71);
                                        ScoreObjective var14 = var13.getObjectiveInDisplaySlot(var1);
                                        ScoreObjective var3 = var14;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1298080942) {
                                            break label347;
                                        }

                                        var71 ^= 1347359760;
                                        ScoreObjective var15 = var3;
                                        if (var15 == null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 819493840) {
                                                var71 = 2132412285 ^ var71;
                                                return (byte)(-2030110728 ^ var71);
                                            }
                                            break label346;
                                        }

                                        var71 = 168598625 ^ var71;
                                        ScoreObjective var17 = var3;
                                        String var18 = var17.getDisplayName();
                                        String var19 = m2157(var18);
                                        String var51 = ufafzhegxf(m2177(), var71);
                                        byte var20 = var19.contains(var51);
                                        if (var20 == (202871579 ^ var71)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1622972632) {
                                                var71 = 742774878 ^ var71;
                                                return (byte)(-542264134 ^ var71);
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1622972632) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != (303321974 ^ var71));

                                            int var93 = 768362251 ^ var71;
                                            throw new RuntimeException("double");
                                        }

                                        var71 = m2180(var71, 1270000841);
                                        ArrayList var22 = getScoreboardLines();
                                        Iterator var23 = var22.iterator();
                                        Iterator var4 = var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1026162322) {
                                            var71 ^= 1993200184;

                                            while (true) {
                                                Iterator var24 = var4;
                                                byte var25 = var24.hasNext();
                                                if (var25 == (828960234 ^ var71)) {
                                                    var71 = m2180(var71, 236548243);
                                                    return (byte)(-1064410490 ^ var71);
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1958252719) {
                                                    break label381;
                                                }

                                                var71 ^= 1891191862;
                                                Iterator var27 = var4;
                                                Object var28 = var27.next();
                                                String var29 = (String)var28;
                                                String var5 = var29;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 244125410) {
                                                    break label361;
                                                }

                                                var71 ^= 1535372132;
                                                String var30 = var5;
                                                String var31 = m2157(var30);
                                                String var60 = var31;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -762161728) {
                                                    break label346;
                                                }

                                                var71 = 1958860402 ^ var71;
                                                String var32 = var60;
                                                String var52 = ufafzhegxf(m2176(), var71);
                                                String[] var33 = var32.split(var52);
                                                String[] var6 = var33;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1956439635) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1239060357) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                            == (1021151566 ^ var71)) {
                                                            int var90 = 1299397314 ^ var71;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 1578241665
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                    == (1506433969 ^ var71)) {
                                                                var90 = 493377218 ^ var71;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                        == 1956439635
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                        == (1356452833 ^ var71)) {
                                                                    var90 = 667846035 ^ var71;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var71 = 657406900 ^ var71;
                                                String[] var34 = var6;
                                                int var35 = var34.length;
                                                byte var53 = (byte)(1237100415 ^ var71);
                                                if (var35 > var53) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1306868722) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1306868722
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                != (1475808211 ^ var71)
                                                        );

                                                        int var79 = 992597801 ^ var71;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var71 ^= 439874959;
                                                    String[] var36 = var6;
                                                    byte var54 = (byte)(1401639664 ^ var71);
                                                    String var37 = var36[var54];
                                                    String var55 = ufafzhegxf(m2175(), var71);
                                                    byte var38 = var37.startsWith(var55);
                                                    if (var38 != (1401639665 ^ var71)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1671784566) {
                                                            var71 = 1643165782 ^ var71;
                                                            return (byte)(846981799 ^ var71);
                                                        }
                                                        break label346;
                                                    }

                                                    var71 = 781761116 ^ var71;
                                                } else {
                                                    label332:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                                            case 249417016:
                                                                var71 ^= 336507724;
                                                            case 870217191:
                                                                break label332;
                                                            case 1498406152:
                                                                break;
                                                            case 1948388153:
                                                            default:
                                                                break label347;
                                                        }
                                                    }

                                                    String var40 = var60;
                                                    String var56 = ufafzhegxf(m2172(), var71);
                                                    byte var41 = var40.equals(var56);
                                                    if (var41 != (1571951666 ^ var71)) {
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                                                case 92887698:
                                                                    var71 ^= 1780287641;
                                                                    return (byte)(934223018 ^ var71);
                                                                case 410892346:
                                                                default:
                                                                    break label361;
                                                                case 934553173:
                                                                    return (byte)(934223018 ^ var71);
                                                                case 1498147989:
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -309288558) {
                                                        break label346;
                                                    }

                                                    var71 = 367158000 ^ var71;
                                                    String var42 = var60;
                                                    String var57 = ufafzhegxf(m2178(), var71);
                                                    byte var43 = var42.startsWith(var57);
                                                    if (var43 != (1213232834 ^ var71)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1115928082) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                        != -74650679
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                    == (60942758 ^ var71)) {
                                                                    int var87 = 1025237961 ^ var71;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                            == 1115928082
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                            == (4437907 ^ var71)) {
                                                                        var87 = 1460010154 ^ var71;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                                == -938983365
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                                == (1721795347 ^ var71)) {
                                                                            var87 = 1775210619 ^ var71;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var71 = 2147445353 ^ var71;
                                                        return (byte)(934223018 ^ var71);
                                                    }

                                                    var71 = m2180(var71, 1229410075);
                                                    String var44 = var60;
                                                    String var58 = ufafzhegxf(m2174(), var71);
                                                    byte var45 = var44.startsWith(var58);
                                                    if (var45 != (18299353 ^ var71)) {
                                                        var71 = 718632969 ^ var71;
                                                        return (byte)(734151122 ^ var71);
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 146394824) {
                                                        break label351;
                                                    }

                                                    var71 = 237026691 ^ var71;
                                                    String var46 = var60;
                                                    String var59 = ufafzhegxf(m2173(), var71);
                                                    byte var47 = var46.startsWith(var59);
                                                    if (var47 != (255296602 ^ var71)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 2042372816) {
                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                        != -1397239520
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                    == (792946035 ^ var71)) {
                                                                    int var82 = 1571537671 ^ var71;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                            == -1814080199
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                            == (916412850 ^ var71)) {
                                                                        var82 = 1549165980 ^ var71;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                                == 2042372816
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                                == (107770730 ^ var71)) {
                                                                            var82 = 1912342588 ^ var71;
                                                                            throw new RuntimeException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        var71 = 620086666 ^ var71;
                                                        return (byte)(734151122 ^ var71);
                                                    }

                                                    var71 = m2180(var71, 1914989815);
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -392215189) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -392215189) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                            != (1137696937 ^ var71)
                                                    );

                                                    int var81 = 138185755 ^ var71;
                                                    throw new RuntimeException("double");
                                                }

                                                label279:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)) {
                                                        case 39251932:
                                                            var71 ^= 198657698;
                                                        case 1160587158:
                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var71)
                                                                    != 102590457) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var64) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var71)) {
                                                                    case -1397239520:
                                                                        var71 = 101699324 ^ var71;
                                                                        break label279;
                                                                    case -1239060357:
                                                                        var71 = 1700633303 ^ var71;
                                                                        break label279;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }
                                                        case 287491257:
                                                            break;
                                                        case 737774250:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                        != 43145769
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                                    != (1856862952 ^ var71)
                                                            );

                                                            int var80 = 1816384400 ^ var71;
                                                            throw new RuntimeException("double");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1664506176) {
                                                    break label351;
                                                }

                                                var71 = 586275122 ^ var71;
                                            }
                                        }
                                    case 2128225165:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 1026162322) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != (870232015 ^ var71));

                                        int var10000 = 852485507 ^ var71;
                                        throw new IllegalAccessException("double");
                                    case 302630094:
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 819493840) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (67640817 ^ var71)) {
                                    int var97 = 206064598 ^ var71;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1671784566
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1014334194 ^ var71)) {
                                        var97 = 599384930 ^ var71;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -762161728
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1506250834 ^ var71)) {
                                            var97 = 1567189170 ^ var71;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1116150439
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (120469074 ^ var71)) {
                                                var97 = 8129433 ^ var71;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -309288558
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1143842753 ^ var71)
                                                    )
                                                 {
                                                    var97 = 190057702 ^ var71;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -764851536
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71)
                                                            == (1588844082 ^ var71)) {
                                                        var97 = 312165911 ^ var71;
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
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1298080942) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != (1664318379 ^ var71));

                        int var94 = 1961144169 ^ var71;
                        throw new IOException("double");
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1777967989) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1021570193 ^ var71)) {
                        int var103 = 293677696 ^ var71;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -1958252719
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1106303023 ^ var71)) {
                            var103 = 728526416 ^ var71;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != 244125410) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (951757730 ^ var71)) {
                    int var95 = 1140878912 ^ var71;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == -206076535
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (443853985 ^ var71)) {
                        var95 = 1350438109 ^ var71;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) != -1664506176) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1129943015 ^ var71)) {
                int var85 = 928444688 ^ var71;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == 146394824
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var71) == (1330175852 ^ var71)) {
                    var85 = 270975738 ^ var71;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static boolean isBedwars() {
        int var5 = 1223968602 ^ 766736533 ^ 1361797788;
        var5 = 209698800 ^ var5;
        int var0 = getBedwarsStatus();
        byte var1 = (byte)(940827297 ^ var5);
        if (var0 == var1) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1063316199) {
                var5 = 767465504 ^ var5;
                byte var18 = (byte)(363690626 ^ var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1385442280) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1385442280) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1169237591 ^ var5)) {
                            int var14 = 1818466815 ^ var5;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 922943657
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (234659076 ^ var5)) {
                                var14 = 1228503002 ^ var5;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1757488792
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1193423562 ^ var5)) {
                                    var14 = 1466942547 ^ var5;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 721951930
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (461515668 ^ var5)) {
                                        var14 = 1775430868 ^ var5;
                                        throw new RuntimeException();
                                    }
                                }
                            }
                        }
                    }
                }

                var5 = 860691094 ^ var5;

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var5) != 189963464) {
                        throw null;
                    }

                    throw new IllegalAccessException();
                } catch (IllegalAccessException var6) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var5)) {
                        case 721951930:
                            var5 = 546672252 ^ var5;
                            break;
                        case 922943657:
                            var5 = 1125445118 ^ var5;
                            break;
                        default:
                            throw new RuntimeException("Error in hash");
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 799305563) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 799305563) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1668613365 ^ var5));

                        int var13 = 1891967213 ^ var5;
                        throw new IOException("double");
                    }
                }

                label101:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var5)) {
                        case 92911363:
                            var5 = 1997756102 ^ var5;
                            return (boolean)var18;
                        case 1140137194:
                        default:
                            break label101;
                        case 1450958903:
                            return (boolean)var18;
                        case 2019914315:
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1063316199) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (346074851 ^ var5));

            int var12 = 1043802037 ^ var5;
            throw new IllegalAccessException("double");
        } else {
            label110:
            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var5)) {
                    case 84621864:
                        break;
                    case 212254472:
                        var5 ^= 1084897108;
                    case 435463183:
                        byte var2 = (byte)(2025444855 ^ var5);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -976310341) {
                            var5 = 1784549082 ^ var5;
                            return (boolean)var2;
                        }
                    case 1786548589:
                    default:
                        break label110;
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -976310341) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1374369745 ^ var5));

            int var10000 = 681438920 ^ var5;
            throw new IOException("double");
        }
    }

    private static String m2157(String par0) {
        int var5 = 1169603386 ^ 1805136005 ^ 1361797788;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -131118821) {
            var5 = 971449643 ^ var5;
            String var1 = par0;
            return StringUtils.stripControlCodes(var1);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 924213314) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1778884114 ^ var5)) {
                int var10000 = 731036097 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -131118821
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (313400547 ^ var5)) {
                    var10000 = 751561089 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f2151[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2151[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f2151[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f2151[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f2151[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f2151[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f2151[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f2151[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f2151[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2151[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f2151[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f2151[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f2151[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(432094265591148108L).nextInt();
        f2148 = -1504611723 ^ var3;
    }

    public static String ufafzhegxf(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f2150;
            int var31 = var9;
            byte[] var34 = f2150;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2160() {
        return new byte[]{
            28,
            121,
            26,
            56,
            82,
            98,
            126,
            44,
            101,
            27,
            24,
            103,
            31,
            127,
            9,
            94,
            31,
            19,
            75,
            28,
            45,
            29,
            64,
            2,
            115,
            101,
            46,
            24,
            82,
            27,
            35,
            50,
            69,
            83,
            99,
            111,
            87,
            87,
            62,
            123,
            52,
            75,
            65,
            36,
            88,
            104,
            32,
            118,
            13,
            65,
            94,
            114,
            46,
            23,
            110,
            6,
            29,
            4,
            8,
            84,
            84,
            78,
            104,
            20,
            68,
            72,
            73,
            8,
            84,
            107,
            124,
            54,
            117,
            102,
            84
        };
    }

    private static byte[] m2161() {
        return new byte[0];
    }

    private static byte[] m2162() {
        return new byte[]{-41, -76, 44, 38};
    }

    private static byte[] m2163() {
        return new byte[]{
            -38,
            -77,
            35,
            -85,
            103,
            55,
            74,
            99,
            93,
            84,
            45,
            41,
            43,
            100,
            57,
            2,
            39,
            82,
            115,
            89,
            20,
            64,
            117,
            74,
            71,
            56,
            22,
            76,
            103,
            12,
            23,
            105,
            117,
            2,
            91,
            -16,
            111,
            5,
            7,
            -24,
            1,
            30,
            117,
            104
        };
    }

    private static byte[] m2164() {
        return new byte[]{-38, -65, 43, 96, 100, 47, 76, 104, 92, 74, 33, 46, 47, 44, 61, 0};
    }

    private static byte[] m2165() {
        return new byte[]{
            -45,
            -80,
            40,
            65,
            98,
            35,
            76,
            101,
            86,
            65,
            41,
            41,
            45,
            43,
            57,
            10,
            45,
            10,
            120,
            109,
            28,
            94,
            114,
            93,
            67,
            58,
            28,
            68,
            97,
            77,
            18,
            71,
            119,
            13,
            83,
            37,
            101,
            10
        };
    }

    private static byte[] m2166() {
        return new byte[]{
            -45,
            -77,
            40,
            -85,
            103,
            50,
            78,
            110,
            92,
            94,
            41,
            37,
            45,
            101,
            60,
            3,
            47,
            95,
            114,
            94,
            28,
            65,
            114,
            78,
            70,
            53,
            30,
            65,
            107,
            7,
            18,
            105,
            119,
            2,
            -114,
            102,
            -72,
            -32,
            7,
            -18,
            5,
            27,
            115,
            100
        };
    }

    private static byte[] m2167() {
        return new byte[]{
            -45,
            -79,
            45,
            38,
            100,
            121,
            77,
            78,
            81,
            70,
            47,
            49,
            47,
            48,
            56,
            8,
            45,
            85,
            122,
            88,
            26,
            23,
            118,
            19,
            64,
            -16,
            26,
            72,
            101,
            112,
            19,
            96,
            116,
            75,
            81,
            116,
            102,
            60,
            9,
            47,
            2,
            81,
            114,
            56,
            108,
            115
        };
    }

    private static byte[] m2168() {
        return new byte[]{
            -45,
            -76,
            47,
            -83,
            99,
            50,
            73,
            -68,
            80,
            67,
            41,
            22,
            42,
            1,
            56,
            34,
            40,
            103,
            126,
            99,
            28,
            15,
            117,
            100,
            66,
            31,
            25,
            15,
            103,
            127,
            18,
            76,
            112,
            32,
            82,
            3
        };
    }

    private static byte[] m2169() {
        return new byte[]{-45, -75, 46, 97, 99, 62, 73, 126, 82, 75, 41, 45};
    }

    private static byte[] m2170() {
        return new byte[]{
            -48, -74, 46, 83, 101, 41, 77, 106, 86, 89, 42, 50, 43, 42, 62, 40, 44, 84, 120, 67, 31, 91, 116, 95
        };
    }

    private static byte[] m2171() {
        return new byte[]{
            -48,
            -74,
            46,
            92,
            101,
            7,
            77,
            112,
            86,
            67,
            42,
            51,
            43,
            40,
            62,
            27,
            44,
            85,
            120,
            118,
            31,
            126,
            116,
            67,
            68,
            36,
            29,
            89,
            97,
            72,
            17,
            111,
            113,
            88,
            84,
            111,
            100,
            62,
            13,
            41,
            6,
            9,
            117,
            117,
            111,
            44,
            19,
            38,
            62,
            5,
            108,
            49,
            26,
            115,
            89,
            81,
            46,
            69,
            59,
            1,
            102,
            34,
            92,
            68,
            115,
            21,
            122,
            78,
            103,
            41,
            78,
            117
        };
    }

    private static byte[] m2172() {
        return new byte[]{-45, -77, 45, 94, 107, 54, 79, 115, 83, 89, 41, 59, 40, 32, 48, 12, 46, 11, 125, 4, 28, 6};
    }

    private static byte[] m2173() {
        return new byte[]{-48, -77, 47, 72, 107, 116, 72, 94, 87, 69, 45, 39, 45, 35, 63, 82};
    }

    private static byte[] m2174() {
        return new byte[]{-45, -66, 40, 83, 107, 113, 75, 77, 84, 70, 42, 58, 38, 118};
    }

    private static byte[] m2175() {
        return new byte[]{-45, -78, 42, 69};
    }

    private static byte[] m2176() {
        return new byte[]{-45, -66, 47, 45, 99, 116};
    }

    private static byte[] m2177() {
        return new byte[]{-48, -74, 40, 66, 101, 22, 75, 95, 92, 9, 40, 2, 39, 9, 56, 57, 40, 121};
    }

    private static byte[] m2178() {
        return new byte[]{
            -45, -76, 43, 88, 96, 37, 76, 117, 86, 93, 41, 33, 46, 37, 59, 3, 45, 76, 120, 8, 28, 70, 113, 95
        };
    }

    private static byte[] m2179() {
        return new byte[]{-38, -66, 35, 98, 98, 35, 70, 107, 93, 74, 32, 38, 45, 42, 49, 10};
    }

    private static int m2180(int par0, int par1) {
        return par1 ^ par0;
    }
}
