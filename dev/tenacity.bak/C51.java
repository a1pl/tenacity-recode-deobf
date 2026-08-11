package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public enum C51 implements C118 {
    LETTERS,
    DIGITS,
    ARABIC_NUMERALS,
    ASCII_LOWERCASE_LETTERS,
    ASCII_UPPERCASE_LETTERS,
    ASCII_LETTERS,
    ASCII_ALPHA_NUMERALS;

    private static byte[] f2813 = m2824();

    C51() {
        super(par0, par1);
        int var8 = 2048899933 ^ 161606010;
        
        String var4 = par0;
        int var5 = par1;
        
        var8 = 62622110 ^ var8;
        var8 = 189713957 ^ 796178966 ^ Integer.parseInt("1413459850");
        var8 = m2832(var8, 184849647);
    }

    // $VF: Failed to inline enum fields
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    static {
        int var39 = 2074320959 ^ 629270592 ^ Integer.parseInt("1413459850");
        var39 = 325390667 ^ var39;
        String var1 = nsryyktatc(m2831(), var39);
        byte var2 = (byte)(427357886 ^ var39);
        C51 var0 = new C51() {
            {
                int var9 = 330837627 ^ 124117394;
                var var3 = this;
                String var4 = par0;
                int var5 = par1;
                Object var6 = null;
                var9 = 244161174 ^ var9;
                var9 = 1629176035 ^ 1879674800 ^ Integer.parseInt("188914220");
                var9 = 1931139549 ^ var9;
            }

            @Override
            public boolean test(int par0) {
                int var6 = 1145469179 ^ 1153815550 ^ 430136624;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -922242648) {
                    var6 = 1816270125 ^ var6;
                    int var2x = par0;
                    return Character.isLetter(var2x);
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -922242648) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1287996314 ^ var6)) {
                        int var10000 = 896352355 ^ var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1424549693
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (844956908 ^ var6)) {
                            var10000 = 585173891 ^ var6;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }

            public static String suclfnrbxq(byte[] par0, byte[] par1, int par2) {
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

            private static byte[] m1780() {
                return new byte[]{
                    39,
                    113,
                    87,
                    25,
                    20,
                    32,
                    3,
                    107,
                    8,
                    107,
                    14,
                    27,
                    63,
                    16,
                    7,
                    38,
                    74,
                    94,
                    48,
                    112,
                    30,
                    88,
                    73,
                    54,
                    100,
                    80,
                    61,
                    26,
                    35,
                    33,
                    47,
                    62,
                    82
                };
            }
        };
        LETTERS = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -876104208) {
            var39 = 2129547441 ^ var39;
            String var11 = nsryyktatc(m2829(), var39);
            byte var24 = (byte)(1737926158 ^ var39);
            C51 var3 = new C51() {
                {
                    int var9 = 300301346 ^ 1256002337;
                    var var3 = this;
                    String var4 = par0;
                    int var5 = par1;
                    Object var6 = null;
                    var9 = m958(var9, 1742797841);
                    var9 = 1200670350 ^ 844633968 ^ Integer.parseInt("1225982700");
                    var9 = m958(var9, 377156747);
                }

                @Override
                public boolean test(int par0) {
                    int var6 = 179742044 ^ 901029333 ^ 1758597915;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1098818414) {
                        var6 = 387668848 ^ var6;
                        int var2 = par0;
                        return Character.isDigit(var2);
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 106661650) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (415240608 ^ var6)) {
                            int var10000 = 873931750 ^ var6;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1098818414
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1703283328 ^ var6)) {
                                var10000 = 2070378807 ^ var6;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }

                public static String cauwyvrifa(byte[] par0, byte[] par1, int par2) {
                    int var3x = par2;
                    String var9 = Integer.toString(var3x);
                    byte[] var10 = var9.getBytes();
                    byte[] var7 = var10;
                    byte var11x = 0;
                    int var8 = var11x;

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
                        byte var24x = (byte)var23;
                        var14[var18] = var24x;
                        var8++;
                    }
                }

                private static byte[] m957() {
                    return new byte[]{
                        107,
                        82,
                        13,
                        109,
                        43,
                        105,
                        79,
                        85,
                        42,
                        27,
                        91,
                        19,
                        33,
                        9,
                        123,
                        37,
                        21,
                        121,
                        113,
                        4,
                        109,
                        45,
                        45,
                        67,
                        90,
                        94,
                        6,
                        105,
                        10,
                        70,
                        68,
                        86,
                        60,
                        82
                    };
                }

                private static int m958(int par0, int par1) {
                    return par0 ^ par1;
                }
            };
            DIGITS = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1018507387) {
                var39 ^= 1091674706;
                String var12 = nsryyktatc(m2825(), var39);
                byte var25 = (byte)(646382687 ^ var39);
                C51 var4 = new C51() {
                    private static byte[] f532 = m374();

                    {
                        int var9 = 1330128419 ^ 580667966;
                        var var3 = this;
                        String var4 = par0;
                        int var5 = par1;
                        Object var6 = null;

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                case 80477356:
                                    var9 = 1500617633 ^ var9;
                                case 1300565531:
                                    var9 = 1341055520 ^ 1251437186 ^ Integer.parseInt("836534046");
                                    var9 = 1289176057 ^ var9;
                                    return;
                                case 1176099604:
                                    break;
                                case 1505292729:
                                default:
                                    throw new RuntimeException();
                            }
                        }
                    }

                    @Override
                    public boolean test(int par0) {
                        int var11;
                        label129: {
                            var11 = 402998436 ^ 1447332516 ^ 186778730;
                            label110:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 723407698) {
                                var11 = 1727670220 ^ var11;
                                int var2 = par0;
                                byte var3 = (byte)(597290390 ^ var11);
                                if (var2 >= var3) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 483355953) {
                                        break label129;
                                    }

                                    var11 ^= 1222131692;
                                    int var4 = par0;
                                    byte var6 = (byte)(1799475827 ^ var11);
                                    if (var4 <= var6) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1510904403) {
                                            break label129;
                                        }

                                        var11 ^= 1032041195;
                                        byte var5 = (byte)(1455579296 ^ var11);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1240267510) {
                                            break label129;
                                        }

                                        var11 = m375(var11, 535748029);

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 231139146) {
                                                throw null;
                                            }

                                            throw new IOException();
                                        } catch (IOException var10) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                                                case -268652311:
                                                    var11 = m375(var11, 1911157436);
                                                    break;
                                                case 1231415522:
                                                    var11 = 87742909 ^ var11;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1622353162) {
                                            var11 = m375(var11, 425533814);
                                            return (boolean)var5;
                                        }
                                        break label110;
                                    }

                                    label117:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                            case 265284654:
                                                var11 ^= 1312204336;
                                            case 1296431636:
                                                break label117;
                                            case 1525202553:
                                                break;
                                            case 1893604970:
                                            default:
                                                break label129;
                                        }
                                    }
                                } else {
                                    label100:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                            case 83501032:
                                                var11 ^= 116300252;
                                                break label100;
                                            case 1384170622:
                                            default:
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1231415522) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1485350786 ^ var11)
                                                );

                                                int var17 = 834510952 ^ var11;
                                                throw new IllegalAccessException("double");
                                            case 1453453754:
                                                break label100;
                                            case 1636018235:
                                        }
                                    }
                                }

                                byte var23 = (byte)(628585594 ^ var11);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 733717457) {
                                    var11 = 1882993069 ^ var11;
                                    return (boolean)var23;
                                }
                                break label129;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1622353162) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1289501609 ^ var11)) {
                                    int var10000 = 803951330 ^ var11;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1436930374
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (632188947 ^ var11)) {
                                        var10000 = 398693557 ^ var11;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 723407698
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (953874937 ^ var11)) {
                                            var10000 = 412310775 ^ var11;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 483355953) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2023975239 ^ var11)) {
                                int var18 = 1474957764 ^ var11;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 733717457
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1371790243 ^ var11)) {
                                    var18 = 389391996 ^ var11;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -268652311
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (25072649 ^ var11)) {
                                        var18 = 403038979 ^ var11;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1240267510
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1219484637 ^ var11)) {
                                            var18 = 1081226183 ^ var11;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1510904403
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (16753482 ^ var11)) {
                                                var18 = 1206887483 ^ var11;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    public static String uzyfhxmzvn(byte[] par0, int par1) {
                        int var2x = par1;
                        String var8 = Integer.toString(var2x);
                        byte[] var9 = var8.getBytes();
                        byte[] var6 = var9;
                        byte var10 = 0;
                        int var7 = var10;

                        while (true) {
                            int var11x = var7;
                            byte[] var3x = par0;
                            int var15 = var3x.length;
                            if (var11x >= var15) {
                                byte[] var24x = par0;
                                Charset var29 = StandardCharsets.UTF_16;
                                return new String(var24x, var29);
                            }

                            byte[] var12x = par0;
                            int var16 = var7;
                            byte var18 = var12x[var16];
                            byte[] var25x = var6;
                            int var4x = var7;
                            byte[] var5 = var6;
                            int var33 = var5.length;
                            int var30 = var4x % var33;
                            byte var26 = var25x[var30];
                            int var19 = var18 ^ var26;
                            byte var20 = (byte)var19;
                            var12x[var16] = var20;
                            byte[] var13 = par0;
                            int var17 = var7;
                            byte var21 = var13[var17];
                            byte[] var27 = f532;
                            int var31 = var7;
                            byte[] var34 = f532;
                            int var35 = var34.length;
                            int var32 = var31 % var35;
                            byte var28 = var27[var32];
                            int var22 = var21 ^ var28;
                            byte var23 = (byte)var22;
                            var13[var17] = var23;
                            var7++;
                        }
                    }

                    private static byte[] m374() {
                        return new byte[]{
                            64,
                            58,
                            39,
                            55,
                            42,
                            96,
                            12,
                            9,
                            119,
                            55,
                            37,
                            108,
                            39,
                            14,
                            79,
                            91,
                            49,
                            106,
                            26,
                            73,
                            83,
                            106,
                            24,
                            125,
                            123,
                            35,
                            16,
                            38,
                            71,
                            57,
                            119,
                            12,
                            14
                        };
                    }

                    private static int m375(int par0, int par1) {
                        return par0 ^ par1;
                    }
                };
                ARABIC_NUMERALS = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 876094185) {
                    var39 ^= 1313875686;
                    String var13 = nsryyktatc(m2828(), var39);
                    byte var26 = (byte)(1758929592 ^ var39);
                    C51 var5 = new C51() {
                        private static byte[] f277 = m196();

                        {
                            int var9 = 1444730576 ^ 1887044435;
                            var var3 = this;
                            String var4 = par0;
                            int var5 = par1;
                            Object var6 = null;
                            var9 = m197(var9, 431333875);
                            var9 = 1150837228 ^ 675627745 ^ Integer.parseInt("1393448829");
                            var9 = m197(var9, 1741348208);
                        }

                        @Override
                        public boolean test(int par0) {
                            int var9;
                            label138: {
                                var9 = 1845713320 ^ 299780230 ^ 1287177800;
                                label110:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1691436239) {
                                    var9 ^= 420420010;
                                    int var2 = par0;
                                    byte var3 = (byte)(711642797 ^ var9);
                                    if (var2 >= var3) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1398175329) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1398175329) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1265668513 ^ var9));

                                            int var17 = 272947567 ^ var9;
                                            throw new IllegalAccessException("double");
                                        }

                                        var9 = 261268376 ^ var9;
                                        int var4 = par0;
                                        byte var6 = (byte)(637037870 ^ var9);
                                        if (var4 <= var6) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 801335969) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 801335969) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1320502532 ^ var9)) {
                                                        int var15 = 1635055068 ^ var9;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -640551334
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9)
                                                                == (1945567530 ^ var9)) {
                                                            var15 = 1406523251 ^ var9;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var9 = 1540897824 ^ var9;
                                            byte var5 = (byte)(2116047221 ^ var9);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -251491421) {
                                                break label138;
                                            }

                                            label116:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                                    case 73327600:
                                                        var9 ^= 328384599;
                                                        break label116;
                                                    case 121605195:
                                                        break;
                                                    case 1434503163:
                                                        break label116;
                                                    case 1601258720:
                                                    default:
                                                        break label110;
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 76125313) {
                                                    throw null;
                                                }

                                                throw new IOException();
                                            } catch (IOException var10) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                                                    case 1446457379:
                                                        var9 = m197(var9, 1347185304);
                                                        break;
                                                    case 1838450971:
                                                        var9 ^= 1463295423;
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -732666655) {
                                                var9 = 1638969943 ^ var9;
                                                return (boolean)var5;
                                            }
                                            break label110;
                                        }

                                        var9 = m197(var9, 381080942);
                                    } else {
                                        label127:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                                case 36625089:
                                                    var9 ^= 421820150;
                                                    break label127;
                                                case 507239372:
                                                    break;
                                                case 1057060625:
                                                    break label127;
                                                case 1182041624:
                                                default:
                                                    break label138;
                                            }
                                        }
                                    }

                                    byte var20 = (byte)(860796986 ^ var9);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1703558703) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1703558703) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (2144706572 ^ var9));

                                        int var19 = 2070936948 ^ var9;
                                        throw new RuntimeException("double");
                                    }

                                    var9 = 1752467185 ^ var9;
                                    return (boolean)var20;
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -732666655) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (997859661 ^ var9)) {
                                        int var10000 = 1137990966 ^ var9;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1691436239
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (160184520 ^ var9)) {
                                            var10000 = 511454128 ^ var9;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -251491421) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (619692408 ^ var9));

                            int var18 = 1121826033 ^ var9;
                            throw new IOException("double");
                        }

                        public static String mwcuachlwv(byte[] par0, int par1) {
                            int var2x = par1;
                            String var8 = Integer.toString(var2x);
                            byte[] var9 = var8.getBytes();
                            byte[] var6 = var9;
                            byte var10 = 0;
                            int var7 = var10;

                            while (true) {
                                int var11x = var7;
                                byte[] var3x = par0;
                                int var15 = var3x.length;
                                if (var11x >= var15) {
                                    byte[] var24x = par0;
                                    Charset var29 = StandardCharsets.UTF_16;
                                    return new String(var24x, var29);
                                }

                                byte[] var12x = par0;
                                int var16 = var7;
                                byte var18 = var12x[var16];
                                byte[] var25x = var6;
                                int var4x = var7;
                                byte[] var5x = var6;
                                int var33 = var5x.length;
                                int var30 = var4x % var33;
                                byte var26x = var25x[var30];
                                int var19 = var18 ^ var26x;
                                byte var20 = (byte)var19;
                                var12x[var16] = var20;
                                byte[] var13x = par0;
                                int var17 = var7;
                                byte var21 = var13x[var17];
                                byte[] var27 = f277;
                                int var31 = var7;
                                byte[] var34 = f277;
                                int var35 = var34.length;
                                int var32 = var31 % var35;
                                byte var28 = var27[var32];
                                int var22 = var21 ^ var28;
                                byte var23 = (byte)var22;
                                var13x[var17] = var23;
                                var7++;
                            }
                        }

                        private static byte[] m196() {
                            return new byte[]{
                                14,
                                45,
                                57,
                                45,
                                101,
                                36,
                                18,
                                3,
                                74,
                                94,
                                55,
                                82,
                                15,
                                49,
                                64,
                                125,
                                47,
                                84,
                                111,
                                76,
                                16,
                                5,
                                59,
                                67,
                                9,
                                15,
                                88,
                                38,
                                84,
                                126,
                                110,
                                127,
                                25,
                                66,
                                69,
                                25,
                                22,
                                91,
                                105,
                                9,
                                22,
                                17,
                                42,
                                53,
                                30,
                                94,
                                80,
                                23,
                                93,
                                21,
                                8,
                                1,
                                92,
                                41,
                                92,
                                61,
                                54,
                                126,
                                35,
                                13,
                                97,
                                90,
                                27,
                                39,
                                34,
                                25,
                                9,
                                65,
                                81,
                                9,
                                127,
                                95,
                                50,
                                126,
                                101,
                                65,
                                15,
                                69,
                                113,
                                121,
                                90,
                                6,
                                60,
                                11,
                                79,
                                15,
                                79,
                                36,
                                60,
                                83,
                                106,
                                89,
                                76,
                                68,
                                55,
                                4,
                                108,
                                112,
                                9,
                                75,
                                19,
                                21,
                                16,
                                13,
                                20,
                                101,
                                30,
                                17,
                                35,
                                94,
                                48,
                                22,
                                70,
                                55,
                                57,
                                88,
                                28,
                                15,
                                79,
                                72
                            };
                        }

                        private static int m197(int par0, int par1) {
                            return par0 ^ par1;
                        }
                    };
                    ASCII_LOWERCASE_LETTERS = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1186534875) {
                        var39 ^= 330450961;
                        String var14 = nsryyktatc(m2826(), var39);
                        byte var27 = (byte)(2070244014 ^ var39);
                        C51 var6 = new C51() {
                            {
                                int var9 = 2018772558 ^ 2004336656;
                                var var3 = this;
                                String var4 = par0;
                                int var5 = par1;
                                Object var6 = null;

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                        case 223698805:
                                            var9 = 2040774180 ^ var9;
                                        case 1489873817:
                                            var9 = 231435750 ^ 1537511393 ^ Integer.parseInt("552573565");
                                            var9 = m2418(var9, 1160126092);
                                            return;
                                        case 1154753596:
                                            break;
                                        case 1275277583:
                                        default:
                                            throw new RuntimeException();
                                    }
                                }
                            }

                            @Override
                            public boolean test(int par0) {
                                int var9;
                                label114: {
                                    var9 = 336107996 ^ 1336481449 ^ 315594855;
                                    label113:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1265678482) {
                                        var9 ^= 1201358555;
                                        int var2 = par0;
                                        byte var3 = (byte)(250958216 ^ var9);
                                        if (var2 >= var3) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 2007666248) {
                                                break label113;
                                            }

                                            var9 ^= 122145292;
                                            int var4 = par0;
                                            byte var6 = (byte)(162700191 ^ var9);
                                            if (var4 <= var6) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1301601832) {
                                                    break label114;
                                                }

                                                var9 ^= 1330464960;
                                                byte var5 = (byte)(1191170820 ^ var9);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 939431978) {
                                                    var9 = 1640718564 ^ var9;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 200686519) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var10) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                                                            case 967155465:
                                                                var9 = 1015719264 ^ var9;
                                                                break;
                                                            case 1734984496:
                                                                var9 = 391327463 ^ var9;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -571427832) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var9)
                                                                        != -571427832
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var9)
                                                                    != (1579444640 ^ var9)
                                                            );

                                                            int var10000 = 1869567390 ^ var9;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var9 = m2418(var9, 413571624);
                                                        return (boolean)var5;
                                                    }
                                                }
                                                break label113;
                                            }

                                            label105:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                                    case 46793855:
                                                        var9 ^= 1869536140;
                                                    case 1097979375:
                                                        break label105;
                                                    case 1616987303:
                                                    default:
                                                        break label114;
                                                    case 1877066641:
                                                }
                                            }
                                        } else {
                                            var9 ^= 1747521920;
                                        }

                                        byte var22 = (byte)(1725710409 ^ var9);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 920781387) {
                                            var9 = 1707396320 ^ var9;
                                            return (boolean)var22;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 967155465) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1996511107 ^ var9)) {
                                            int var17 = 250354882 ^ var9;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 920781387
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (403823583 ^ var9)) {
                                                var17 = 1077599500 ^ var9;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2007666248
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1903172100 ^ var9)) {
                                                    var17 = 919196184 ^ var9;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 939431978
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9)
                                                            == (763598936 ^ var9)) {
                                                        var17 = 1701943374 ^ var9;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1265678482
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9)
                                                                == (925323711 ^ var9)) {
                                                            var17 = 815450067 ^ var9;
                                                            throw new IllegalAccessException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1301601832) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1951282846 ^ var9)) {
                                        int var15 = 70102529 ^ var9;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1734984496
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (973160167 ^ var9)) {
                                            var15 = 2017428175 ^ var9;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            public static String bdqjavhslh(byte[] par0, byte[] par1, int par2) {
                                int var3x = par2;
                                String var11x = Integer.toString(var3x);
                                byte[] var12x = var11x.getBytes();
                                byte[] var9 = var12x;
                                byte var13x = 0;
                                int var10 = var13x;

                                while (true) {
                                    int var14x = var10;
                                    byte[] var4x = par0;
                                    int var18 = var4x.length;
                                    if (var14x >= var18) {
                                        byte[] var5x = par0;
                                        Charset var6x = StandardCharsets.UTF_16;
                                        return new String(var5x, var6x);
                                    }

                                    byte[] var16 = par0;
                                    int var19 = var10;
                                    byte var21 = var16[var19];
                                    byte[] var27x = var9;
                                    int var7 = var10;
                                    byte[] var8 = var9;
                                    int var34 = var8.length;
                                    int var31 = var7 % var34;
                                    byte var28 = var27x[var31];
                                    int var22 = var21 ^ var28;
                                    byte var23 = (byte)var22;
                                    var16[var19] = var23;
                                    byte[] var17 = par0;
                                    int var20 = var10;
                                    byte var24x = var17[var20];
                                    byte[] var29 = par1;
                                    int var32 = var10;
                                    byte[] var35 = par1;
                                    int var36 = var35.length;
                                    int var33 = var32 % var36;
                                    byte var30 = var29[var33];
                                    int var25x = var24x ^ var30;
                                    byte var26x = (byte)var25x;
                                    var17[var20] = var26x;
                                    var10++;
                                }
                            }

                            private static byte[] m2417() {
                                return new byte[]{
                                    103,
                                    23,
                                    78,
                                    57,
                                    70,
                                    32,
                                    81,
                                    108,
                                    15,
                                    63,
                                    127,
                                    38,
                                    103,
                                    5,
                                    38,
                                    66,
                                    124,
                                    9,
                                    93,
                                    41,
                                    39,
                                    92,
                                    89,
                                    114,
                                    58,
                                    47,
                                    62,
                                    81,
                                    53,
                                    31,
                                    105,
                                    102,
                                    18,
                                    58,
                                    15,
                                    86,
                                    5,
                                    14,
                                    1,
                                    33,
                                    70,
                                    118,
                                    11,
                                    7,
                                    29,
                                    75,
                                    95,
                                    4,
                                    87,
                                    119,
                                    101,
                                    30,
                                    97,
                                    34,
                                    48,
                                    88,
                                    34,
                                    14,
                                    127,
                                    102,
                                    108,
                                    74,
                                    15,
                                    122,
                                    110,
                                    33,
                                    15,
                                    87,
                                    15,
                                    104,
                                    100,
                                    87,
                                    101,
                                    110,
                                    56,
                                    107,
                                    84,
                                    46,
                                    80,
                                    78,
                                    98,
                                    3,
                                    16,
                                    52,
                                    49,
                                    65,
                                    95,
                                    12,
                                    123,
                                    7,
                                    33,
                                    125,
                                    112,
                                    122,
                                    28,
                                    41,
                                    23,
                                    33,
                                    120,
                                    48,
                                    115,
                                    54,
                                    88,
                                    17,
                                    121,
                                    95,
                                    116,
                                    102,
                                    16,
                                    68,
                                    49,
                                    52,
                                    61,
                                    61,
                                    4,
                                    77,
                                    111,
                                    32,
                                    13,
                                    81,
                                    46,
                                    9,
                                    1,
                                    89,
                                    125,
                                    107
                                };
                            }

                            private static int m2418(int par0, int par1) {
                                return par0 ^ par1;
                            }
                        };
                        ASCII_UPPERCASE_LETTERS = var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -617917101) {
                            var39 = 505965787 ^ var39;
                            String var15 = nsryyktatc(m2830(), var39);
                            byte var28 = (byte)(1699546740 ^ var39);
                            C51 var7 = new C51() {
                                private static String f1750 = ByteBuffer.wrap(m1553()).asCharBuffer().toString();

                                {
                                    int var9 = 1688690630 ^ 717732906;
                                    var var3 = this;
                                    String var4 = par0;
                                    int var5 = par1;
                                    Object var6 = null;
                                    var9 = 988818938 ^ var9;
                                    var9 = 266066826 ^ 641936051 ^ Integer.parseInt("1560821551");
                                    var9 = m1554(var9, 906719380);
                                }

                                @Override
                                public boolean test(int par0) {
                                    int var11 = 1458910214 ^ 138616036 ^ 1428525610;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1553847872) {
                                        label140: {
                                            var11 = 2108782925 ^ var11;
                                            C51 var2 = ASCII_LOWERCASE_LETTERS;
                                            int var3 = par0;
                                            byte var4 = var2.test(var3);
                                            if (var4 == (1981989765 ^ var11)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1323951061) {
                                                    break label140;
                                                }

                                                var11 = 392301283 ^ var11;
                                                C51 var5 = ASCII_UPPERCASE_LETTERS;
                                                int var8 = par0;
                                                byte var6 = var5.test(var8);
                                                if (var6 == (1631635814 ^ var11)) {
                                                    var11 = m1554(var11, 510143825);
                                                    byte var7 = (byte)(2133386295 ^ var11);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -112778821) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -112778821
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var11)
                                                                != (594919706 ^ var11)
                                                        );

                                                        int var20 = 345290154 ^ var11;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var11 = 875088804 ^ var11;
                                                    return (boolean)var7;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 168184627) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1835799687) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11)
                                                            == (869095998 ^ var11)) {
                                                            int var18 = 1563325364 ^ var11;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 168184627
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11)
                                                                    == (149854488 ^ var11)) {
                                                                var18 = 837144164 ^ var11;
                                                                throw new IOException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var11 = 203335894 ^ var11;
                                            } else {
                                                label124:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                                        case 81997043:
                                                            var11 ^= 461152821;
                                                            break label124;
                                                        case 134290448:
                                                        default:
                                                            break label140;
                                                        case 1223352541:
                                                            break label124;
                                                        case 1457079361:
                                                    }
                                                }
                                            }

                                            byte var25 = (byte)(1834901937 ^ var11);
                                            label106:
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1794313603) {
                                                label112:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                                                        case 65450011:
                                                            var11 ^= 1953839394;
                                                            break label112;
                                                        case 71957666:
                                                            break;
                                                        case 781144373:
                                                        default:
                                                            break label106;
                                                        case 2010498786:
                                                            break label112;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 12837553) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var12) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                                                        case -1835799687:
                                                            var11 = m1554(var11, 1635249072);
                                                            break;
                                                        case -916798320:
                                                            var11 ^= 1242484301;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1725122822) {
                                                    var11 = 405125452 ^ var11;
                                                    return (boolean)var25;
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1725122822) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (2053025309 ^ var11)) {
                                                    int var22 = 1639236730 ^ var11;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1476492442
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11)
                                                            == (440584937 ^ var11)) {
                                                        var22 = 2111022091 ^ var11;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1794313603
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11)
                                                                == (268518094 ^ var11)) {
                                                            var22 = 1398022222 ^ var11;
                                                            throw new IllegalAccessException();
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1323951061) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1538606734 ^ var11));

                                        int var21 = 941322208 ^ var11;
                                        throw new IOException("double");
                                    } else {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 1553847872) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1108074829 ^ var11));

                                        int var10000 = 970671083 ^ var11;
                                        throw new RuntimeException("double");
                                    }
                                }

                                public static String wvglxtexsj(byte[] par0, int par1) {
                                    int var2x = par1;
                                    String var13x = Integer.toString(var2x);
                                    byte[] var14x = var13x.getBytes();
                                    byte[] var8 = var14x;
                                    byte[] var15x = par0;
                                    byte var3x = 0;
                                    byte var16 = var15x[var3x];
                                    short var36 = 255;
                                    int var17 = var16 & var36;
                                    byte var37 = 24;
                                    int var18 = var17 << var37;
                                    byte[] var38 = par0;
                                    byte var4x = 1;
                                    byte var39x = var38[var4x];
                                    short var68 = 255;
                                    int var40 = var39x & var68;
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
                                    int var24x = var23 & var50;
                                    byte var51 = 24;
                                    int var25x = var24x << var51;
                                    byte[] var52 = par0;
                                    byte var75 = 5;
                                    byte var53 = var52[var75];
                                    short var76 = 255;
                                    int var54 = var53 & var76;
                                    byte var77 = 16;
                                    int var55 = var54 << var77;
                                    int var26x = var25x | var55;
                                    byte[] var56 = par0;
                                    byte var78 = 6;
                                    byte var57 = var56[var78];
                                    short var79 = 255;
                                    int var58 = var57 & var79;
                                    byte var80 = 8;
                                    int var59 = var58 << var80;
                                    int var27x = var26x | var59;
                                    byte[] var60 = par0;
                                    byte var81 = 7;
                                    byte var61 = var60[var81];
                                    short var82 = 255;
                                    int var62 = var61 & var82;
                                    int var28x = var27x | var62;
                                    int var10 = var28x;
                                    String var29 = f1750;
                                    int var63 = var10;
                                    int var83 = var10;
                                    int var5x = var9;
                                    int var84 = var83 + var5x;
                                    String var30 = var29.substring(var63, var84);
                                    Charset var64 = StandardCharsets.UTF_16BE;
                                    byte[] var31 = var30.getBytes(var64);
                                    byte[] var11x = var31;
                                    byte var32 = 0;
                                    int var12x = var32;

                                    while (true) {
                                        int var33 = var12x;
                                        byte[] var65 = var11x;
                                        int var66 = var65.length;
                                        if (var33 >= var66) {
                                            byte[] var88 = var11x;
                                            Charset var91 = StandardCharsets.UTF_16BE;
                                            return new String(var88, var91);
                                        }

                                        byte[] var34 = var11x;
                                        int var67 = var12x;
                                        byte var85 = var34[var67];
                                        byte[] var89 = var8;
                                        int var6x = var12x;
                                        byte[] var7x = var8;
                                        int var93 = var7x.length;
                                        int var92 = var6x % var93;
                                        byte var90 = var89[var92];
                                        int var86 = var85 ^ var90;
                                        byte var87 = (byte)var86;
                                        var34[var67] = var87;
                                        var12x++;
                                    }
                                }

                                private static byte[] m1553() {
                                    return new byte[0];
                                }

                                private static int m1554(int par0, int par1) {
                                    return par0 ^ par1;
                                }
                            };
                            ASCII_LETTERS = var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 711472011) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 711472011) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (347347240 ^ var39));

                                int var50 = 1021063022 ^ var39;
                                throw new RuntimeException("double");
                            }

                            var39 = 524454892 ^ var39;
                            String var16 = nsryyktatc(m2827(), var39);
                            byte var29 = (byte)(2047839643 ^ var39);
                            C51 var8 = new C51() {
                                private static byte[] f2119 = m2149();

                                {
                                    int var9 = 990474853 ^ 363526000;
                                    var var3 = this;
                                    String var4 = par0;
                                    int var5 = par1;
                                    Object var6 = null;

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                            case 173866875:
                                                var9 = 461379790 ^ var9;
                                            case 1442559754:
                                                var9 = 1315473479 ^ 482262737 ^ Integer.parseInt("1744153421");

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                                        case 116733179:
                                                            var9 = 359224017 ^ var9;
                                                            return;
                                                        case 392594310:
                                                            return;
                                                        case 887808201:
                                                            break;
                                                        case 979124045:
                                                        default:
                                                            throw new IOException();
                                                    }
                                                }
                                            case 498711833:
                                            default:
                                                throw new IOException();
                                            case 1868323320:
                                        }
                                    }
                                }

                                @Override
                                public boolean test(int par0) {
                                    int var17;
                                    label183: {
                                        label184: {
                                            label172: {
                                                var17 = 902562405 ^ 59365142 ^ 1592744408;
                                                label144:
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1163158875) {
                                                    var17 ^= 442581655;
                                                    C51 var2 = ASCII_LOWERCASE_LETTERS;
                                                    int var3 = par0;
                                                    byte var4 = var2.test(var3);
                                                    if (var4 == (1925959228 ^ var17)) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1772195357) {
                                                            break label144;
                                                        }

                                                        var17 ^= 1431095080;
                                                        C51 var5 = ASCII_UPPERCASE_LETTERS;
                                                        int var10 = par0;
                                                        byte var6 = var5.test(var10);
                                                        if (var6 == (663161108 ^ var17)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1010321569) {
                                                                break label172;
                                                            }

                                                            var17 = 1344350285 ^ var17;
                                                            C51 var7 = ARABIC_NUMERALS;
                                                            int var11 = par0;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1120859445
                                                                )
                                                             {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                            != -1120859445
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                        != (683698231 ^ var17)
                                                                );

                                                                int var22 = 1816023693 ^ var17;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var17 = 1179087895 ^ var17;
                                                            byte var8 = var7.test(var11);
                                                            if (var8 == (836851022 ^ var17)) {
                                                                var17 = 279450473 ^ var17;
                                                                byte var9 = (byte)(558450215 ^ var17);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                    != 172634425) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                                != 172634425
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                            != (702444164 ^ var17)
                                                                    );

                                                                    int var10000 = 1867294188 ^ var17;
                                                                    throw new IllegalAccessException("double");
                                                                }

                                                                var17 = 2086409013 ^ var17;
                                                                return (boolean)var9;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1895126415
                                                                )
                                                             {
                                                                break label183;
                                                            }

                                                            var17 = 99909542 ^ var17;
                                                        } else {
                                                            label151:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                                                    case 211125777:
                                                                        var17 ^= 328344572;
                                                                    case 602887447:
                                                                        break label151;
                                                                    case 1098016771:
                                                                        break;
                                                                    case 1183631168:
                                                                    default:
                                                                        break label184;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        label159:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                                                case 236539119:
                                                                    break;
                                                                case 241872223:
                                                                    var17 ^= 1189012692;
                                                                case 399799550:
                                                                    break label159;
                                                                case 573417433:
                                                                default:
                                                                    break label172;
                                                            }
                                                        }
                                                    }

                                                    byte var31 = (byte)(873802473 ^ var17);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1599514815) {
                                                        var17 = 2089072443 ^ var17;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 211446105) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var15) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                                                                case 500677680:
                                                                    var17 = m2150(var17, 439097529);
                                                                    break;
                                                                case 1150086810:
                                                                    var17 = m2150(var17, 1359442668);
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -860390920) {
                                                            break label183;
                                                        }

                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                                                case 26506780:
                                                                    var17 = 1149483565 ^ var17;
                                                                    return (boolean)var31;
                                                                case 937137287:
                                                                    return (boolean)var31;
                                                                case 1066053783:
                                                                    break;
                                                                case 2018366566:
                                                                default:
                                                                    break label183;
                                                            }
                                                        }
                                                    }
                                                    break label184;
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1163158875) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (138120965 ^ var17)
                                                        )
                                                     {
                                                        int var23 = 272029958 ^ var17;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -391468910
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                == (457639439 ^ var17)) {
                                                            var23 = 1808962456 ^ var17;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1772195357
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17)
                                                                    == (859861588 ^ var17)) {
                                                                var23 = 1580126036 ^ var17;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1010321569) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (812899222 ^ var17));

                                            int var26 = 397740024 ^ var17;
                                            throw new IllegalAccessException("double");
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1599514815) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (517731421 ^ var17));

                                        int var27 = 212654364 ^ var17;
                                        throw new RuntimeException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -860390920) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1960062151 ^ var17)) {
                                            int var28 = 92190620 ^ var17;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1150086810
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1121792961 ^ var17)) {
                                                var28 = 1825354381 ^ var17;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1895126415
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (282625747 ^ var17)) {
                                                    var28 = 915805883 ^ var17;
                                                    throw new IllegalAccessException();
                                                }
                                            }
                                        }
                                    }
                                }

                                public static String zfstbluomv(byte[] par0, int par1) {
                                    int var2x = par1;
                                    String var10 = Integer.toString(var2x);
                                    byte[] var11x = var10.getBytes();
                                    byte[] var8x = var11x;
                                    byte var12x = 0;
                                    int var9 = var12x;

                                    while (true) {
                                        int var13x = var9;
                                        byte[] var3x = par0;
                                        int var17 = var3x.length;
                                        if (var13x >= var17) {
                                            byte[] var4x = par0;
                                            Charset var5x = StandardCharsets.UTF_16;
                                            return new String(var4x, var5x);
                                        }

                                        byte[] var15x = par0;
                                        int var18 = var9;
                                        byte var20 = var15x[var18];
                                        byte[] var26x = var8x;
                                        int var6x = var9;
                                        byte[] var7x = var8x;
                                        int var33 = var7x.length;
                                        int var30 = var6x % var33;
                                        byte var27x = var26x[var30];
                                        int var21 = var20 ^ var27x;
                                        byte var22 = (byte)var21;
                                        var15x[var18] = var22;
                                        byte[] var16x = par0;
                                        int var19 = var9;
                                        byte var23 = var16x[var19];
                                        byte[] var28x = f2119;
                                        int var31 = var9;
                                        byte[] var34 = f2119;
                                        int var35 = var34.length;
                                        int var32 = var31 % var35;
                                        byte var29x = var28x[var32];
                                        int var24x = var23 ^ var29x;
                                        byte var25x = (byte)var24x;
                                        var16x[var19] = var25x;
                                        var9++;
                                    }
                                }

                                private static byte[] m2149() {
                                    return new byte[]{
                                        36,
                                        116,
                                        113,
                                        1,
                                        89,
                                        75,
                                        87,
                                        54,
                                        46,
                                        16,
                                        84,
                                        121,
                                        1,
                                        49,
                                        118,
                                        9,
                                        35,
                                        40,
                                        42,
                                        15,
                                        82,
                                        20,
                                        55,
                                        69,
                                        85,
                                        69,
                                        78,
                                        101,
                                        13,
                                        88,
                                        64,
                                        93,
                                        78,
                                        44,
                                        63,
                                        13,
                                        29,
                                        53,
                                        123,
                                        44,
                                        90,
                                        6,
                                        58,
                                        47,
                                        84,
                                        85,
                                        6,
                                        24,
                                        59,
                                        126,
                                        86,
                                        63,
                                        98,
                                        18,
                                        75,
                                        36,
                                        24,
                                        46,
                                        4,
                                        93,
                                        63,
                                        114,
                                        96,
                                        58,
                                        106,
                                        71,
                                        92,
                                        96,
                                        60,
                                        6,
                                        20,
                                        121,
                                        96,
                                        127,
                                        67,
                                        89,
                                        109,
                                        37,
                                        20,
                                        33,
                                        112,
                                        97,
                                        39,
                                        86,
                                        89,
                                        102,
                                        105,
                                        59,
                                        87,
                                        37,
                                        124,
                                        51,
                                        22,
                                        84,
                                        42,
                                        45,
                                        7,
                                        14,
                                        89,
                                        39,
                                        46,
                                        23,
                                        117,
                                        107,
                                        67,
                                        100,
                                        122,
                                        119,
                                        36,
                                        118,
                                        56,
                                        17,
                                        37,
                                        82,
                                        10,
                                        112,
                                        42,
                                        22,
                                        77
                                    };
                                }

                                private static int m2150(int par0, int par1) {
                                    return par1 ^ par0;
                                }
                            };
                            ASCII_ALPHA_NUMERALS = var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -797152021) {
                                var39 = 655324452 ^ var39;
                                byte var9 = (byte)(1560344766 ^ var39);
                                C51[] var10 = new C51[var9];
                                byte var17 = (byte)(1560344761 ^ var39);
                                C51 var30 = LETTERS;
                                var10[var17] = var30;
                                byte var18 = (byte)(1560344760 ^ var39);
                                C51 var31 = DIGITS;
                                var10[var18] = var31;
                                byte var19 = (byte)(1560344763 ^ var39);
                                C51 var32 = ARABIC_NUMERALS;
                                var10[var19] = var32;
                                byte var20 = (byte)(1560344762 ^ var39);
                                C51 var33 = ASCII_LOWERCASE_LETTERS;
                                var10[var20] = var33;
                                byte var21 = (byte)(1560344765 ^ var39);
                                C51 var34 = ASCII_UPPERCASE_LETTERS;
                                var10[var21] = var34;
                                byte var22 = (byte)(1560344764 ^ var39);
                                C51 var35 = ASCII_LETTERS;
                                var10[var22] = var35;
                                byte var23 = (byte)(1560344767 ^ var39);
                                C51 var36 = ASCII_ALPHA_NUMERALS;
                                var10[var23] = var36;
                                return;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1018507387) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2113833999 ^ var39)) {
                    int var44 = 1879791594 ^ var39;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1186534875
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (200565971 ^ var39)) {
                        var44 = 224281029 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -797152021
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1083421678 ^ var39)) {
                            var44 = 334143964 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -402143798
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (132200965 ^ var39)) {
                                var44 = 876851640 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -617917101
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (181216287 ^ var39)) {
                                    var44 = 1010510784 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 876094185
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1287326577 ^ var39)) {
                                        var44 = 2043007829 ^ var39;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -876104208) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1933112022 ^ var39));

            int var10000 = 1250487652 ^ var39;
            throw new IOException("double");
        }
    }

    public static String nsryyktatc(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f2813;
            int var31 = var9;
            byte[] var34 = f2813;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m2824() {
        return new byte[]{
            1,
            122,
            62,
            109,
            112,
            11,
            45,
            10,
            22,
            88,
            124,
            18,
            122,
            83,
            24,
            20,
            68,
            55,
            42,
            87,
            60,
            25,
            17,
            67,
            126,
            60,
            12,
            89,
            14,
            25,
            69,
            97,
            1,
            105,
            16
        };
    }

    private static byte[] m2825() {
        return new byte[]{
            -55,
            -79,
            8,
            31,
            72,
            107,
            27,
            115,
            35,
            44,
            72,
            109,
            73,
            40,
            42,
            125,
            124,
            76,
            28,
            54,
            10,
            103,
            41,
            52,
            72,
            86,
            57,
            46,
            58,
            99,
            118,
            10
        };
    }

    private static byte[] m2826() {
        return new byte[]{
            -51,
            -75,
            9,
            28,
            66,
            108,
            25,
            121,
            39,
            33,
            78,
            107,
            77,
            60,
            42,
            117,
            112,
            87,
            27,
            55,
            14,
            108,
            38,
            33,
            76,
            75,
            56,
            40,
            63,
            122,
            119,
            20,
            54,
            6,
            34,
            121,
            78,
            75,
            92,
            20,
            57,
            73,
            61,
            99,
            106,
            26,
            38,
            25
        };
    }

    private static byte[] m2827() {
        return new byte[]{
            -51,
            -75,
            10,
            27,
            72,
            107,
            20,
            127,
            34,
            36,
            78,
            107,
            78,
            59,
            32,
            102,
            125,
            77,
            30,
            50,
            14,
            97,
            37,
            53,
            70,
            80,
            53,
            33,
            58,
            121,
            119,
            28,
            53,
            27,
            40,
            96,
            67,
            73,
            89,
            9,
            57,
            78
        };
    }

    private static byte[] m2828() {
        return new byte[]{
            -50,
            -78,
            11,
            20,
            73,
            106,
            20,
            124,
            47,
            36,
            77,
            108,
            79,
            52,
            33,
            106,
            125,
            77,
            19,
            53,
            13,
            107,
            36,
            41,
            71,
            77,
            53,
            45,
            55,
            127,
            116,
            19,
            52,
            14,
            41,
            127,
            67,
            78,
            84,
            17,
            58,
            78,
            63,
            107,
            97,
            28,
            43,
            28
        };
    }

    private static byte[] m2829() {
        return new byte[]{-50, -78, 13, 30, 73, 112, 27, 124, 35, 40, 77, 113, 73, 55};
    }

    private static byte[] m2830() {
        return new byte[]{
            -50,
            -77,
            7,
            21,
            69,
            108,
            27,
            126,
            37,
            38,
            77,
            109,
            67,
            53,
            45,
            108,
            114,
            69,
            25,
            52,
            13,
            123,
            40,
            63,
            75,
            90,
            58,
            61
        };
    }

    private static byte[] m2831() {
        return new byte[]{-53, -73, 9, 18, 69, 121, 21, 102, 32, 56, 78, 96, 73, 52, 47, 127};
    }

    private static int m2832(int par0, int par1) {
        return par1 ^ par0;
    }
}
