package dev.tenacity.utils.player;

import de.florianmichael.viamcp.protocolinfo.ProtocolVersionRegistry;
import dev.tenacity.utils.client.TenacityViaManager;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class SwingUtils {
    private static final Minecraft f920;
    private static final int f921 = 47;
    private static int f922;
    private transient int f923;
    private static byte[] f924 = m758();
    private static String[] f925 = new String[15];

    public SwingUtils() {
        super();
        int var4 = 284504594 ^ 739607263;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 99838573:
                    var4 = 1420468163 ^ var4;
                case 1498852116:
                    var4 = 283353650 ^ 209262183 ^ Integer.parseInt("1959828315");
                    this.f923 = 1819008234 ^ f922;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                            case 168809313:
                                var4 = 1863854053 ^ var4;
                                return;
                            case 1430107333:
                                return;
                            case 1479505165:
                            default:
                                throw new IllegalAccessException();
                            case 1906820701:
                        }
                    }
                case 1557577365:
                    break;
                case 1992462941:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public static void sendConditionalSwing(MovingObjectPosition par0) {
        int var9 = 1632696517 ^ 1274641794 ^ 1191986048;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1831745083) {
            var9 ^= 171365780;
            MovingObjectPosition var1 = par0;
            if (var1 == null) {
                var9 = m759(var9, 1263112840);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1016634011) {
                var9 ^= 1238802395;
                MovingObjectPosition var3 = par0;
                MovingObjectPosition.MovingObjectType var4 = var3.typeOfHit;
                MovingObjectPosition.MovingObjectType var2 = MovingObjectPosition.MovingObjectType.ENTITY;
                if (var4 == var2) {
                    var9 = 43978067 ^ var9;
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1915511873) {
                    var9 ^= 1619968388;
                    Minecraft var5 = f920;
                    EntityPlayerSP var6 = var5.thePlayer;
                    var6.swingItem();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1985636450) {
                        var9 = 1645333719 ^ var9;
                        return;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1985636450) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (427952949 ^ var9)) {
                int var10000 = 484173981 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1915511873
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1258269740 ^ var9)) {
                    var10000 = 2134861015 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1016634011
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (845407583 ^ var9)) {
                        var10000 = 1203953017 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1831745083
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2043578401 ^ var9)) {
                            var10000 = 1737410036 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public static void sendFixedAttack(EntityPlayer par0, Entity par1) {
        int var13 = 476514656 ^ 1950488223 ^ 1191986048;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 2034951161) {
            var13 = 1307527338 ^ var13;
            TenacityViaManager var2 = TenacityViaManager.getInstance();
            int var4 = var2.getVersion();
            byte var3 = (byte)(1657148666 ^ var13);
            ProtocolVersion var7 = ProtocolVersionRegistry.getProtocolById(var3);
            int var8 = var7.getVersion();
            if (var4 > var8) {
                var13 = 130035242 ^ var13;
                EntityPlayer var5 = par0;
                Entity var9 = par1;
                m757(var5, var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 674355195) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 674355195) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1937842794 ^ var13));

                    int var26 = 135976767 ^ var13;
                    throw new IllegalAccessException("double");
                } else {
                    var13 = 1701447002 ^ var13;
                }
            } else {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 372287147) {
                    var13 ^= 1076816636;
                    EntityPlayer var6 = par0;
                    Entity var10 = par1;
                    m756(var6, var10);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 390590793) {
                        var13 = m759(var13, 470597338);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 165282610) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var14) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                case -637722535:
                                    var13 = 1099193405 ^ var13;
                                    break;
                                case -148764775:
                                    var13 = 1147123909 ^ var13;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -706756173) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -706756173) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (2072449523 ^ var13));

                                int var25 = 1263502270 ^ var13;
                                throw new IOException("double");
                            }

                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                                    case 231492179:
                                        var13 = 2060961683 ^ var13;
                                        return;
                                    case 357638091:
                                        break;
                                    case 433412730:
                                        return;
                                    case 997061735:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -637722535) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1708232598 ^ var13));

                                        int var24 = 1977812609 ^ var13;
                                        throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 372287147) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1104754646 ^ var13)) {
                        int var21 = 523564747 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -148764775
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1264301138 ^ var13)) {
                            var21 = 633030050 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 390590793
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (765397484 ^ var13)) {
                                var21 = 935273003 ^ var13;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 2034951161) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1181056224 ^ var13));

            int var10000 = 93440241 ^ var13;
            throw new RuntimeException("double");
        }
    }

    private static void m756(EntityPlayer par0, Entity par1) {
        int var10 = 871420173 ^ 2096928765 ^ 1191986048;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1073752960) {
            var10 ^= 508578686;
            Minecraft var2 = f920;
            EntityPlayerSP var5 = var2.thePlayer;
            var5.swingItem();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1300074384) {
                var10 ^= 1318759872;
                Minecraft var6 = f920;
                PlayerControllerMP var7 = var6.playerController;
                EntityPlayer var3 = par0;
                Entity var4 = par1;
                var7.attackEntity(var3, var4);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -967369102) {
                    var10 = 7837256 ^ var10;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -967369102) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1528750051 ^ var10)) {
                int var10000 = 408780847 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1073752960
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1517777233 ^ var10)) {
                    var10000 = 1737134464 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1300074384
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1087885547 ^ var10)) {
                        var10000 = 1218325330 ^ var10;
                        throw new IOException();
                    }
                }
            }
        }
    }

    private static void m757(EntityPlayer par0, Entity par1) {
        int var10 = 1928147503 ^ 1013577918 ^ 1191986048;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1279543432) {
            var10 = 546378538 ^ var10;
            Minecraft var2 = f920;
            PlayerControllerMP var5 = var2.playerController;
            EntityPlayer var3 = par0;
            Entity var4 = par1;
            var5.attackEntity(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1221382617) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1221382617) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1880514135 ^ var10));

                int var15 = 2086950385 ^ var10;
                throw new IOException("double");
            }

            var10 = 1466623470 ^ var10;
            Minecraft var6 = f920;
            EntityPlayerSP var7 = var6.thePlayer;
            var7.swingItem();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -207880533) {
                var10 = 920470038 ^ var10;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1165094426) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1918463409 ^ var10)) {
                int var10000 = 1217956762 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -207880533
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (649323926 ^ var10)) {
                    var10000 = 16027015 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1279543432
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1318690648 ^ var10)) {
                        var10000 = 859904448 ^ var10;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        f925[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f925[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f925[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f925[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f925[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f925[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f925[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f925[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f925[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f925[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f925[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f925[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f925[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f925[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f925[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var6 = 1160165734 ^ 206753268 ^ Integer.parseInt("1959828315");
        int var3 = new Random(-1370012923514709616L).nextInt();
        f922 = 1550280696 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -316178871) {
            var6 = 220616364 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f920 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -2078946519) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1429494139 ^ var6)) {
                    int var10000 = 939219885 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -316178871
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (659802959 ^ var6)) {
                        var10000 = 662598873 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String wlwkidvube(byte[] par0, int par1) {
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
            byte[] var28 = f924;
            int var31 = var9;
            byte[] var34 = f924;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m758() {
        return new byte[]{
            96,
            114,
            47,
            127,
            42,
            114,
            21,
            98,
            64,
            87,
            58,
            27,
            67,
            91,
            21,
            14,
            76,
            108,
            90,
            101,
            91,
            104,
            76,
            77,
            89,
            88,
            26,
            82,
            12,
            19,
            67,
            116,
            101,
            96,
            31,
            120,
            94,
            99,
            90,
            59,
            32,
            42,
            16,
            67,
            55,
            16,
            107,
            23,
            13,
            90,
            27,
            125,
            82,
            4,
            20,
            53,
            38,
            48,
            76,
            121,
            81,
            86,
            10,
            26,
            18,
            44,
            116,
            71,
            74,
            34,
            96,
            32,
            88,
            41,
            80,
            76,
            118,
            17,
            57,
            19,
            100,
            49,
            33,
            80,
            87,
            83,
            90,
            14,
            87,
            117,
            105
        };
    }

    private static int m759(int par0, int par1) {
        return par0 ^ par1;
    }
}
