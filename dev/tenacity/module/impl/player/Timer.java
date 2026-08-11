package dev.tenacity.module.impl.player;


import dev.tenacity.utils.client.addons.mobends.client.renderer.SwordTrail;
import dev.tenacity.module.Category;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class Timer extends Module {
    private final NumberSetting f616;
    private static int f617;
    private transient int f618;
    private static byte[] f619 = m435();
    private static String[] f620 = new String[13];

    @Override
    public void onMotionEvent(Location par0) {
        int var10 = 633841920 ^ 8278624 ^ 488514970;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -985729071) {
            var10 = 149748098 ^ var10;
            Timer var2 = this;
            Timer var3 = this;
            NumberSetting var5 = var3.f616;
            Double var6 = var5.getValue();
            float var7 = var6.floatValue();
            byte var4 = (byte)(810231672 ^ var10);
            SwordTrail.request(var2, var7, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2108081215) {
                var10 = 659032450 ^ var10;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1206290480) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (13383327 ^ var10)) {
                        int var13 = 1535328034 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2108081215
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1217505169 ^ var10)) {
                            var13 = 608322660 ^ var10;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -985729071) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2032884570 ^ var10));

            int var10000 = 1316716502 ^ var10;
            throw new IOException("double");
        }
    }

    @Override
    public void onDisable() {
        int var5 = 262335673 ^ 1001521755 ^ 488514970;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1215716289) {
            var5 ^= 64465280;
            Timer var1 = this;
            SwordTrail.release(var1);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1456150465) {
                var5 ^= 859261110;
                Timer var2 = this;
                var2.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -814656912) {
                    var5 = 1336822464 ^ var5;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1456150465) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (211079700 ^ var5)) {
                int var10000 = 2002568559 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1215716289
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1093870096 ^ var5)) {
                    var10000 = 1892869396 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -814656912
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (629110773 ^ var5)) {
                        var10000 = 1482698091 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public Timer() {
        super("Timer", Category.PLAYER, "changes game speed");
        int var24 = 1355679606 ^ 1232146061;
        
        String var2 = "Timer";
        Category var3 = Category.PLAYER;
        String var4 = "changes game speed";
        
        var24 = m436(var24, 1057820534);
        var24 = 1578863537 ^ 1000097292 ^ Integer.parseInt("1127598896");
        this.f618 = 1042512032 ^ f617;
        var24 = 1668187188 ^ var24;
        var24 = 167955670 ^ var24;
        Timer var13 = this;
        String var18 = "Amount";
        double var5 = 1.0;
        double var7 = 10.0;
        double var9 = 0.1;
        double var11 = 0.1;
        NumberSetting var15 = new NumberSetting(var18, var5, var7, var9, var11);
        var13.f616 = var15;
        var24 = 789793976 ^ var24;
        Timer var14 = this;
        byte var16 = 1;
        Setting[] var17 = new Setting[var16];
        byte var19 = 0;
        Timer var20 = this;
        NumberSetting var21 = var20.f616;
        var17[var19] = var21;
        var14.addSettings(var17);
        var24 = 1122044843 ^ var24;
    }

    static {
        f620[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f620[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f620[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f620[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f620[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f620[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f620[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f620[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f620[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f620[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f620[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f620[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f620[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(3818476205935911047L).nextInt();
        f617 = 738647868 ^ var3;
    }

    public static String alltzvqdpz(byte[] par0, int par1) {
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
            byte[] var27 = f619;
            int var31 = var7;
            byte[] var34 = f619;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m435() {
        return new byte[]{
            3,
            100,
            78,
            72,
            44,
            100,
            58,
            26,
            45,
            75,
            101,
            98,
            33,
            118,
            74,
            111,
            81,
            53,
            126,
            77,
            81,
            118,
            39,
            90,
            27,
            82,
            7,
            74,
            57,
            126,
            107,
            16,
            36,
            87,
            67,
            104,
            78,
            104,
            59,
            72,
            124,
            75,
            113,
            74,
            45,
            109,
            42,
            118,
            87,
            91,
            61,
            59,
            13,
            77,
            2,
            71,
            96,
            43,
            32,
            22,
            49,
            1,
            12,
            50,
            19,
            26,
            86,
            35,
            18,
            80,
            101,
            24,
            68,
            120,
            73,
            50,
            51
        };
    }

    private static int m436(int par0, int par1) {
        return par0 ^ par1;
    }
}
