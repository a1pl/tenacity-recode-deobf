package dev.tenacity.utils.server.ban;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class HypixelBan {
    private static final SimpleDateFormat f2688;
    @Expose
    @SerializedName("reason")
    private final HypixelBan.Reason reason;
    @Expose
    @SerializedName("unbanDate")
    private final long unbanDate;
    private static int f2689;
    private transient int f2690;
    private static String[] f2691 = new String[15];

    public HypixelBan(HypixelBan.Reason par0, String par1) {
        super();
        int var121 = 1131133717 ^ 1364434875;
        
        
        var121 = m2761(var121, 1313334814);
        var121 = 492261294 ^ 554060339 ^ Integer.parseInt("1613678381");
        this.f2690 = 1606772769 ^ f2689;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                case 53990730:
                    var121 ^= 1157464048;
                case 361910365:
                    var121 = 1075463556 ^ var121;
                    HypixelBan var19 = this;
                    HypixelBan.Reason var4 = par0;
                    var19.reason = var4;
                    var121 = 1575358175 ^ var121;
                    String var20 = par1;
                    if (var20 == null) {
                        var121 = 485472825 ^ var121;
                        HypixelBan var21 = this;
                        long var62 = 0L;
                        var21.unbanDate = var62;
                        var121 = 712292468 ^ var121;
                        return;
                    }

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                            case 86442951:
                                var121 ^= 1535659325;
                            case 39532300:
                                long var22 = System.currentTimeMillis();
                                long var11 = var22;
                                var121 = 934561531 ^ var121;
                                long var24 = 0L;
                                long var13 = var24;
                                var121 = 1283385530 ^ var121;
                                String var26 = "(\\d+)\\s*([a-z]+)";
                                Pattern var27 = Pattern.compile(var26);
                                String var64 = par1;
                                String var65 = var64.toLowerCase();
                                Matcher var28 = var27.matcher(var65);
                                Matcher var15 = var28;
                                var121 = 1609250918 ^ var121;

                                label85:
                                while (true) {
                                    Matcher var29 = var15;
                                    boolean var30 = var29.find();
                                    if (!var30) {
                                        var121 = m2761(var121, 1714734048);
                                        HypixelBan var31 = this;
                                        long var66 = var11;
                                        long var7 = var13;
                                        long var68 = var66 + var7;
                                        var31.unbanDate = var68;
                                        var121 = 788929207 ^ var121;
                                        return;
                                    }

                                    var121 = 1090231417 ^ var121;
                                    Matcher var32 = var15;
                                    byte var70 = 1;
                                    String var33 = var32.group(var70);
                                    long var34 = Long.parseLong(var33);
                                    long var16 = var34;
                                    var121 = 1376305626 ^ var121;
                                    Matcher var36 = var15;
                                    byte var71 = 2;
                                    String var37 = var36.group(var71);
                                    String var18 = var37;
                                    var121 = 578577887 ^ var121;
                                    String var38 = var18;
                                    String var72 = "d";
                                    boolean var39 = var38.startsWith(var72);
                                    if (var39) {
                                        var121 = 414125663 ^ var121;
                                        long var40 = var13;
                                        long var5 = var16;
                                        long var9 = 24L;
                                        long var76 = var5 * var9;
                                        long var102 = 60L;
                                        long var78 = var76 * var102;
                                        long var104 = 60L;
                                        long var80 = var78 * var104;
                                        long var106 = 1000L;
                                        long var82 = var80 * var106;
                                        long var42 = var40 + var82;
                                        var13 = var42;

                                        label52:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                                                case 12490342:
                                                    var121 ^= 291201439;
                                                case 535649461:
                                                    break label52;
                                                case 748966846:
                                                default:
                                                    throw new RuntimeException();
                                                case 2121639118:
                                            }
                                        }
                                    } else {
                                        label71:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                                                case 713722:
                                                    var121 ^= 1653767524;
                                                    break label71;
                                                case 105064024:
                                                    break;
                                                case 1786802264:
                                                default:
                                                    throw new RuntimeException();
                                                case 1863864315:
                                                    break label71;
                                            }
                                        }

                                        String var44 = var18;
                                        String var73 = "h";
                                        boolean var45 = var44.startsWith(var73);
                                        if (var45) {
                                            var121 = 655253626 ^ var121;
                                            long var46 = var13;
                                            long var84 = var16;
                                            long var108 = 60L;
                                            long var86 = var84 * var108;
                                            long var110 = 60L;
                                            long var88 = var86 * var110;
                                            long var112 = 1000L;
                                            long var90 = var88 * var112;
                                            long var48 = var46 + var90;
                                            var13 = var48;
                                            var121 = m2761(var121, 1281913566);
                                        } else {
                                            var121 = 1842189237 ^ var121;
                                            String var50 = var18;
                                            String var74 = "m";
                                            boolean var51 = var50.startsWith(var74);
                                            if (var51) {
                                                var121 = 1569759726 ^ var121;
                                                long var52 = var13;
                                                long var92 = var16;
                                                long var114 = 60L;
                                                long var94 = var92 * var114;
                                                long var116 = 1000L;
                                                long var96 = var94 * var116;
                                                long var54 = var52 + var96;
                                                var13 = var54;
                                                var121 = m2761(var121, 1530601727);
                                            } else {
                                                var121 = m2761(var121, 1858408056);
                                                String var56 = var18;
                                                String var75 = "s";
                                                boolean var57 = var56.startsWith(var75);
                                                if (var57) {
                                                    var121 = 1137305234 ^ var121;
                                                    long var58 = var13;
                                                    long var98 = var16;
                                                    long var118 = 1000L;
                                                    long var100 = var98 * var118;
                                                    long var60 = var58 + var100;
                                                    var13 = var60;
                                                    var121 = 732391931 ^ var121;
                                                } else {
                                                    label63:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                                                            case 80320392:
                                                                var121 ^= 1752076137;
                                                            case 347649995:
                                                                break label63;
                                                            case 1391673069:
                                                                break;
                                                            case 1463418470:
                                                            default:
                                                                throw new RuntimeException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var121)) {
                                            case 52325986:
                                                var121 ^= 964384700;
                                                continue label85;
                                            case 77161076:
                                            default:
                                                throw new RuntimeException();
                                            case 120594416:
                                                continue label85;
                                            case 378228938:
                                        }
                                    }
                                }
                            case 768600543:
                                break;
                            case 1691229416:
                            default:
                                throw new RuntimeException();
                        }
                    }
                case 1067545758:
                default:
                    throw new RuntimeException();
                case 483627015:
            }
        }
    }

    public HypixelBan.Reason getReason() {
        int var5 = 1026025452 ^ 75040198 ^ 1433476735;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1635771051) {
            var5 = 500999434 ^ var5;
            HypixelBan var1 = this;
            return var1.reason;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1635771051) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (106683353 ^ var5)) {
                int var10000 = 1927927447 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1885680901
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2111671025 ^ var5)) {
                    var10000 = 784688910 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public long getUnbanDate() {
        int var5 = 1757274830 ^ 914622366 ^ 1433476735;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1514658168) {
            var5 = 1614043319 ^ var5;
            HypixelBan var1 = this;
            return var1.unbanDate;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1541741763) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (927178642 ^ var5)) {
                int var10000 = 267861267 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1514658168
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1430031423 ^ var5)) {
                    var10000 = 1560285878 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public String toString() {
        int var18 = 1662378696 ^ 318923225 ^ 1433476735;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 724888433) {
            var18 = 677742393 ^ var18;
            StringBuilder var1 = new StringBuilder();
            String var8 = ahxocklfss(m2758(), m2756(), var18);
            StringBuilder var2 = var1.append(var8);
            HypixelBan var9 = this;
            HypixelBan.Reason var10 = var9.getReason();
            StringBuilder var3 = var2.append(var10);
            String var11 = ahxocklfss(m2759(), m2756(), var18);
            StringBuilder var4 = var3.append(var11);
            HypixelBan var12 = this;
            long var13 = var12.getUnbanDate();
            StringBuilder var5 = var4.append(var13);
            String var15 = ahxocklfss(m2760(), m2756(), var18);
            StringBuilder var6 = var5.append(var15);
            return var6.toString();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 724888433) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1664095792 ^ var18)) {
                int var10000 = 816557139 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1746457272
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1484430935 ^ var18)) {
                    var10000 = 708722717 ^ var18;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f2691[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f2691[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f2691[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f2691[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f2691[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f2691[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f2691[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f2691[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f2691[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f2691[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f2691[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f2691[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f2691[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f2691[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f2691[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var7 = 2000579435 ^ 152888736 ^ Integer.parseInt("1613678381");
        int var4 = new Random(8827599109999554781L).nextInt();
        f2689 = 1106442336 ^ var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -261992656) {
            var7 = 1396530566 ^ var7;
            String var1 = ahxocklfss(m2757(), m2756(), var7);
            SimpleDateFormat var0 = new SimpleDateFormat(var1);
            f2688 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1770562306) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1336156050 ^ var7)) {
                    int var10000 = 211615580 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -261992656
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1613718367 ^ var7)) {
                        var10000 = 1560231433 ^ var7;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static String ahxocklfss(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2756() {
        return new byte[]{
            53,
            53,
            40,
            117,
            14,
            38,
            17,
            63,
            25,
            26,
            30,
            89,
            90,
            53,
            68,
            74,
            60,
            111,
            100,
            62,
            19,
            82,
            7,
            16,
            37,
            57,
            115,
            13,
            59
        };
    }

    private static byte[] m2757() {
        return new byte[]{
            -6,
            -8,
            17,
            4,
            62,
            55,
            35,
            106,
            40,
            15,
            47,
            75,
            99,
            72,
            116,
            91,
            14,
            54,
            85,
            43,
            34,
            64,
            62,
            72,
            21,
            40,
            65,
            81,
            10,
            32,
            4,
            58,
            76,
            72,
            22,
            0,
            13,
            91,
            43,
            11
        };
    }

    private static byte[] m2758() {
        return new byte[]{
            -7,
            -5,
            16,
            14,
            62,
            104,
            32,
            122,
            32,
            65,
            47,
            25,
            105,
            96,
            115,
            23,
            9,
            20,
            86,
            110,
            43,
            15,
            55,
            15,
            20,
            126,
            74,
            90,
            10,
            108,
            6,
            107,
            66,
            80,
            19,
            70,
            13,
            21
        };
    }

    private static byte[] m2759() {
        return new byte[]{
            -7, -5, 16, 106, 62, 49, 32, 127, 32, 70, 47, 3, 105, 100, 115, 21, 9, 18, 86, 110, 43, 21, 55, 66, 20, 49
        };
    }

    private static byte[] m2760() {
        return new byte[]{-7, -5, 16, 111};
    }

    private static int m2761(int par0, int par1) {
        return par1 ^ par0;
    }

    public enum Reason {
        @Expose
        @SerializedName("security_alert")
        SECURITY_ALERT,
        @Expose
        @SerializedName("security_alert_processed")
        SECURITY_ALERT_PROCCESSED,
        @Expose
        @SerializedName("cheating")
        CHEATING,
        @Expose
        @SerializedName("misc")
        MISC;

        private final String f673;

        public String getName() {
            int var5 = 1343729012 ^ 1004781864 ^ 944032393;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1652214102) {
                var5 = 138990428 ^ var5;
                HypixelBan.Reason var1 = this;
                return var1.f673;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -540824502) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2076978553 ^ var5)) {
                    int var10000 = 1006033445 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1652214102
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1400043957 ^ var5)) {
                        var10000 = 1152683245 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        Reason(String par2) {
        super(par0, par1);
            int var11 = 1462466991 ^ 176487850;
            
            String var5 = par0;
            int var6 = par1;
            
            var11 = 549470151 ^ var11;
            var11 = 1593573587 ^ 1399533384 ^ Integer.parseInt("1895339097");

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var11)) {
                    case 50857640:
                        var11 = 384605334 ^ var11;
                    case 912924307:
                        HypixelBan.Reason var7 = this;
                        String var8 = par2;
                        var7.f673 = var8;
                        return;
                    case 523799932:
                    default:
                        throw new RuntimeException();
                    case 1454176067:
                }
            }
        }

        // $VF: Failed to inline enum fields
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        static {
            int var28 = 117715078 ^ 1038638425 ^ Integer.parseInt("1895339097");
            var28 = 551177286 ^ var28;
            String var1 = cueyvioziv(m492(), m485(), var28);
            byte var2 = (byte)(1791931840 ^ var28);
            String var3 = cueyvioziv(m493(), m485(), var28);
            HypixelBan.Reason var0 = new HypixelBan.Reason(var3);
            SECURITY_ALERT = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1450552835) {
                var28 ^= 598445184;
                String var9 = cueyvioziv(m490(), m485(), var28);
                byte var16 = (byte)(1231370561 ^ var28);
                String var23 = cueyvioziv(m491(), m485(), var28);
                HypixelBan.Reason var4 = new HypixelBan.Reason(var23);
                SECURITY_ALERT_PROCCESSED = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1261029890) {
                    var28 ^= 1460362792;
                    String var10 = cueyvioziv(m486(), m485(), var28);
                    byte var17 = (byte)(510551914 ^ var28);
                    String var24 = cueyvioziv(m487(), m485(), var28);
                    HypixelBan.Reason var5 = new HypixelBan.Reason(var24);
                    CHEATING = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -210552000) {
                        var28 ^= 1710746962;
                        String var11 = cueyvioziv(m488(), m485(), var28);
                        byte var18 = (byte)(2073659961 ^ var28);
                        String var25 = cueyvioziv(m489(), m485(), var28);
                        HypixelBan.Reason var6 = new HypixelBan.Reason(var25);
                        MISC = var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -590589485) {
                            var28 = 2090410031 ^ var28;
                            byte var7 = (byte)(117484049 ^ var28);
                            HypixelBan.Reason[] var8 = new HypixelBan.Reason[var7];
                            byte var12 = (byte)(117484053 ^ var28);
                            HypixelBan.Reason var19 = SECURITY_ALERT;
                            var8[var12] = var19;
                            byte var13 = (byte)(117484052 ^ var28);
                            HypixelBan.Reason var20 = SECURITY_ALERT_PROCCESSED;
                            var8[var13] = var20;
                            byte var14 = (byte)(117484055 ^ var28);
                            HypixelBan.Reason var21 = CHEATING;
                            var8[var14] = var21;
                            byte var15 = (byte)(117484054 ^ var28);
                            HypixelBan.Reason var22 = MISC;
                            var8[var15] = var22;
                            return;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1450552835) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1279847550 ^ var28)) {
                    int var10000 = 2094952868 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1261029890
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (373483056 ^ var28)) {
                        var10000 = 259845717 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -590589485
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2035074274 ^ var28)) {
                            var10000 = 1030124937 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 939872424
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2001007324 ^ var28)) {
                                var10000 = 1368887668 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -210552000
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1951348810 ^ var28)) {
                                    var10000 = 1800197097 ^ var28;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }

        public static String cueyvioziv(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m485() {
            return new byte[]{
                44,
                79,
                81,
                55,
                79,
                117,
                41,
                14,
                97,
                87,
                55,
                59,
                80,
                21,
                60,
                73,
                66,
                5,
                71,
                98,
                50,
                106,
                112,
                24,
                86,
                46,
                36,
                118,
                120,
                100,
                93,
                20,
                98,
                76,
                3,
                87,
                98,
                83,
                125,
                79,
                28,
                106,
                13,
                125,
                125,
                89,
                66,
                72,
                16,
                70,
                62,
                24,
                87,
                10,
                100,
                37,
                45,
                51,
                22,
                31,
                28,
                103,
                68,
                89,
                37,
                103,
                118,
                29,
                102,
                10,
                119,
                24,
                31,
                38,
                63,
                32,
                113,
                26,
                98,
                49,
                29,
                39,
                91,
                3,
                119,
                40,
                113,
                2,
                19,
                2,
                105,
                22,
                3,
                93,
                115
            };
        }

        private static byte[] m486() {
            return new byte[]{-25, -127, 97, 65, 122, 12, 16, 122, 83, 35, 6, 95, 101, 105, 13, 62, 115, 112};
        }

        private static byte[] m487() {
            return new byte[]{-25, -127, 97, 65, 122, 44, 16, 90, 83, 3, 6, 127, 101, 73, 13, 30, 115, 80};
        }

        private static byte[] m488() {
            return new byte[]{-32, -128, 102, 73, 121, 9, 16, 100, 87, 38};
        }

        private static byte[] m489() {
            return new byte[]{
                -32,
                -128,
                102,
                73,
                121,
                41,
                16,
                68,
                87,
                6,
                5,
                110,
                103,
                74,
                10,
                16,
                123,
                93,
                113,
                62,
                0,
                63,
                71,
                68,
                96,
                110,
                29,
                60
            };
        }

        private static byte[] m490() {
            return new byte[]{
                -29,
                -126,
                98,
                85,
                124,
                7,
                25,
                120,
                87,
                50,
                6,
                91,
                99,
                109,
                15,
                42,
                114,
                105,
                113,
                13,
                3,
                25,
                67,
                101,
                101,
                92,
                20,
                17,
                78,
                0,
                108,
                121,
                81,
                45,
                48,
                50,
                82,
                41,
                75,
                60,
                45,
                27,
                62,
                9,
                78,
                61,
                114,
                46,
                38,
                51,
                15,
                110
            };
        }

        private static byte[] m491() {
            return new byte[]{
                -29,
                -126,
                98,
                85,
                124,
                39,
                25,
                88,
                87,
                18,
                6,
                123,
                99,
                77,
                15,
                10,
                114,
                73,
                113,
                114,
                3,
                57,
                67,
                69,
                101,
                124,
                20,
                49,
                78,
                32,
                108,
                6,
                81,
                85,
                48,
                16,
                82,
                20,
                75,
                16,
                45,
                59,
                62,
                41,
                78,
                29,
                114,
                14,
                38,
                19,
                15,
                78,
                100,
                18
            };
        }

        private static byte[] m492() {
            return new byte[]{
                -29,
                -121,
                104,
                85,
                118,
                3,
                24,
                117,
                85,
                50,
                6,
                94,
                105,
                109,
                5,
                46,
                115,
                100,
                115,
                13,
                3,
                28,
                73,
                101,
                111,
                88,
                21,
                28,
                76,
                0
            };
        }

        private static byte[] m493() {
            return new byte[]{
                -29,
                -121,
                104,
                85,
                118,
                35,
                24,
                85,
                85,
                18,
                6,
                126,
                105,
                77,
                5,
                14,
                115,
                68,
                115,
                114,
                3,
                60,
                73,
                69,
                111,
                120,
                21,
                60,
                76,
                32
            };
        }
    }
}
