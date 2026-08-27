package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.player.UpdateEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.player.MovementUtils;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class NoWeb extends Module {
    private ModeSetting f1311;
    private boolean f1312;
    public int tick;
    public boolean block;
    private static int f1313;
    private transient int f1314;
    private static String[] f1315 = new String[19];

    public NoWeb() {
        super("NoWeb", Category.PLAYER, "Anti Cobwebs");
        int var21 = 150535239 ^ 449541908;
        
        String var2 = "NoWeb";
        Category var3 = Category.PLAYER;
        String var4 = "Anti Cobwebs";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var21)) {
                case 54775747:
                    var21 = 1046001681 ^ var21;
                case 121378401:
                    var21 = 1422048894 ^ 1300829252 ^ Integer.parseInt("891328888");
                    this.f1314 = 1632407993 ^ f1313;
                    var21 = 510191627 ^ var21;
                    var21 = 425510565 ^ var21;
                    NoWeb var9 = this;
                    String var14 = "Mode";
                    String var5 = "Intave";
                    byte var6 = 1;
                    String[] var18 = new String[var6];
                    byte var7 = 0;
                    String var8 = "Intave";
                    var18[var7] = var8;
                    ModeSetting var11 = new ModeSetting(var14, var5, var18);
                    var9.f1311 = var11;
                    var21 = 32449294 ^ var21;
                    NoWeb var10 = this;
                    byte var12 = 1;
                    Setting[] var13 = new Setting[var12];
                    byte var15 = 0;
                    NoWeb var16 = this;
                    ModeSetting var17 = var16.f1311;
                    var13[var15] = var17;
                    var10.addSettings(var13);
                    var21 = 1107767355 ^ var21;
                    return;
                case 393754323:
                    break;
                case 1973275168:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public void onUpdateEvent(UpdateEvent par0) {
        int var25;
        label204: {
            label183: {
                label191: {
                    var25 = 1433636432 ^ 797177476 ^ 56756756;
                    label172:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -862743037) {
                        var25 = 933098838 ^ var25;
                        Minecraft var2 = mc;
                        EntityPlayerSP var4 = var2.thePlayer;
                        byte var5 = (byte)((var4.isInWeb) ? 1 : 0);
                        if (var5 == (1309640598 ^ var25)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                    case 121526461:
                                        var25 = 1516996092 ^ var25;
                                        return;
                                    case 791394623:
                                    default:
                                        break label191;
                                    case 1623340859:
                                        return;
                                    case 2120276133:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1887190194) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1887190194) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (18311077 ^ var25));

                            int var43 = 974422451 ^ var25;
                            throw new IOException("double");
                        }

                        var25 ^= 504833107;
                        Minecraft var6 = mc;
                        EntityPlayerSP var7 = var6.thePlayer;
                        byte var3 = (byte)(1343792069 ^ var25);
                        var7.isInWeb = (var3 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -2134565334) {
                            break label191;
                        }

                        var25 = 1858706648 ^ var25;
                        byte var8 = (byte)((MovementUtils.isMoving()) ? 1 : 0);
                        if (var8 == (1053900573 ^ var25)) {
                            var25 = m1101(var25, 716520823);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -158730007) {
                            break label183;
                        }

                        var25 = 1589683832 ^ var25;
                        Minecraft var9 = mc;
                        EntityPlayerSP var10 = var9.thePlayer;
                        byte var11 = (byte)((var10.onGround) ? 1 : 0);
                        if (var11 == (1611766117 ^ var25)) {
                            var25 = 1953864463 ^ var25;
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 9227051) {
                            break label204;
                        }

                        var25 = 901861630 ^ var25;
                        Minecraft var12 = mc;
                        EntityPlayerSP var13 = var12.thePlayer;
                        int var14 = var13.ticksExisted;
                        byte var22 = (byte)(1439746456 ^ var25);
                        int var15 = var14 % var22;
                        if (var15 != (1439746459 ^ var25)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                    case 105173836:
                                        var25 ^= 936249528;
                                    case 1913739188:
                                        Minecraft var18 = mc;
                                        EntityPlayerSP var19 = var18.thePlayer;
                                        var19.jump();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 284559643) {
                                            var25 ^= 1637479045;
                                            double var20 = 0.346F;
                                            MovementUtils.strafe(var20);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 473537840) {
                                                var25 = 400765388 ^ var25;
                                                return;
                                            }
                                        }
                                        break label183;
                                    case 913369405:
                                    default:
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 893477226) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1156413047 ^ var25));

                                        int var35 = 138576565 ^ var25;
                                        throw new IOException("double");
                                    case 1522334443:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1366930214) {
                            break label183;
                        }

                        var25 = 291024150 ^ var25;
                        double var16 = 0.734F;
                        MovementUtils.strafe(var16);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 608380010) {
                            break label204;
                        }

                        label179:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                case 80217689:
                                    var25 ^= 1230560883;
                                    break label179;
                                case 137695701:
                                default:
                                    break label172;
                                case 741610274:
                                    break label179;
                                case 786882787:
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 180643740) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var26) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                case 893477226:
                                    var25 = 1525775432 ^ var25;
                                    break;
                                case 1854265328:
                                    var25 = 294251163 ^ var25;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -490044632) {
                            var25 = 138236431 ^ var25;
                            return;
                        }
                        break label191;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1558178992) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (614072543 ^ var25)) {
                            int var10000 = 1112378560 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -862743037
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1753280728 ^ var25)) {
                                var10000 = 1474472943 ^ var25;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -2134565334) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (400924799 ^ var25)) {
                        int var44 = 1614107713 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -490044632
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1013954950 ^ var25)) {
                            var44 = 1480871931 ^ var25;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1854265328) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1348968071 ^ var25)) {
                    int var38 = 267682909 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 284559643
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1835349446 ^ var25)) {
                        var38 = 549743851 ^ var25;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 473537840
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (773944967 ^ var25)) {
                            var38 = 14459191 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1366930214
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (574536534 ^ var25)) {
                                var38 = 1279588154 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -158730007
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (731225397 ^ var25)) {
                                    var38 = 565543907 ^ var25;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 9227051) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (617440750 ^ var25)) {
                int var36 = 1658563329 ^ var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 608380010
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1724182828 ^ var25)) {
                    var36 = 39767359 ^ var25;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    static {
        f1315[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1315[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1315[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1315[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1315[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1315[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1315[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1315[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1315[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1315[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1315[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1315[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1315[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1315[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1315[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1315[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1315[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1315[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1315[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(7706023069369757324L).nextInt();
        f1313 = 1485753197 ^ var3;
    }

    public static String dqaflzcrzi(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1100() {
        return new byte[]{
            110,
            43,
            126,
            29,
            121,
            5,
            103,
            85,
            72,
            46,
            21,
            9,
            55,
            21,
            31,
            76,
            39,
            69,
            58,
            19,
            65,
            26,
            113,
            16,
            117,
            83,
            19,
            102,
            97,
            3,
            55,
            4,
            62,
            100,
            10,
            66,
            96,
            60,
            93,
            28,
            115,
            22,
            29,
            83,
            127,
            82,
            48,
            37,
            64,
            126,
            21,
            51,
            114,
            56,
            57,
            89,
            78,
            1,
            8,
            41,
            94,
            48,
            76,
            36,
            60,
            125,
            109,
            10,
            41,
            18,
            18,
            5,
            32,
            9,
            66,
            112,
            114,
            38,
            113,
            107,
            79,
            108,
            112,
            19,
            77,
            25,
            107,
            46,
            75,
            44,
            16,
            54,
            114,
            91,
            3,
            93,
            47,
            16,
            44,
            108,
            83
        };
    }

    private static int m1101(int par0, int par1) {
        return par0 ^ par1;
    }
}
