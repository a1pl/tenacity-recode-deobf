package dev.tenacity.module.impl.misc;


import dev.tenacity.event.impl.game.TickEvent;
import dev.tenacity.module.Category;
import dev.tenacity.utils.server.PacketUtils;
import dev.tenacity.module.Module;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C16PacketClientStatus;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class AutoRespawn extends Module {
    private static int f2211;
    private transient int f2212;
    private static String f2213 = ByteBuffer.wrap(m2250()).asCharBuffer().toString();
    private static String[] f2214 = new String[15];

    @Override
    public void onTickEvent(TickEvent par0) {
        int var11 = 1541839058 ^ 2074767423 ^ 872210761;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1652536032) {
            var11 = 637530966 ^ var11;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            if (var4 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1300244591) {
                    var11 ^= 268723452;
                    Minecraft var5 = mc;
                    EntityPlayerSP var6 = var5.thePlayer;
                    byte var7 = (byte)((var6.isDead) ? 1 : 0);
                    if (var7 == (642489870 ^ var11)) {
                        var11 = 1078561134 ^ var11;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 844951665) {
                        var11 ^= 1981294558;
                        C16PacketClientStatus.EnumState var3 = C16PacketClientStatus.EnumState.PERFORM_RESPAWN;
                        C16PacketClientStatus var8 = new C16PacketClientStatus(var3);
                        PacketUtils.sendPacketNoEvent(var8);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2103587198) {
                            var11 = 911322800 ^ var11;
                            return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 844951665) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1682953659 ^ var11)) {
                        int var16 = 57184464 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 806402819
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (997265788 ^ var11)) {
                            var16 = 1480270758 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1300244591
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (12574748 ^ var11)) {
                                var16 = 1389978042 ^ var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2103587198
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (655576179 ^ var11)) {
                                    var16 = 1300592361 ^ var11;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            } else {
                var11 = 1347284370 ^ var11;
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1652536032) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (472171554 ^ var11));

            int var10000 = 20699636 ^ var11;
            throw new RuntimeException("double");
        }
    }

    public AutoRespawn() {
        super("AutoRespawn", Category.MISC, "automatically respawn");
        int var7 = 1153349024 ^ 1718861104;
        
        String var2 = "AutoRespawn";
        Category var3 = Category.MISC;
        String var4 = "automatically respawn";
        
        var7 = 563027400 ^ var7;
        var7 = 2079037540 ^ 1249349334 ^ Integer.parseInt("853410794");
        this.f2212 = 1553720166 ^ f2211;
        var7 = 16861165 ^ var7;
        var7 = 216776299 ^ var7;
    }

    static {
        f2214[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2214[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2214[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2214[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2214[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2214[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2214[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2214[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2214[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2214[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2214[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2214[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2214[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2214[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2214[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-5976477720851140082L).nextInt();
        f2211 = -545657810 ^ var3;
    }

    public static String sulzouesnj(byte[] par0, int par1) {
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
        String var29 = f2213;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m2250() {
        return new byte[0];
    }
}
