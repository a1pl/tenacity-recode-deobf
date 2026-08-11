package dev.tenacity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C328 extends C259 {
    private static int f2023;
    private transient int f2024;
    private static byte[] f2025 = m2077();
    private static String[] f2026 = new String[15];

    public C328() {
        super("clearconfig", "Turns off all enabled modules", ".clearconfig", new String[var5]);
        int var9 = 1333621075 ^ 1492608905;
        
        String var2 = "clearconfig";
        String var3 = "Turns off all enabled modules";
        String var4 = ".clearconfig";
        byte var5 = 0;
        String[] var6 = new String[var5];
        
        var9 = m2078(var9, 1436533029);
        var9 = 985422531 ^ 690025948 ^ Integer.parseInt("1367963872");
        this.f2024 = 892750343 ^ f2023;
        var9 = m2078(var9, 1305858851);
        var9 = 116985264 ^ var9;
    }

    @Override
    public void execute(String[] par0) {
        int var11 = 1576769816 ^ 580279297 ^ 1295812514;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1836444199) {
            var11 ^= 2060386973;
            C361 var2 = C361.INSTANCE;
            C344 var4 = var2.getModuleCollection();
            List var5 = var4.getModules();
            Stream var6 = var5.stream();
            Predicate var3 = C73::isEnabled;
            Stream var7 = var6.filter(var3);
            Consumer var8 = C73::toggle;
            var7.forEach(var8);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1156710706) {
                var11 = 145791853 ^ var11;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1836444199) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1422185491 ^ var11)) {
                int var10000 = 48412205 ^ var11;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1156710706
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1084998857 ^ var11)) {
                    var10000 = 675625181 ^ var11;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f2026[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2026[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2026[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f2026[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f2026[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f2026[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f2026[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f2026[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2026[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2026[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f2026[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f2026[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f2026[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f2026[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2026[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(-2012771438041490724L).nextInt();
        f2023 = 1322288459 ^ var3;
    }

    public static String xrugtfkmns(byte[] par0, int par1) {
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
            byte[] var27 = f2025;
            int var31 = var7;
            byte[] var34 = f2025;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m2077() {
        return new byte[]{
            89,
            47,
            126,
            58,
            7,
            25,
            47,
            116,
            34,
            71,
            91,
            11,
            40,
            43,
            16,
            4,
            65,
            112,
            16,
            34,
            7,
            6,
            13,
            119,
            90,
            27,
            33,
            40,
            13,
            87,
            122,
            10,
            47,
            3,
            87,
            33,
            93,
            59,
            19,
            67,
            25,
            85,
            86,
            121,
            49,
            100,
            49,
            52,
            108,
            74,
            85,
            39,
            109,
            33,
            27,
            51,
            86,
            15,
            111,
            127,
            66,
            70,
            12,
            25,
            11,
            79,
            107,
            36,
            23,
            79,
            65,
            116,
            56,
            111
        };
    }

    private static int m2078(int par0, int par1) {
        return par1 ^ par0;
    }
}
