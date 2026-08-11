package dev.tenacity;


import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import java.awt.Color;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C68 {
    private static int f383;
    private transient int f384;
    private static byte[] f385 = m268();
    private static String[] f386 = new String[13];

    public C68() {
        int var4 = 1271611774 ^ 423997920;
        C68 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();
        var4 = 293581240 ^ var4;
        var4 = 995675162 ^ 791224164 ^ Integer.parseInt("1468043864");
        this.f384 = 1996750211 ^ f383;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 61025736:
                    var4 = 1821924880 ^ var4;
                case 177634861:
                    return;
                case 1124106972:
                default:
                    throw new RuntimeException();
                case 1504388251:
            }
        }
    }

    public String getClientVersion() {
        int var5 = 1043178567 ^ 494832279 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -981806079) {
            var5 = 1333776565 ^ var5;
            C361 var1 = C361.INSTANCE;
            return var1.getVersion();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -981806079) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1273980526 ^ var5)) {
                int var10000 = 403870748 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1098624597
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (544404694 ^ var5)) {
                    var10000 = 1056124770 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C313 createTimer() {
        int var4 = 741202603 ^ 500373076 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1343604089) {
            var4 = 503236065 ^ var4;
            return new C313();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1075582351) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1680271638 ^ var4)) {
                int var10000 = 688062707 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1343604089
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (15055259 ^ var4)) {
                    var10000 = 1418658837 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void printClientMsg(String par0) {
        int var5 = 1681622084 ^ 989067160 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 698367074) {
            var5 ^= 630903784;
            String var2 = par0;
            C129.print(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 91661091) {
                var5 = 1870324038 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 91661091) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1042850774 ^ var5)) {
                int var10000 = 119756732 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 698367074
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1621658664 ^ var5)) {
                    var10000 = 1000182939 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public float fps() {
        int var5 = 1443752961 ^ 1923979049 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -85951551) {
            var5 = 6742088 ^ var5;
            int var1 = Minecraft.getDebugFPS();
            return var1;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -103319167) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (453136445 ^ var5)) {
                int var10000 = 954910615 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -85951551
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1157833299 ^ var5)) {
                    var10000 = 1029467614 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public EntityLivingBase getAuraTarget() {
        int var10 = 1941601727 ^ 1263979636 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 411446489) {
            var10 ^= 1398312869;
            C361 var1 = C361.INSTANCE;
            C344 var4 = var1.getModuleCollection();
            Class<KillAura> var2 = KillAura.class;
            Module var5 = var4.getModule(var2);
            KillAura var6 = (KillAura)var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2109582861) {
                var10 = 859517948 ^ var10;
                return KillAura.target;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 463195666) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1344783662 ^ var10)) {
                int var10000 = 1254980779 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2109582861
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2061912457 ^ var10)) {
                    var10000 = 1129561406 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 411446489
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (232180417 ^ var10)) {
                        var10000 = 345822156 ^ var10;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public C179<Color, Color> getClientColors() {
        int var4 = 1628135544 ^ 1080736807 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -722648967) {
            var4 = 1723293922 ^ var4;
            return HUDMod.getClientColors();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -514439318) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1394246782 ^ var4)) {
                int var10000 = 367469580 ^ var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -722648967
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1023544672 ^ var4)) {
                    var10000 = 1533130682 ^ var4;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean leftMouseButtonDown() {
        int var5 = 1430964642 ^ 829792667 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -31923381) {
            var5 = 641731925 ^ var5;
            byte var1 = (byte)(1501761852 ^ var5);
            return Mouse.isButtonDown(var1);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -870807070) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1725063206 ^ var5)) {
                int var10000 = 2119921425 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -31923381
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (680346778 ^ var5)) {
                    var10000 = 762787793 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public boolean rightMouseButtonDown() {
        int var5 = 364098193 ^ 1407198106 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -310433062) {
            var5 = 557676021 ^ var5;
            byte var1 = (byte)(2089980079 ^ var5);
            return Mouse.isButtonDown(var1);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -310433062) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1277039144 ^ var5)) {
                int var10000 = 708483765 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -460028557
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1849681875 ^ var5)) {
                    var10000 = 1538163707 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean isKeyDown(int par0) {
        int var8 = 1427538971 ^ 610776911 ^ 469529680;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1416247331) {
            var8 = 146842324 ^ var8;
            byte var2 = Keyboard.isCreated();
            if (var2 != (1649272272 ^ var8)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 309276291) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 309276291) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (552479488 ^ var8));

                    int var22 = 2052579676 ^ var8;
                    throw new RuntimeException("double");
                }

                var8 = 647354132 ^ var8;
                int var3 = par0;
                byte var4 = Keyboard.isKeyDown(var3);
                if (var4 != (1155019460 ^ var8)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 650221090) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 650221090) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1120031929 ^ var8));

                        int var21 = 993384584 ^ var8;
                        throw new IllegalAccessException("double");
                    }

                    var8 = 1671961248 ^ var8;
                    byte var5 = (byte)(661661797 ^ var8);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 998327073) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 998327073) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1008978257 ^ var8));

                        int var20 = 447786132 ^ var8;
                        throw new IOException("double");
                    }

                    var8 = m271(var8, 1250189618);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var8) != 84485090) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var9) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var8)) {
                            case 1765230859:
                                var8 = m271(var8, 12393502);
                                break;
                            case 1872906931:
                                var8 = 7322729 ^ var8;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1826597371) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1826597371) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (676797042 ^ var8));

                            int var19 = 980707776 ^ var8;
                            throw new RuntimeException("double");
                        }

                        var8 = 1570153994 ^ var8;
                        return (boolean)var5;
                    }
                }

                var8 = m271(var8, 667304962);
            } else {
                var8 = 22254358 ^ var8;
            }

            byte var24 = (byte)(1662940870 ^ var8);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 418625075) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 418625075) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (357820524 ^ var8));

                int var23 = 1186829224 ^ var8;
                throw new IOException("double");
            } else {
                var8 = 1393763827 ^ var8;
                return (boolean)var24;
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1416247331) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (828531968 ^ var8)) {
                    int var10000 = 1150787362 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1872906931
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1024086742 ^ var8)) {
                        var10000 = 1015904890 ^ var8;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public Module getModule(String par0) {
        int var20;
        label59: {
            var20 = 1007651134 ^ 422625766 ^ 469529680;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -166075327) {
                var20 ^= 1726016254;
                C361 var2 = C361.INSTANCE;
                C344 var6 = var2.getModuleCollection();
                String var3 = par0;
                Module var7 = var6.getModuleByName(var3);
                Module var5 = var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1054952526) {
                    var20 ^= 1046383257;
                    Module var8 = var5;
                    if (var8 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 871032699) {
                            var20 = 603663587 ^ var20;
                            return var5;
                        }
                    } else {
                        label52:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                                case 102022415:
                                    break;
                                case 110264946:
                                    var20 ^= 2124019173;
                                case 495488324:
                                    break label59;
                                case 1379389526:
                                default:
                                    break label52;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -166075327) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (476558607 ^ var20)) {
                    int var10000 = 1945195182 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 741572706
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1096086397 ^ var20)) {
                        var10000 = 193295938 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -953857968
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1261966682 ^ var20)) {
                            var10000 = 481617320 ^ var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 871032699
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (461700121 ^ var20)) {
                                var10000 = 1916676375 ^ var20;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1054952526
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (1209393321 ^ var20)) {
                                    var10000 = 222414677 ^ var20;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        StringBuilder var4 = new StringBuilder();
        String var15 = kmvtjmfhsj(m269(), var20);
        StringBuilder var11 = var4.append(var15);
        String var16 = par0;
        StringBuilder var12 = var11.append(var16);
        String var17 = kmvtjmfhsj(m270(), var20);
        StringBuilder var13 = var12.append(var17);
        String var14 = var13.toString();
        NullPointerException var9 = new NullPointerException(var14);
        throw var9;
    }

    static {
        f386[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f386[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f386[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f386[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f386[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f386[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f386[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f386[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f386[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f386[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f386[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f386[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f386[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-2414846389572879763L).nextInt();
        f383 = -1893970731 ^ var3;
    }

    public static String kmvtjmfhsj(byte[] par0, int par1) {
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
            byte[] var27 = f385;
            int var31 = var7;
            byte[] var34 = f385;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m268() {
        return new byte[]{96, 125, 5, 109, 73, 82, 112, 112, 79, 116, 62, 120, 109, 27};
    }

    private static byte[] m269() {
        return new byte[]{-86, -77, 50, 22, 122, 5, 70, 34, 121, 53, 15, 35, 91, 77, 88, 107};
    }

    private static byte[] m270() {
        return new byte[]{
            -86,
            -77,
            50,
            123,
            122,
            14,
            70,
            41,
            121,
            37,
            15,
            60,
            91,
            8,
            88,
            37,
            51,
            52,
            125,
            23,
            71,
            102,
            124,
            41,
            8,
            54,
            91,
            70,
            81,
            57,
            51,
            42,
            113,
            74
        };
    }

    private static int m271(int par0, int par1) {
        return par1 ^ par0;
    }
}
