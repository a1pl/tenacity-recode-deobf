package dev.tenacity.module.impl.combat;


import dev.tenacity.utils.player.TeamUtils;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Teams extends Module {
    private static final Minecraft f1478;
    private static int f1479;
    private transient int f1480;
    private static String[] f1481 = new String[19];

    public Teams() {
        super("Teams", Category.COMBAT, "Filters teammates from combat targets");
        int var7 = 1114051672 ^ 753146464;
        
        String var2 = "Teams";
        Category var3 = Category.COMBAT;
        String var4 = "Filters teammates from combat targets";
        
        var7 = 1914553559 ^ var7;
        var7 = 1681344467 ^ 1430473775 ^ Integer.parseInt("770359571");
        this.f1480 = 1747534769 ^ f1479;
        var7 = m1254(var7, 818218456);
        var7 = 477739248 ^ var7;
    }

    public static boolean isSameTeam(EntityPlayer par0) {
        label143: {
            int var17;
            label160: {
                label152: {
                    var17 = 1150937466 ^ 25032409 ^ 1367552920;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1556520488) {
                        var17 ^= 986660188;
                        EntityPlayer var1 = par0;
                        if (var1 == null) {
                            var17 ^= 1852616647;
                            return (((byte)(1086635680 ^ var17)) != 0);
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1967164217) {
                            var17 ^= 1846418314;
                            Minecraft var3 = f1478;
                            EntityPlayerSP var4 = var3.thePlayer;
                            if (var4 != null) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 87054186) {
                                    break label152;
                                }

                                var17 ^= 2045816165;
                                Minecraft var5 = f1478;
                                WorldClient var6 = var5.theWorld;
                                if (var6 != null) {
                                    label119:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                            case 253222337:
                                                var17 ^= 860093065;
                                            case 603966327:
                                                break label119;
                                            case 1651132238:
                                            default:
                                                break label160;
                                            case 1687058203:
                                        }
                                    }

                                    Teams var7 = m1252();
                                    Teams var2 = var7;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1353377800) {
                                        break label160;
                                    }

                                    var17 = 1358971442 ^ var17;
                                    Teams var8 = var2;
                                    if (var8 == null) {
                                        var17 = m1254(var17, 1909103067);
                                        return (((byte)(719292136 ^ var17)) != 0);
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -660014694) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1459369793) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (547107857 ^ var17)) {
                                                int var24 = 1774029066 ^ var17;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -660014694
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (562914154 ^ var17)) {
                                                    var24 = 1595341177 ^ var17;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var17 = 1622693380 ^ var17;
                                    Teams var9 = var2;
                                    byte var10 = (byte)((var9.isEnabled()) ? 1 : 0);
                                    if (var10 == (1001212215 ^ var17)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -580236871) {
                                            var17 = 292736991 ^ var17;
                                            return (((byte)(719292136 ^ var17)) != 0);
                                        }
                                        break label160;
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                            case 60786295:
                                                var17 = 1704209500 ^ var17;
                                                break label143;
                                            case 339064004:
                                            default:
                                                break label152;
                                            case 570136155:
                                                break label143;
                                            case 1054647514:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -894092223) {
                                    var17 ^= 2039617832;
                                    return (((byte)(1086635680 ^ var17)) != 0);
                                }
                            } else {
                                label138:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                        case 130764092:
                                            break;
                                        case 222426509:
                                            var17 ^= 6468685;
                                            return (((byte)(1086635680 ^ var17)) != 0);
                                        case 1615141080:
                                        default:
                                            break label138;
                                        case 1854813079:
                                            return (((byte)(1086635680 ^ var17)) != 0);
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1556520488) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (512105386 ^ var17)) {
                            int var10000 = 390861634 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -238343334
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1255942994 ^ var17)) {
                                var10000 = 1577251250 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -894092223
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1160535 ^ var17)) {
                                    var10000 = 387235591 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1967164217
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1853639635 ^ var17)) {
                                        var10000 = 593927523 ^ var17;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 87054186) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1513897714 ^ var17));

                int var28 = 618451774 ^ var17;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -580236871) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2093188729 ^ var17)) {
                    int var26 = 32992022 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1353377800
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1237679117 ^ var17)) {
                        var26 = 1431585673 ^ var17;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        EntityPlayer var11 = par0;
        return TeamUtils.isSameTeam(var11);
    }

    public static boolean hasTeamColor(EntityLivingBase par0) {
        int var17 = 658108159 ^ 1319506377 ^ 1367552920;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1058642575) {
            var17 = 45823164 ^ var17;
            EntityLivingBase var1 = par0;
            if (var1 == null) {
                var17 = 1268230986 ^ var17;
                return (((byte)(1898992472 ^ var17)) != 0);
            }

            label121: {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -717242223) {
                    var17 = 978493009 ^ var17;
                    Minecraft var3 = f1478;
                    EntityPlayerSP var4 = var3.thePlayer;
                    if (var4 == null) {
                        var17 = m1254(var17, 1908749595);
                        return (((byte)(1898992472 ^ var17)) != 0);
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 128659992) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 128659992) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1387720491 ^ var17));

                        int var32 = 1488863117 ^ var17;
                        throw new IOException("double");
                    }

                    var17 = 221429630 ^ var17;
                    Minecraft var5 = f1478;
                    WorldClient var6 = var5.theWorld;
                    if (var6 == null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1849608680) {
                            var17 = 2096597605 ^ var17;
                            return (((byte)(1898992472 ^ var17)) != 0);
                        }
                        break label121;
                    }

                    label117:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 179517729:
                                var17 ^= 1211593343;
                                break label117;
                            case 294474724:
                            default:
                                break label121;
                            case 1326434261:
                                break label117;
                            case 2093341630:
                        }
                    }

                    Teams var7 = m1252();
                    Teams var2 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 797268498) {
                        var17 = 378539685 ^ var17;
                        Teams var8 = var2;
                        if (var8 != null) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1694159046) {
                                var17 ^= 198521329;
                                Teams var9 = var2;
                                byte var10 = (byte)((var9.isEnabled()) ? 1 : 0);
                                if (var10 != (1488294934 ^ var17)) {
                                    var17 = m1254(var17, 1047846547);
                                    EntityLivingBase var12 = par0;
                                    return TeamUtils.hasTeamColor(var12);
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -978542414) {
                                    var17 = 921445091 ^ var17;
                                    return (((byte)(1851373301 ^ var17)) != 0);
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -978542414) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (580559550 ^ var17)) {
                                    int var28 = 252538848 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1694159046
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1805161516 ^ var17)) {
                                        var28 = 543875709 ^ var17;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        } else {
                            var17 = m1254(var17, 1027150610);
                            return (((byte)(1851373301 ^ var17)) != 0);
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 906646571) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1680497753 ^ var17)) {
                        int var24 = 311712905 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 797268498
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (142169858 ^ var17)) {
                            var24 = 433672334 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1926084523
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (154203575 ^ var17)) {
                                var24 = 1490083806 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -717242223
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (903067929 ^ var17)) {
                                    var24 = 1978471344 ^ var17;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1987929405) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2103900373 ^ var17)) {
                    int var30 = 262538039 ^ var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1849608680
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1306232033 ^ var17)) {
                        var30 = 1428311843 ^ var17;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1058642575) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1098481018 ^ var17));

            int var10000 = 1521353520 ^ var17;
            throw new IllegalAccessException("double");
        }
    }

    private static Teams m1252() {
        int var12 = 740655672 ^ 16490183 ^ 1367552920;
        var12 = 729974663 ^ var12;
        Client var0 = Client.INSTANCE;
        if (var0 == null) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1224915198) {
                var12 = 647329234 ^ var12;
                return null;
            }
        } else {
            var12 = 1744224271 ^ var12;
            Client var3 = Client.INSTANCE;
            ModuleManager var4 = var3.getModuleCollection();
            ModuleManager var2 = var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1991555207) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1991555207) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (982422717 ^ var12)) {
                        int var27 = 1298878403 ^ var12;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1007771465
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1210684747 ^ var12)) {
                            var27 = 1716066744 ^ var12;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            var12 = 441157993 ^ var12;
            ModuleManager var5 = var2;
            if (var5 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1528237105) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1528237105) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (2114948696 ^ var12)) {
                            int var22 = 711919886 ^ var12;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1890063136
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (813243062 ^ var12)) {
                                var22 = 27718629 ^ var12;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                var12 = 114776384 ^ var12;
                Object var6 = null;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1840105009) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1840105009) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (261812636 ^ var12));

                    int var10000 = 1985391850 ^ var12;
                    throw new RuntimeException("double");
                }

                var12 = m1254(var12, 597736098);

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var12) != 189315764) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var13) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var12)) {
                        case 1007771465:
                            var12 = m1254(var12, 621709495);
                            break;
                        case 1890063136:
                            var12 = 211394874 ^ var12;
                            break;
                        default:
                            throw new IllegalAccessException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 342170352) {
                    var12 = 153275691 ^ var12;
                    return (Teams)var6;
                }
            } else {
                var12 = m1254(var12, 1122985643);
                ModuleManager var7 = var2;
                Class<Teams> var1 = Teams.class;
                Module var8 = var7.getModule(var1);
                Teams var29 = (Teams)var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 1282161003) {
                    var12 = 1646520664 ^ var12;
                    return var29;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1282161003) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1480603647 ^ var12)) {
                int var24 = 251568624 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 342170352
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1465623777 ^ var12)) {
                    var24 = 1042866242 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1224915198
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (78887434 ^ var12)) {
                        var24 = 327460891 ^ var12;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        f1481[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1481[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1481[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1481[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1481[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1481[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1481[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1481[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1481[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1481[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1481[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1481[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1481[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1481[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1481[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1481[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1481[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1481[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1481[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 1216895277 ^ 1058195690 ^ Integer.parseInt("770359571");
        int var3 = new Random(-1813766472137859291L).nextInt();
        f1479 = 1553484023 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -746420574) {
            var6 = 1666191335 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f1478 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -922551911) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (748031404 ^ var6)) {
                    int var10000 = 1733311338 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -746420574
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1176221045 ^ var6)) {
                        var10000 = 888329690 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String jgvdbvxowy(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1253() {
        return new byte[]{
            65,
            10,
            3,
            80,
            9,
            25,
            44,
            61,
            72,
            76,
            40,
            113,
            98,
            17,
            70,
            55,
            26,
            15,
            107,
            120,
            65,
            34,
            90,
            32,
            43,
            70,
            106,
            20,
            90,
            68,
            65,
            126,
            42,
            91,
            102,
            43,
            6,
            115,
            109,
            3,
            116,
            124,
            68,
            65,
            16,
            91,
            40,
            66,
            126,
            125,
            99,
            33,
            64,
            38,
            75,
            17,
            49,
            47,
            32,
            112,
            114,
            111,
            77,
            72,
            88,
            22,
            37,
            33,
            100,
            46,
            61,
            84,
            107,
            23,
            6,
            90,
            48,
            49,
            83,
            77,
            44,
            1
        };
    }

    private static int m1254(int par0, int par1) {
        return par1 ^ par0;
    }
}
