package dev.tenacity.module.impl.player;


import dev.tenacity.event.impl.player.SafeWalkEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class SafeWalk extends Module {
    private static int f1474;
    private transient int f1475;
    private static byte[] f1476 = m1251();
    private static String[] f1477 = new String[18];

    @Override
    public void onSafeWalkEvent(SafeWalkEvent par0) {
        int var8 = 1755296979 ^ 1854125295 ^ 15218652;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 933347072) {
            var8 = 913731007 ^ var8;
            Minecraft var2 = mc;
            EntityPlayerSP var4 = var2.thePlayer;
            if (var4 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -2079141127) {
                    var8 = 1115975678 ^ var8;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -2079141127) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (131537390 ^ var8));

                    int var16 = 1162805777 ^ var8;
                    throw new IOException("double");
                }
            } else {
                var8 = 1761433377 ^ var8;
                SafeWalkEvent var5 = par0;
                byte var3 = (byte)(1484721535 ^ var8);
                var5.setSafe((boolean)var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1007129614) {
                    var8 = 1308097781 ^ var8;
                } else {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1007129614) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1232560398 ^ var8)) {
                            int var13 = 644462445 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1875792629
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (261390352 ^ var8)) {
                                var13 = 958946335 ^ var8;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1404597160
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (781364685 ^ var8)) {
                                    var13 = 1513335258 ^ var8;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 933347072) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1016835217 ^ var8));

            int var10000 = 769582870 ^ var8;
            throw new IllegalAccessException("double");
        }
    }

    public SafeWalk() {
        super("SafeWalk", Category.PLAYER, "prevents walking off blocks");
        int var7 = 694235115 ^ 290562479;
        
        String var2 = "SafeWalk";
        Category var3 = Category.PLAYER;
        String var4 = "prevents walking off blocks";
        
        var7 = 1092623490 ^ var7;
        var7 = 28909562 ^ 391161395 ^ Integer.parseInt("1878600463");
        this.f1475 = 1876151327 ^ f1474;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 177235279:
                    var7 ^= 1821002368;
                case 566748492:
                    var7 = 2105198113 ^ var7;
                    return;
                case 684665975:
                default:
                    throw new IllegalAccessException();
                case 1717759926:
            }
        }
    }

    static {
        f1477[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1477[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(8060452124249883383L).nextInt();
        f1474 = -969648221 ^ var3;
    }

    public static String ncactyofge(byte[] par0, int par1) {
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
            byte[] var27 = f1476;
            int var31 = var7;
            byte[] var34 = f1476;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1251() {
        return new byte[]{
            61,
            21,
            80,
            14,
            65,
            116,
            107,
            112,
            45,
            43,
            68,
            120,
            11,
            52,
            28,
            45,
            74,
            96,
            65,
            75,
            58,
            52,
            49,
            120,
            85,
            60,
            78,
            60,
            59,
            37,
            93,
            62,
            36,
            12,
            90,
            21,
            87,
            105,
            3,
            7,
            32,
            99,
            84,
            124,
            87,
            6,
            114,
            62,
            7,
            59,
            87,
            42,
            12,
            102,
            41,
            55,
            65,
            25,
            56,
            14,
            68
        };
    }
}
