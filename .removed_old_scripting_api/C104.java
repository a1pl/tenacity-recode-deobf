package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Timer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C104 implements C389 {
    private static int f621;
    private transient int f622;
    private static String[] f623 = new String[15];

    public C104() {
        int var4 = 686085922 ^ 1710457112;
        C104 var1 = this;
        var1./* $VF: Unable to resugar constructor */<init>();
        var4 = 865411192 ^ var4;
        var4 = 103545726 ^ 1512908258 ^ Integer.parseInt("579119326");
        this.f622 = 2105433103 ^ f621;
        var4 = m440(var4, 573575775);
    }

    public void setTimer(float par0) {
        int var7 = 579220199 ^ 219549239 ^ 759222685;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 377973352) {
            var7 ^= 2029567690;
            Minecraft var2 = mc;
            Timer var4 = var2.timer;
            float var3 = par0;
            var4.timerSpeed = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -784163781) {
                var7 = 2107679608 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 377973352) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1124523819 ^ var7)) {
                int var10000 = 1251483663 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -784163781
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (100891191 ^ var7)) {
                    var10000 = 1186212643 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isSinglePlayer() {
        int var5 = 1866238729 ^ 2120305510 ^ 759222685;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -521629807) {
            var5 = 585739382 ^ var5;
            Minecraft var1 = mc;
            return var1.isSingleplayer();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -521629807) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1986744379 ^ var5)) {
                int var10000 = 150830787 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -140121056
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1645885670 ^ var5)) {
                    var10000 = 2000763900 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public float timer() {
        int var6 = 1347199794 ^ 2051638664 ^ 759222685;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 976206136) {
            var6 = 447359823 ^ var6;
            Minecraft var1 = mc;
            Timer var2 = var1.timer;
            return var2.timerSpeed;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -276896960) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1126926688 ^ var6)) {
                int var10000 = 1971799039 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 976206136
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1162559032 ^ var6)) {
                    var10000 = 1869540532 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public List<EntityLivingBase> getLivingEntities() {
        int var14 = 917944824 ^ 332747132 ^ 759222685;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1092208840) {
            var14 = 410688190 ^ var14;
            Minecraft var1 = mc;
            WorldClient var3 = var1.theWorld;
            List var4 = var3.getLoadedEntityList();
            Stream var5 = var4.stream();
            Predicate var2 = par0 -> {
                int var5x = 972782458 ^ 742148326 ^ 1346276754;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 802025586) {
                    var5x = 448722332 ^ var5x;
                    Entity var1x = par0;
                    return var1x instanceof EntityLivingBase;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 802025586) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (4769005 ^ var5x)) {
                        int var10000x = 1490595707 ^ var5x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -96838510
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (27110653 ^ var5x)) {
                            var10000x = 1203730284 ^ var5x;
                            throw new RuntimeException();
                        }
                    }
                }
            };
            Stream var6 = var5.filter(var2);
            Function var10 = par0 -> {
                int var5x = 1300721898 ^ 1160431098 ^ 1346276754;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -996555758) {
                    var5x = 507636374 ^ var5x;
                    Entity var1x = par0;
                    return (EntityLivingBase)var1x;
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -996555758) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1451956670 ^ var5x)) {
                        int var10000x = 1859744259 ^ var5x;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 915837090
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (848642031 ^ var5x)) {
                            var10000x = 2053919634 ^ var5x;
                            throw new RuntimeException();
                        }
                    }
                }
            };
            Stream var7 = var6.map(var10);
            Collector var11 = Collectors.toList();
            Object var8 = var7.collect(var11);
            return (List<EntityLivingBase>)var8;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2100486856) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1600961269 ^ var14)) {
                int var10000 = 1083629977 ^ var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1092208840
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1069530162 ^ var14)) {
                    var10000 = 476867041 ^ var14;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f623[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f623[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f623[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f623[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f623[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f623[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f623[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f623[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f623[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f623[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f623[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f623[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f623[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f623[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f623[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-394957255135789607L).nextInt();
        f621 = -863288641 ^ var3;
    }

    public static String ohlorzwlqb(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m439() {
        return new byte[]{
            126,
            6,
            6,
            101,
            80,
            123,
            127,
            48,
            36,
            5,
            32,
            118,
            32,
            22,
            57,
            127,
            33,
            90,
            28,
            45,
            116,
            104,
            123,
            112,
            32,
            54,
            60,
            3,
            113,
            40,
            77,
            71,
            92,
            127,
            26,
            80,
            2
        };
    }

    private static int m440(int par0, int par1) {
        return par1 ^ par0;
    }
}
