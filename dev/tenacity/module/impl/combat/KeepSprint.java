package dev.tenacity.module.impl.combat;


import dev.tenacity.event.impl.player.KeepSprintEvent;
import dev.tenacity.module.Category;
import dev.tenacity.module.Module;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class KeepSprint extends Module {
    private static int f2572;
    private transient int f2573;
    private static byte[] f2574 = m2663();
    private static String[] f2575 = new String[19];

    public KeepSprint() {
        super("KeepSprint", Category.COMBAT, "Stops sprint reset after hitting");
        int var7 = 1729117444 ^ 1614500606;
        
        String var2 = "KeepSprint";
        Category var3 = Category.COMBAT;
        String var4 = "Stops sprint reset after hitting";
        
        var7 = m2664(var7, 688192287);
        var7 = 1451629017 ^ 1254795147 ^ Integer.parseInt("845359799");
        this.f2573 = 1088734003 ^ f2572;
        var7 = 1896286506 ^ var7;
        var7 = 943957602 ^ var7;
    }

    @Override
    public void onKeepSprintEvent(KeepSprintEvent par0) {
        int var5 = 825785949 ^ 1412114457 ^ 1388267815;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1117717735) {
            var5 = 63447068 ^ var5;
            KeepSprintEvent var2 = par0;
            var2.cancel();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1558053895) {
                var5 = 689902352 ^ var5;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1558053895) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1495360187 ^ var5));

                int var9 = 31458274 ^ var5;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1117717735) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2135673051 ^ var5)) {
                    int var10000 = 1402005905 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -338074760
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1061180482 ^ var5)) {
                        var10000 = 551939192 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f2575[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2575[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f2575[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f2575[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f2575[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f2575[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f2575[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f2575[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f2575[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f2575[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f2575[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2575[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f2575[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f2575[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f2575[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f2575[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f2575[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f2575[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f2575[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-4123230774646955882L).nextInt();
        f2572 = 894628280 ^ var3;
    }

    public static String ybshfolexa(byte[] par0, int par1) {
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
            byte[] var27 = f2574;
            int var31 = var7;
            byte[] var34 = f2574;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2663() {
        return new byte[]{
            62,
            103,
            35,
            63,
            47,
            74,
            4,
            57,
            20,
            100,
            92,
            18,
            12,
            34,
            19,
            54,
            2,
            110,
            118,
            63,
            83,
            97,
            2,
            9,
            58,
            20,
            44,
            9,
            83,
            34,
            100,
            91,
            54,
            115,
            61,
            60,
            12,
            21,
            64,
            55,
            118,
            51,
            80,
            122,
            105,
            9,
            40,
            12,
            37,
            40,
            21,
            104,
            43,
            5,
            53,
            103,
            44,
            113,
            29,
            31,
            7,
            120,
            50,
            91,
            14,
            43,
            19,
            25,
            4,
            17,
            96,
            98,
            53,
            62,
            36,
            30,
            40,
            29,
            119,
            55,
            12,
            100,
            11,
            60,
            118,
            61,
            12
        };
    }

    private static int m2664(int par0, int par1) {
        return par1 ^ par0;
    }
}
