package dev.tenacity.utils.client.addons.rise;

import dev.tenacity.utils.misc.RandomUtil;
import dev.tenacity.utils.player.RotationUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class RotationUtil {
    private static final Minecraft f2420;
    private static int f2421;
    private transient int f2422;
    private static byte[] f2423 = m2440();
    private static String[] f2424 = new String[17];

    private RotationUtil() {
        super();
        int var4 = 104780893 ^ 2083261655;
        
        
        var4 = m2441(var4, 1147813592);
        var4 = 1188129646 ^ 920712461 ^ Integer.parseInt("1313437745");
        this.f2422 = 949880879 ^ f2421;
        var4 = 403421922 ^ var4;
    }

    public static Vec3 getHitVec3(EntityLivingBase par0) {
        int var12 = 1578685476 ^ 816727373 ^ 718185759;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 599892914) {
            var12 ^= 1988085083;
            Minecraft var1 = f2420;
            EntityPlayerSP var4 = var1.thePlayer;
            float var2 = 1.0F;
            Vec3 var5 = var4.getPositionEyes(var2);
            Vec3 var3 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -1874884247) {
                var12 = 1842293833 ^ var12;
                Vec3 var6 = var3;
                EntityLivingBase var8 = par0;
                AxisAlignedBB var9 = var8.getEntityBoundingBox();
                return RotationUtils.clampVecToBox(var6, var9);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) != -1874884247) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (281940541 ^ var12)) {
                int var10000 = 414002347 ^ var12;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == -28906718
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (1671920329 ^ var12)) {
                    var10000 = 290352891 ^ var12;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == 599892914
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var12) == (869763759 ^ var12)) {
                        var10000 = 270731859 ^ var12;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static float[] getRotationsToVector(Vec3 par0) {
        int var20 = 1272652748 ^ 314950878 ^ 718185759;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -1635643285) {
            var20 ^= 1796355272;
            Minecraft var1 = f2420;
            EntityPlayerSP var7 = var1.thePlayer;
            float var2 = 1.0F;
            Vec3 var8 = var7.getPositionEyes(var2);
            Vec3 var5 = var8;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -971786712) {
                var20 ^= 929336497;
                Vec3 var9 = var5;
                Vec3 var13 = par0;
                RotationUtils.Rotation var10 = RotationUtils.lookAt(var9, var13);
                RotationUtils.Rotation var6 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2100810657) {
                    var20 = 392118453 ^ var20;
                    byte var11 = (byte)(955890371 ^ var20);
                    float[] var12 = new float[var11];
                    byte var3 = (byte)(955890369 ^ var20);
                    RotationUtils.Rotation var4 = var6;
                    float var15 = var4.getYaw();
                    var12[var3] = var15;
                    byte var14 = (byte)(955890368 ^ var20);
                    RotationUtils.Rotation var16 = var6;
                    float var17 = var16.getPitch();
                    var12[var14] = var17;
                    return var12;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) != -1635643285) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (275031203 ^ var20)) {
                int var10000 = 2001280122 ^ var20;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -942811639
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (443081171 ^ var20)) {
                    var10000 = 252986211 ^ var20;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == -971786712
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (395149343 ^ var20)) {
                        var10000 = 1349807146 ^ var20;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == 2100810657
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var20) == (784084021 ^ var20)) {
                            var10000 = 476708215 ^ var20;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }
    }

    public static float[] getRotations(EntityLivingBase par0) {
        int var6 = 1190598310 ^ 107530221 ^ 718185759;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1384882851) {
            var6 = 539777038 ^ var6;
            EntityLivingBase var1 = par0;
            Vec3 var2 = getHitVec3(var1);
            return getRotationsToVector(var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1384882851) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1580769180 ^ var6)) {
                int var10000 = 667502943 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1407804114
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (667671965 ^ var6)) {
                    var10000 = 1132186732 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static float generateYawNoise(float par0) {
        int var28 = 55158580 ^ 3778573 ^ 718185759;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1307922737) {
            var28 = 1198820899 ^ var28;
            float var1 = par0;
            float var2 = par0;
            float var7 = RandomUtil.nextFloat(var1, var2);
            double var8 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1985028139) {
                var28 ^= 322320416;
                long var3 = System.currentTimeMillis();
                long var5 = 2000L;
                long var13 = var3 % var5;
                double var15 = var13;
                double var23 = 200.0;
                double var17 = var15 / var23;
                double var19 = Math.sin(var17);
                double var25 = 0.5;
                double var21 = var19 * var25;
                double var10 = var8 + var21;
                float var12 = (float)var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -270474965) {
                    var28 = 2109030462 ^ var28;
                    return var12;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1985028139) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (343945680 ^ var28)) {
                    int var31 = 1120304967 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -270474965
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (917441748 ^ var28)) {
                        var31 = 115362434 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 38461656
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (777530704 ^ var28)) {
                            var31 = 2106680842 ^ var28;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1307922737) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1071779741 ^ var28));

            int var10000 = 1800626264 ^ var28;
            throw new IllegalAccessException("double");
        }
    }

    public static float generatePitchNoise(float par0) {
        int var28 = 558607817 ^ 753674029 ^ 718185759;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 994672601) {
            var28 ^= 598832969;
            float var1 = par0;
            float var2 = par0;
            float var7 = RandomUtil.nextFloat(var1, var2);
            double var8 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 650298768) {
                var28 ^= 405781784;
                long var3 = System.currentTimeMillis();
                long var5 = 1750L;
                long var13 = var3 % var5;
                double var15 = var13;
                double var23 = 150.0;
                double var17 = var15 / var23;
                double var19 = Math.cos(var17);
                double var25 = 0.3;
                double var21 = var19 * var25;
                double var10 = var8 + var21;
                float var12 = (float)var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -406901424) {
                    var28 = 1130421705 ^ var28;
                    return var12;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 994672601) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (4006332 ^ var28)) {
                int var10000 = 1121932676 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -54934758
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (186319307 ^ var28)) {
                    var10000 = 658456321 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 650298768
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1101523407 ^ var28)) {
                        var10000 = 941596644 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -406901424
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (121574956 ^ var28)) {
                            var10000 = 1457747126 ^ var28;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    static {
        f2424[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2424[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2424[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2424[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2424[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2424[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2424[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2424[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2424[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2424[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2424[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2424[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2424[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2424[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2424[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2424[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2424[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var6 = 24311605 ^ 805293682 ^ Integer.parseInt("1313437745");
        int var3 = new Random(9172945579765206710L).nextInt();
        f2421 = 1621569359 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 102894515) {
            var6 = 2136868235 ^ var6;
            Minecraft var0 = Minecraft.getMinecraft();
            f2420 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -53336088) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1568944185 ^ var6)) {
                    int var10000 = 936614701 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 102894515
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (764050240 ^ var6)) {
                        var10000 = 374289025 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public static String aaxffsxoic(byte[] par0, int par1) {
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
            byte[] var27 = f2423;
            int var31 = var7;
            byte[] var34 = f2423;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2440() {
        return new byte[]{
            9,
            40,
            55,
            51,
            15,
            45,
            101,
            41,
            34,
            8,
            114,
            70,
            10,
            76,
            127,
            26,
            99,
            66,
            123,
            90,
            106,
            20,
            103,
            110,
            109,
            104,
            106,
            10,
            107,
            82,
            27,
            19,
            93,
            108,
            26,
            38,
            99,
            15,
            97,
            11,
            41,
            99,
            93,
            124,
            96,
            71,
            36,
            25,
            10,
            73,
            78,
            107,
            107,
            127,
            108,
            62,
            57,
            86,
            26,
            13,
            124,
            118,
            1,
            109,
            109,
            16,
            41,
            9,
            11,
            100,
            54,
            33,
            32,
            120,
            27,
            72
        };
    }

    private static int m2441(int par0, int par1) {
        return par0 ^ par1;
    }
}
