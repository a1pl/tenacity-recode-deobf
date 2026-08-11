package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C220 {
    private static int f1293;
    private transient int f1294;
    private static String[] f1295 = new String[13];

    public C220() {
        super();
        int var4 = 560326898 ^ 882596213;
        
        
        var4 = 1417319143 ^ var4;
        var4 = 959295068 ^ 1398263557 ^ Integer.parseInt("738083385");
        this.f1294 = 23980348 ^ f1293;
        var4 = m1086(var4, 875254760);
    }

    public static boolean isKeyDown(int par0) {
        int var10 = 1660929870 ^ 1431603000 ^ 1955217204;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 420215314) {
            var10 ^= 1304854618;
            int var1 = par0;
            if (var1 > (250085144 ^ var10)) {
                var10 = m1086(var10, 1476001820);
                int var6 = par0;
                return Keyboard.isKeyDown(var6);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2000681152) {
                var10 = 1514938935 ^ var10;
                int var3 = par0;
                byte var2 = (byte)(1420549451 ^ var10);
                int var4 = var3 + var2;
                return Mouse.isButtonDown(var4);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 2000681152) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2069465787 ^ var10)) {
                int var10000 = 1429180378 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 420215314
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1325222358 ^ var10)) {
                    var10000 = 1844310235 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -923797470
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (2097888968 ^ var10)) {
                        var10000 = 1650611686 ^ var10;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f1295[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1295[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1295[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1295[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1295[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1295[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1295[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1295[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1295[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1295[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1295[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1295[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1295[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(2758488029494735836L).nextInt();
        f1293 = 1816326895 ^ var3;
    }

    public static String glyqxnlvol(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1085() {
        return new byte[]{
            21,
            50,
            83,
            65,
            73,
            1,
            43,
            120,
            72,
            32,
            122,
            44,
            120,
            45,
            10,
            85,
            64,
            28,
            125,
            74,
            37,
            4,
            44,
            22,
            81,
            42,
            95,
            9,
            74,
            24,
            108,
            55,
            22,
            41,
            115,
            22,
            115,
            83,
            38,
            18,
            66,
            2,
            118,
            29,
            64,
            118,
            100,
            77,
            6,
            11,
            67,
            6,
            115,
            104,
            51,
            91,
            74,
            94,
            32,
            61,
            103,
            30,
            126,
            112,
            26,
            1,
            86,
            23,
            18,
            79,
            42,
            98,
            5,
            16,
            96,
            9,
            62,
            124,
            46,
            16,
            97,
            115,
            28,
            20,
            31,
            80,
            6,
            104,
            102,
            127
        };
    }

    private static int m1086(int par0, int par1) {
        return par1 ^ par0;
    }
}
