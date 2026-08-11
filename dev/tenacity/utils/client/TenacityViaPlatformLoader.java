package dev.tenacity.utils.client;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.ViaManager;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.ViaPlatformLoader;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.bungee.providers.BungeeMovementTransmitter;
import com.viaversion.viaversion.protocols.base.BaseVersionProvider;
import com.viaversion.viaversion.protocols.protocol1_9to1_8.providers.MovementTransmitterProvider;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityViaPlatformLoader implements ViaPlatformLoader {
    private static int f1890;
    private transient int f1891;
    private static String[] f1892 = new String[15];

    public TenacityViaPlatformLoader() {
        super();
        int var4 = 530361728 ^ 1156155630;
        
        
        var4 = m1791(var4, 1127999401);
        var4 = 1625772027 ^ 957635030 ^ Integer.parseInt("1102959850");
        this.f1891 = 1236783285 ^ f1890;
        var4 = m1791(var4, 905917047);
    }

    public void load() {
        int var12 = 1681485139 ^ 1117529184 ^ 978621790;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -410066072) {
            var12 = 362373916 ^ var12;
            ViaManager var1 = Videv.tenacity.getManager();
            ViaProviders var5 = var1.getProviders();
            Class<MovementTransmitterProvider> var2 = MovementTransmitterProvider.class;
            BungeeMovementTransmitter var3 = new BungeeMovementTransmitter();
            var5.use(var2, var3);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1262877576) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1262877576) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != (804629278 ^ var12));

                int var17 = 629003178 ^ var12;
                throw new IOException("double");
            }

            var12 = 1474145592 ^ var12;
            ViaManager var6 = Videv.tenacity.getManager();
            ViaProviders var7 = var6.getProviders();
            Class<VersionProvider> var8 = VersionProvider.class;
            TenacityViaPlatformLoader var4 = this;
            BaseVersionProvider var9 = new BaseVersionProvider(var4) {
                private static int f43;
                private transient int f44;
                private static String f45 = ByteBuffer.wrap(m17()).asCharBuffer().toString();
                private static String[] f46 = new String[15];

                {
                    int var7x = 124178569 ^ 1774056020;
                    var var2x = this;
                    TenacityViaPlatformLoader var3x = par0;
                    var2x.this$0 = var3x;
                    var var4x = this;
                    var7x = m18(var7x, 1210021028);
                    var7x = 1280551112 ^ 1745518122 ^ Integer.parseInt("43876507");
                    this.f44 = 782747446 ^ f43;
                    var7x = m18(var7x, 1998648386);
                }

                public int getClosestServerProtocol(UserConnection par0) throws Exception {
                    label51: {
                        int var11 = 1041742003 ^ 1578606108 ^ 1430182984;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1443375303) {
                            var11 ^= 967855721;
                            UserConnection var2x = par0;
                            byte var4x = var2x.isClientSide();
                            if (var4x != (210678926 ^ var11)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1685431408) {
                                    var11 = 797228240 ^ var11;
                                    ViaManager var5x = ViaManager.getInstance();
                                    return var5x.getVersion();
                                }
                            } else {
                                label45:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                        case 139751773:
                                            var11 = 162385442 ^ var11;
                                            break label51;
                                        case 225514138:
                                        default:
                                            break label45;
                                        case 537444727:
                                            break label51;
                                        case 1039111279:
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 689689952) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1804388070 ^ var11)) {
                                int var10000 = 1364803580 ^ var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 407913201
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1305976073 ^ var11)) {
                                    var10000 = 245473408 ^ var11;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1685431408
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1448551037 ^ var11)) {
                                        var10000 = 95708893 ^ var11;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1443375303
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1001264307 ^ var11)) {
                                            var10000 = 1292657075 ^ var11;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    var var7x = this;
                    UserConnection var3x = par0;
                    return var7x.getClosestServerProtocol(var3x);
                }

                static {
                    f46[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                    f46[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                    f46[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
                    f46[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
                    f46[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
                    f46[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
                    f46[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
                    f46[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
                    f46[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
                    f46[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
                    f46[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
                    f46[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
                    f46[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
                    f46[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                    f46[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
                    int var3x = new Random(-6215901826434954557L).nextInt();
                    f43 = 1944651164 ^ var3x;
                }

                public static String ltzwiacjcm(byte[] par0, int par1) {
                    int var2x = par1;
                    String var13 = Integer.toString(var2x);
                    byte[] var14 = var13.getBytes();
                    byte[] var8x = var14;
                    byte[] var15 = par0;
                    byte var3x = 0;
                    byte var16 = var15[var3x];
                    short var36 = 255;
                    int var17 = var16 & var36;
                    byte var37 = 24;
                    int var18 = var17 << var37;
                    byte[] var38 = par0;
                    byte var4x = 1;
                    byte var39 = var38[var4x];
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
                    int var9x = var21;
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
                    String var29 = f45;
                    int var63 = var10;
                    int var83 = var10;
                    int var5x = var9x;
                    int var84 = var83 + var5x;
                    String var30 = var29.substring(var63, var84);
                    Charset var64 = StandardCharsets.UTF_16BE;
                    byte[] var31 = var30.getBytes(var64);
                    byte[] var11 = var31;
                    byte var32 = 0;
                    int var12x = var32;

                    while (true) {
                        int var33 = var12x;
                        byte[] var65 = var11;
                        int var66 = var65.length;
                        if (var33 >= var66) {
                            byte[] var88 = var11;
                            Charset var91 = StandardCharsets.UTF_16BE;
                            return new String(var88, var91);
                        }

                        byte[] var34 = var11;
                        int var67 = var12x;
                        byte var85 = var34[var67];
                        byte[] var89 = var8x;
                        int var6x = var12x;
                        byte[] var7x = var8x;
                        int var93 = var7x.length;
                        int var92 = var6x % var93;
                        byte var90 = var89[var92];
                        int var86 = var85 ^ var90;
                        byte var87 = (byte)var86;
                        var34[var67] = var87;
                        var12x++;
                    }
                }

                private static byte[] m17() {
                    return new byte[0];
                }

                private static int m18(int par0, int par1) {
                    return par1 ^ par0;
                }
            };
            var7.use(var8, var9);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -173501878) {
                var12 = 917665238 ^ var12;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != 1077624059) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (865311480 ^ var12)) {
                int var10000 = 1416396935 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -173501878
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1356945190 ^ var12)) {
                    var10000 = 606315477 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -410066072
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1169437694 ^ var12)) {
                        var10000 = 2013235789 ^ var12;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void unload() {
        int var3 = 10593294 ^ 292728002 ^ 978621790;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 1547496593) {
            var3 = 1378562871 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != -848988885) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (514635372 ^ var3)) {
                    int var10000 = 1867602746 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == 1547496593
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1964540211 ^ var3)) {
                        var10000 = 1070499918 ^ var3;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f1892[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1892[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1892[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f1892[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f1892[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f1892[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f1892[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f1892[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1892[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1892[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f1892[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f1892[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f1892[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f1892[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1892[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(5132893712392389134L).nextInt();
        f1890 = -26921395 ^ var3;
    }

    public static String deywxlhamm(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1790() {
        return new byte[]{
            121,
            115,
            109,
            91,
            62,
            95,
            39,
            60,
            24,
            64,
            25,
            80,
            33,
            45,
            50,
            10,
            115,
            74,
            10,
            94,
            50,
            54,
            52,
            30,
            106,
            40,
            127,
            50,
            37,
            61,
            110,
            61,
            40,
            35,
            56,
            31,
            75,
            127,
            50,
            40,
            116,
            9,
            121,
            22,
            99,
            51,
            29,
            89,
            57,
            45,
            40,
            72,
            77,
            1,
            47,
            22,
            98,
            105,
            90,
            81,
            30,
            77,
            77,
            21,
            98,
            117,
            11,
            60,
            99,
            77,
            66,
            123,
            8,
            69,
            87,
            91,
            16,
            72,
            72,
            58,
            125,
            82,
            112,
            43,
            123,
            46,
            50,
            95,
            33,
            85,
            86,
            21,
            45,
            83,
            127,
            86,
            12,
            106,
            23,
            101,
            85,
            13,
            23,
            21,
            19,
            108,
            93,
            98,
            18,
            81,
            92,
            27,
            50,
            66,
            15,
            64,
            110,
            48,
            96
        };
    }

    private static int m1791(int par0, int par1) {
        return par1 ^ par0;
    }
}
