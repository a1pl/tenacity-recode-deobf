package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C464 implements ListIterator<String>, Cloneable {
    private static final C464 f3015;
    private static final C464 f3016;
    private char[] f3017;
    private String[] f3018;
    private int f3019;
    private C278 f3020;
    private C278 f3021;
    private C278 f3022;
    private C278 f3023;
    private boolean f3024;
    private boolean f3025;
    private static int f3026;
    private transient int f3027;
    private static byte[] f3028;
    private static String[] f3029;

    private static C464 m3155() {
        int var5 = 1472678510 ^ 1424797748 ^ 2103123768;
        var5 = 158512353 ^ var5;
        C464 var0 = f3015;
        Object var1 = var0.clone();
        return (C464)var1;
    }

    public static C464 getCSVInstance() {
        int var3 = 459193799 ^ 1500358318 ^ 2103123768;
        var3 = 103865261 ^ var3;
        return m3155();
    }

    public static C464 getCSVInstance(String par0) {
        int var9 = 2136885412 ^ 921763948 ^ 2103123768;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1482506367) {
            var9 = 140795762 ^ var9;
            C464 var1 = m3155();
            C464 var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -461356015) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -461356015) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1315287391 ^ var9));

                int var13 = 929999025 ^ var9;
                throw new IOException("double");
            }

            var9 = 99161266 ^ var9;
            C464 var4 = var3;
            String var2 = par0;
            C464 var5 = var4.reset(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -876027519) {
                var9 = 434770115 ^ var9;
                return var3;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1482506367) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1079129200 ^ var9)) {
                int var10000 = 1546562228 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -876027519
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (982679912 ^ var9)) {
                    var10000 = 1918919807 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public static C464 getCSVInstance(char[] par0) {
        int var9 = 2130777252 ^ 854418965 ^ 2103123768;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2051314615) {
            var9 ^= 902650132;
            C464 var1 = m3155();
            C464 var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 735159528) {
                var9 = 1701153527 ^ var9;
                C464 var4 = var3;
                char[] var2 = par0;
                C464 var5 = var4.reset(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 16642899) {
                    var9 = 1106117197 ^ var9;
                    return var3;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 16642899) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (695908647 ^ var9));

                int var13 = 984732505 ^ var9;
                throw new RuntimeException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -2051314615) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1618576136 ^ var9)) {
                int var10000 = 1019994671 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 735159528
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1774650299 ^ var9)) {
                    var10000 = 1092508102 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    private static C464 m3156() {
        int var5 = 1811998392 ^ 1007020514 ^ 2103123768;
        var5 = 606379062 ^ var5;
        C464 var0 = f3016;
        Object var1 = var0.clone();
        return (C464)var1;
    }

    public static C464 getTSVInstance() {
        int var3 = 1341723901 ^ 369510944 ^ 2103123768;
        var3 = 1032233602 ^ var3;
        return m3156();
    }

    public static C464 getTSVInstance(String par0) {
        int var9 = 904814357 ^ 1995294921 ^ 2103123768;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -222017759) {
            var9 = 2004078586 ^ var9;
            C464 var1 = m3156();
            C464 var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1230649586) {
                var9 ^= 756219574;
                C464 var4 = var3;
                String var2 = par0;
                C464 var5 = var4.reset(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 567135555) {
                    var9 = 1567204360 ^ var9;
                    return var3;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1230649586) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (240959815 ^ var9)) {
                    int var12 = 852017289 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 567135555
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (796857255 ^ var9)) {
                        var12 = 660785100 ^ var9;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -222017759) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1987115714 ^ var9));

            int var10000 = 1758288580 ^ var9;
            throw new IOException("double");
        }
    }

    public static C464 getTSVInstance(char[] par0) {
        int var9 = 32171326 ^ 1666302855 ^ 2103123768;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -16659448) {
            var9 ^= 1535637560;
            C464 var1 = m3156();
            C464 var3 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 591269322) {
                var9 ^= 2001576380;
                C464 var4 = var3;
                char[] var2 = par0;
                C464 var5 = var4.reset(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1722613719) {
                    var9 = 1314347299 ^ var9;
                    return var3;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 591269322) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (226689540 ^ var9)) {
                int var10000 = 571674621 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1722613719
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (892182733 ^ var9)) {
                    var10000 = 1410462398 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -16659448
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2008653016 ^ var9)) {
                        var10000 = 1849384933 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public C464() {
        super();
        int var22 = 572944382 ^ 1291402212;
        
        
        var22 = m3171(var22, 614799655);
        var22 = 852738049 ^ 687339793 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                case 5029852:
                    var22 ^= 1839789700;
                case 1550583008:
                    var22 = 359303121 ^ var22;
                    C464 var3 = this;
                    C439 var2 = C439.INSTANCE;
                    C278 var10 = var2.splitMatcher();
                    var3.f3020 = var10;
                    var22 = 116638093 ^ var22;
                    C464 var4 = this;
                    C439 var11 = C439.INSTANCE;
                    C278 var12 = var11.noneMatcher();
                    var4.f3021 = var12;
                    var22 = 70662871 ^ var22;
                    C464 var5 = this;
                    C439 var13 = C439.INSTANCE;
                    C278 var14 = var13.noneMatcher();
                    var5.f3022 = var14;
                    var22 = 1296715142 ^ var22;
                    C464 var6 = this;
                    C439 var15 = C439.INSTANCE;
                    C278 var16 = var15.noneMatcher();
                    var6.f3023 = var16;
                    var22 = 1578963847 ^ var22;
                    C464 var7 = this;
                    boolean var17 = false;
                    var7.f3024 = var17;
                    var22 = 901629406 ^ var22;
                    C464 var8 = this;
                    boolean var18 = true;
                    var8.f3025 = var18;
                    var22 = 901412173 ^ var22;
                    C464 var9 = this;
                    Object var19 = null;
                    var9.f3017 = (char[])var19;
                    var22 = 1390490169 ^ var22;
                    return;
                case 1505344156:
                    break;
                case 1883054597:
                default:
                    throw new IOException();
            }
        }
    }

    public C464(String par0) {
        super();
        int var27 = 1320531571 ^ 602321973;
        
        
        var27 = m3171(var27, 1828587488);
        var27 = 1356678698 ^ 19806113 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var27 = 1053776089 ^ var27;
        var27 = 698744169 ^ var27;
        C464 var4 = this;
        C439 var3 = C439.INSTANCE;
        C278 var13 = var3.splitMatcher();
        var4.f3020 = var13;
        var27 = 835925157 ^ var27;
        C464 var5 = this;
        C439 var14 = C439.INSTANCE;
        C278 var15 = var14.noneMatcher();
        var5.f3021 = var15;
        var27 = 217928117 ^ var27;
        C464 var6 = this;
        C439 var16 = C439.INSTANCE;
        C278 var17 = var16.noneMatcher();
        var6.f3022 = var17;
        var27 = 571208751 ^ var27;
        C464 var7 = this;
        C439 var18 = C439.INSTANCE;
        C278 var19 = var18.noneMatcher();
        var7.f3023 = var19;
        var27 = 683462089 ^ var27;
        C464 var8 = this;
        boolean var20 = false;
        var8.f3024 = var20;
        var27 = 305690035 ^ var27;
        C464 var9 = this;
        boolean var21 = true;
        var9.f3025 = var21;
        var27 = 1872612808 ^ var27;
        String var10 = par0;
        if (var10 != null) {
            var27 = 624861816 ^ var27;
            C464 var12 = this;
            String var23 = par0;
            char[] var24 = var23.toCharArray();
            var12.f3017 = var24;
            var27 = 1799347763 ^ var27;
        } else {
            var27 = m3171(var27, 918083771);
            C464 var11 = this;
            Object var22 = null;
            var11.f3017 = (char[])var22;
            var27 = 2025432304 ^ var27;
        }
    }

    public C464(String par0, char par1) {
        super(par0);
        int var10 = 841575282 ^ 1356470885;
        
        String var4 = par0;
        
        var10 = 672516699 ^ var10;
        var10 = 1170508172 ^ 1601980141 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var10 = m3171(var10, 10912975);
        var10 = 872732455 ^ var10;
        C464 var5 = this;
        char var7 = par1;
        C464 var6 = var5.setDelimiterChar(var7);
        var10 = 447888597 ^ var10;
    }

    public C464(String par0, String par1) {
        super(par0);
        int var10 = 1264192865 ^ 1934940712;
        
        String var4 = par0;
        
        var10 = m3171(var10, 1835484605);
        var10 = 1693809804 ^ 1640143445 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 92068305:
                    var10 ^= 657680572;
                case 1693916343:
                    var10 = 309376933 ^ var10;
                    C464 var5 = this;
                    String var7 = par1;
                    C464 var6 = var5.setDelimiterString(var7);
                    var10 = 2091674084 ^ var10;
                    return;
                case 1411891065:
                default:
                    throw new IllegalAccessException();
                case 1956601528:
            }
        }
    }

    public C464(String par0, C278 par1) {
        super(par0);
        int var10 = 411152094 ^ 2068691570;
        
        String var4 = par0;
        
        var10 = 1689162513 ^ var10;
        var10 = 1057828852 ^ 1748098148 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var10 = 1714008132 ^ var10;
        var10 = 178678959 ^ var10;
        C464 var5 = this;
        C278 var7 = par1;
        C464 var6 = var5.setDelimiterMatcher(var7);
        var10 = 1182101543 ^ var10;
    }

    public C464(String par0, char par1, char par2) {
        super(par0, par1);
        int var12 = 1744314579 ^ 1623910593;
        
        String var5 = par0;
        char var6 = par1;
        
        var12 = m3171(var12, 1288995959);
        var12 = 1808567198 ^ 1886696406 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var12 = 2099101378 ^ var12;
        var12 = 2027298066 ^ var12;
        C464 var7 = this;
        char var9 = par2;
        C464 var8 = var7.setQuoteChar(var9);
        var12 = 1106317678 ^ var12;
    }

    public C464(String par0, C278 par1, C278 par2) {
        super(par0, par1);
        int var12 = 1575197038 ^ 1260638524;
        
        String var5 = par0;
        C278 var6 = par1;
        
        var12 = m3171(var12, 683430480);
        var12 = 195105437 ^ 1703115954 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var12 = 1877717682 ^ var12;
        var12 = 357846749 ^ var12;
        C464 var7 = this;
        C278 var9 = par2;
        C464 var8 = var7.setQuoteMatcher(var9);
        var12 = 14760163 ^ var12;
    }

    public C464(char[] par0) {
        super();
        int var28 = 2028246989 ^ 993723059;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                case 58815099:
                    var28 = 1776650894 ^ var28;
                case 1664455080:
                    var28 = 1684598626 ^ 504136895 ^ Integer.parseInt("1348367405");
                    this.f3027 = 429501749 ^ f3026;

                    label27:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                            case 30455771:
                                var28 ^= 1837586295;
                                break label27;
                            case 557572068:
                            default:
                                throw new IOException();
                            case 650137838:
                                break;
                            case 1671947189:
                                break label27;
                        }
                    }

                    var28 = 1607365316 ^ var28;
                    C464 var4 = this;
                    C439 var3 = C439.INSTANCE;
                    C278 var13 = var3.splitMatcher();
                    var4.f3020 = var13;
                    var28 = 176739039 ^ var28;
                    C464 var5 = this;
                    C439 var14 = C439.INSTANCE;
                    C278 var15 = var14.noneMatcher();
                    var5.f3021 = var15;
                    var28 = 814644395 ^ var28;
                    C464 var6 = this;
                    C439 var16 = C439.INSTANCE;
                    C278 var17 = var16.noneMatcher();
                    var6.f3022 = var17;
                    var28 = 382103502 ^ var28;
                    C464 var7 = this;
                    C439 var18 = C439.INSTANCE;
                    C278 var19 = var18.noneMatcher();
                    var7.f3023 = var19;
                    var28 = 1107080602 ^ var28;
                    C464 var8 = this;
                    boolean var20 = false;
                    var8.f3024 = var20;
                    var28 = 409133266 ^ var28;
                    C464 var9 = this;
                    boolean var21 = true;
                    var9.f3025 = var21;
                    var28 = 642586618 ^ var28;
                    char[] var10 = par0;
                    if (var10 == null) {
                        var28 = 149939260 ^ var28;
                        C464 var11 = this;
                        Object var22 = null;
                        var11.f3017 = (char[])var22;
                        var28 = m3171(var28, 825527189);
                    } else {
                        var28 = m3171(var28, 1468502704);
                        C464 var12 = this;
                        char[] var23 = par0;
                        Object var24 = var23.clone();
                        char[] var25 = (char[])var24;
                        var12.f3017 = var25;
                        var28 = 1851587865 ^ var28;
                    }

                    return;
                case 740371288:
                default:
                    throw new IOException();
                case 1144110051:
            }
        }
    }

    public C464(char[] par0, char par1) {
        super(par0);
        int var10 = 1725053036 ^ 1586262927;
        
        char[] var4 = par0;
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 221678425:
                    var10 = 974950101 ^ var10;
                case 943119276:
                    var10 = 372394623 ^ 1143929700 ^ Integer.parseInt("1348367405");
                    this.f3027 = 429501749 ^ f3026;
                    var10 = 603563167 ^ var10;
                    var10 = 524216699 ^ var10;
                    C464 var5 = this;
                    char var7 = par1;
                    C464 var6 = var5.setDelimiterChar(var7);
                    var10 = 11913001 ^ var10;
                    return;
                case 295291032:
                    break;
                case 1512514083:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public C464(char[] par0, String par1) {
        super(par0);
        int var10 = 1397542120 ^ 1217897424;
        
        char[] var4 = par0;
        
        var10 = 1329556980 ^ var10;
        var10 = 1557121634 ^ 1484110979 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 75075983:
                    var10 ^= 1850444379;
                case 583082104:
                    var10 = 396291875 ^ var10;
                    C464 var5 = this;
                    String var7 = par1;
                    C464 var6 = var5.setDelimiterString(var7);
                    var10 = 922891694 ^ var10;
                    return;
                case 995826238:
                default:
                    throw new IOException();
                case 2094329703:
            }
        }
    }

    public C464(char[] par0, C278 par1) {
        super(par0);
        int var10 = 2005231343 ^ 1852882500;
        
        char[] var4 = par0;
        
        var10 = 1837198555 ^ var10;
        var10 = 839763132 ^ 371655905 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                case 27421165:
                    var10 ^= 596731426;
                case 476049267:
                    var10 = 2126650390 ^ var10;
                    C464 var5 = this;
                    C278 var7 = par1;
                    C464 var6 = var5.setDelimiterMatcher(var7);
                    var10 = 583348502 ^ var10;
                    return;
                case 427477982:
                    break;
                case 1657327220:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public C464(char[] par0, char par1, char par2) {
        super(par0, par1);
        int var12 = 179836625 ^ 428229169;
        
        char[] var5 = par0;
        char var6 = par1;
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var12)) {
                case 88659788:
                    var12 = 1571024763 ^ var12;
                case 1139862470:
                    var12 = 332546300 ^ 219254602 ^ Integer.parseInt("1348367405");
                    this.f3027 = 429501749 ^ f3026;
                    var12 = 735428594 ^ var12;
                    var12 = 1158734248 ^ var12;
                    C464 var7 = this;
                    char var9 = par2;
                    C464 var8 = var7.setQuoteChar(var9);
                    var12 = 991695981 ^ var12;
                    return;
                case 831285501:
                default:
                    throw new RuntimeException();
                case 1927367423:
            }
        }
    }

    public C464(char[] par0, C278 par1, C278 par2) {
        super(par0, par1);
        int var12 = 1973066735 ^ 70963904;
        
        char[] var5 = par0;
        C278 var6 = par1;
        
        var12 = m3171(var12, 1203642914);
        var12 = 977974830 ^ 1544202510 ^ Integer.parseInt("1348367405");
        this.f3027 = 429501749 ^ f3026;
        var12 = 643135829 ^ var12;
        var12 = 848091024 ^ var12;
        C464 var7 = this;
        C278 var9 = par2;
        C464 var8 = var7.setQuoteMatcher(var9);
        var12 = 54103280 ^ var12;
    }

    public int size() {
        int var7 = 600944508 ^ 508405160 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -889862454) {
            var7 ^= 1873750891;
            C464 var1 = this;
            var1.m3157();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1215521391) {
                var7 = 1219924168 ^ var7;
                C464 var2 = this;
                String[] var3 = var2.f3018;
                return var3.length;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1215521391) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1473560118 ^ var7)) {
                int var10000 = 676625030 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -889862454
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1735699699 ^ var7)) {
                    var10000 = 1356672365 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    public String nextToken() {
        int var13 = 456011629 ^ 323572744 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1697532739) {
            var13 ^= 2145307288;
            C464 var1 = this;
            byte var3 = var1.hasNext();
            if (var3 == (326829040 ^ var13)) {
                var13 = 1262533367 ^ var13;
                return null;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1680334976) {
                var13 = 669878998 ^ var13;
                C464 var4 = this;
                String[] var5 = var4.f3018;
                C464 var2 = this;
                int var8 = var2.f3019;
                byte var10 = (byte)(882280743 ^ var13);
                int var9 = var8 + var10;
                var2.f3019 = var9;
                return var5[var8];
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1680334976) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (798302924 ^ var13)) {
                int var10000 = 1984274886 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1697532739
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (350398968 ^ var13)) {
                    var10000 = 183933721 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1042429894
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2062779009 ^ var13)) {
                        var10000 = 1864525103 ^ var13;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public String previousToken() {
        int var13 = 1028395513 ^ 17321367 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1002999014) {
            var13 ^= 1252870848;
            C464 var1 = this;
            byte var4 = var1.hasPrevious();
            if (var4 == (304850083 ^ var13)) {
                var13 = m3171(var13, 540844652);
                return null;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1856166632) {
                var13 = 2026200686 ^ var13;
                C464 var6 = this;
                String[] var7 = var6.f3018;
                C464 var2 = this;
                int var9 = var2.f3019;
                byte var3 = (byte)(1794046668 ^ var13);
                int var10 = var9 - var3;
                var2.f3019 = var10;
                return var7[var10];
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1866975623) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1474817770 ^ var13)) {
                int var10000 = 217601243 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1002999014
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1532993363 ^ var13)) {
                    var10000 = 1364279067 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1856166632
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1667268060 ^ var13)) {
                        var10000 = 1507654187 ^ var13;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public String[] getTokenArray() {
        int var8 = 597964106 ^ 248128155 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1298476770) {
            var8 ^= 810330995;
            C464 var1 = this;
            var1.m3157();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -822053509) {
                var8 = 482209468 ^ var8;
                C464 var2 = this;
                String[] var3 = var2.f3018;
                Object var4 = var3.clone();
                return (String[])var4;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 720306331) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1209358418 ^ var8)) {
                int var10000 = 929671241 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1298476770
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (220617395 ^ var8)) {
                    var10000 = 428892661 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -822053509
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (876285253 ^ var8)) {
                        var10000 = 1770863448 ^ var8;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public List<String> getTokenList() {
        int var15;
        label43: {
            var15 = 1999382159 ^ 2067151536 ^ 1690481165;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1187344787) {
                var15 = 1348465723 ^ var15;
                C464 var1 = this;
                var1.m3157();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1002778551) {
                    break label43;
                }

                var15 ^= 556247416;
                C464 var2 = this;
                String[] var10 = var2.f3018;
                int var11 = var10.length;
                ArrayList var4 = new ArrayList(var11);
                ArrayList var3 = var4;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -855139448) {
                    break label43;
                }

                var15 = 1032279358 ^ var15;
                ArrayList var5 = var3;
                C464 var8 = this;
                String[] var9 = var8.f3018;
                boolean var6 = Collections.addAll(var5, var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 557658745) {
                    var15 = 1847491571 ^ var15;
                    return var3;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1187344787) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (420550110 ^ var15)) {
                    int var10000 = 1271691531 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 557658745
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (128297008 ^ var15)) {
                        var10000 = 900658404 ^ var15;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -855139448) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (819941539 ^ var15)) {
                int var18 = 1475309488 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1002778551
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1889009235 ^ var15)) {
                    var18 = 203720982 ^ var15;
                    throw new IOException();
                }
            }
        }
    }

    public C464 reset() {
        int var8 = 888481565 ^ 1997019110 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 972822449) {
            var8 ^= 37894195;
            C464 var1 = this;
            byte var2 = (byte)(628996805 ^ var8);
            var1.f3019 = var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 737007145) {
                var8 ^= 2099655613;
                C464 var3 = this;
                Object var5 = null;
                var3.f3018 = (String[])var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1025750078) {
                    var8 = 628717562 ^ var8;
                    return this;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 737007145) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (271862397 ^ var8)) {
                int var10000 = 1530006590 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -384306157
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1316817865 ^ var8)) {
                    var10000 = 2003796606 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1025750078
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1970301511 ^ var8)) {
                        var10000 = 1069167591 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 972822449
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1658720717 ^ var8)) {
                            var10000 = 1518418185 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    public C464 reset(String par0) {
        int var13;
        label128: {
            var13 = 1043616760 ^ 1693712386 ^ 1690481165;
            label105:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -266924103) {
                var13 ^= 852144223;
                C464 var2 = this;
                C464 var4 = var2.reset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1715637568) {
                    break label128;
                }

                var13 ^= 454307575;
                String var5 = par0;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1092355336) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1516786832) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1042721496 ^ var13)) {
                                int var20 = 816053572 ^ var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1092355336
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (867792012 ^ var13)) {
                                    var20 = 1398233260 ^ var13;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    var13 ^= 1233145707;
                    C464 var8 = this;
                    String var9 = par0;
                    char[] var10 = var9.toCharArray();
                    var8.f3017 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -220102238) {
                        var13 = 1257162074 ^ var13;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 135966519) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var14) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                case -1516786832:
                                    var13 = m3171(var13, 1808186838);
                                    break;
                                case -1499925600:
                                    var13 = m3171(var13, 1806128844);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -73251389) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -73251389) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1016118478 ^ var13));

                                int var19 = 985333363 ^ var13;
                                throw new IllegalAccessException("double");
                            }

                            var13 = m3171(var13, 1741195956);
                            return this;
                        }
                    }
                    break label128;
                }

                label112:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                        case 238756116:
                            var13 ^= 1031723603;
                        case 290911490:
                            break label112;
                        case 917232666:
                        default:
                            break label105;
                        case 1811794238:
                    }
                }

                C464 var6 = this;
                Object var3 = null;
                var6.f3017 = (char[])var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1427449953) {
                    var13 = 840853248 ^ var13;
                    return this;
                }
                break label128;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -266924103) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (299914748 ^ var13));

            int var10000 = 1846297594 ^ var13;
            throw new RuntimeException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1499925600) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1765262606 ^ var13)) {
                int var22 = 341814389 ^ var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1715637568
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1201104782 ^ var13)) {
                    var22 = 943017861 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -220102238
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (464306041 ^ var13)) {
                        var22 = 953063657 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1427449953
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1297294546 ^ var13)) {
                            var22 = 1436519116 ^ var13;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public C464 reset(char[] par0) {
        int var14 = 1394957123 ^ 10876834 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1173293215) {
            var14 = 1570095166 ^ var14;
            C464 var2 = this;
            C464 var4 = var2.reset();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1455355539) {
                var14 ^= 612924410;
                char[] var5 = par0;
                if (var5 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1929193794) {
                        var14 = 1030875279 ^ var14;
                        C464 var6 = this;
                        char[] var3 = par0;
                        Object var9 = var3.clone();
                        char[] var10 = (char[])var9;
                        var6.f3017 = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1720554181) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1720554181) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (977083041 ^ var14)) {
                                    int var24 = 551205911 ^ var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -788842024
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (190245353 ^ var14)) {
                                        var24 = 1796179812 ^ var14;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var14 = m3171(var14, 957947392);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 264992804) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var15) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                case -788842024:
                                    var14 = 1793888959 ^ var14;
                                    break;
                                case 1371184442:
                                    var14 = m3171(var14, 985966115);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2019578845) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2019578845) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != (1711412177 ^ var14));

                                int var23 = 522600331 ^ var14;
                                throw new RuntimeException("double");
                            }

                            var14 = m3171(var14, 544351269);
                            return this;
                        }
                    }
                } else {
                    var14 = m3171(var14, 1479942525);
                    C464 var8 = this;
                    Object var11 = null;
                    var8.f3017 = (char[])var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1286856024) {
                        var14 = 1189631476 ^ var14;
                        return this;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1286856024) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1456507162 ^ var14)) {
                    int var26 = 1181732815 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1929193794
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (418419388 ^ var14)) {
                        var26 = 334766870 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1455355539
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (532425901 ^ var14)) {
                            var26 = 1418724898 ^ var14;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -2079421174) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (757784821 ^ var14)) {
                    int var10000 = 1747632546 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1173293215
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (750371115 ^ var14)) {
                        var10000 = 163767452 ^ var14;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    @Override
    public boolean hasNext() {
        int var10 = 1406332849 ^ 1426544711 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 280506331) {
            var10 = 1957400741 ^ var10;
            C464 var1 = this;
            var1.m3157();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1243305232) {
                label92: {
                    var10 = 1703663900 ^ var10;
                    C464 var3 = this;
                    int var4 = var3.f3019;
                    C464 var2 = this;
                    String[] var6 = var2.f3018;
                    int var7 = var6.length;
                    if (var4 < var7) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1715838445) {
                            break label92;
                        }

                        var10 ^= 1632291240;
                        byte var5 = (byte)(310216171 ^ var10);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1813237936) {
                            break label92;
                        }

                        var10 = 1083932751 ^ var10;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var10) != 10352649) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var11) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var10)) {
                                case -1758450390:
                                    var10 = m3171(var10, 65957812);
                                    break;
                                case 114488376:
                                    var10 = m3171(var10, 1372730518);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -2008854390) {
                            var10 = 1521533718 ^ var10;
                            return (boolean)var5;
                        }
                    } else {
                        var10 = m3171(var10, 1236663201);
                        byte var26 = (byte)(981645283 ^ var10);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -736772327) {
                            var10 = 825892580 ^ var10;
                            return (boolean)var26;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -2008854390) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1696587109 ^ var10)) {
                            int var23 = 1353925820 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1573210168
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1400557201 ^ var10)) {
                                var23 = 790948694 ^ var10;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -736772327
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (662113011 ^ var10)) {
                                    var23 = 1882092320 ^ var10;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1813237936) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (730558468 ^ var10)) {
                        int var21 = 1991449322 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1715838445
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (967823078 ^ var10)) {
                            var21 = 830768920 ^ var10;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -1758450390) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1364243360 ^ var10)) {
                        int var19 = 1745690738 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1243305232
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (503184886 ^ var10)) {
                            var19 = 991953284 ^ var10;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 114488376) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (573671241 ^ var10)) {
                    int var10000 = 1222698047 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 280506331
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (993540840 ^ var10)) {
                        var10000 = 887521929 ^ var10;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    public String next() {
        label50: {
            int var13 = 811533576 ^ 766855991 ^ 1690481165;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -918036077) {
                var13 ^= 430367614;
                C464 var1 = this;
                byte var2 = var1.hasNext();
                if (var2 != (1619926860 ^ var13)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 74512995) {
                        var13 = 1613627270 ^ var13;
                        C464 var4 = this;
                        String[] var5 = var4.f3018;
                        C464 var7 = this;
                        int var8 = var7.f3019;
                        byte var10 = (byte)(10739915 ^ var13);
                        int var9 = var8 + var10;
                        var7.f3019 = var9;
                        return var5[var8];
                    }
                } else {
                    label44:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var13)) {
                            case 86309466:
                            default:
                                break label44;
                            case 185809965:
                                var13 = 1957323012 ^ var13;
                            case 1177438444:
                                break label50;
                            case 1974560610:
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -918036077) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1884671945 ^ var13)) {
                    int var10000 = 1257458113 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1591479744
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1338980673 ^ var13)) {
                        var10000 = 1522895954 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 74512995
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (463303371 ^ var13)) {
                            var10000 = 930663654 ^ var13;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        NoSuchElementException var3 = new NoSuchElementException();
        throw var3;
    }

    @Override
    public int nextIndex() {
        int var5 = 1019271640 ^ 1712270385 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -261472479) {
            var5 = 247103484 ^ var5;
            C464 var1 = this;
            return var1.f3019;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2051424063) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (735036307 ^ var5)) {
                int var10000 = 1115712672 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -261472479
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1311536681 ^ var5)) {
                    var10000 = 1323954771 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    @Override
    public boolean hasPrevious() {
        int var7;
        label136: {
            label123: {
                label122: {
                    var7 = 262463265 ^ 951034925 ^ 1690481165;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1639036918) {
                        var7 = 60724330 ^ var7;
                        C464 var1 = this;
                        var1.m3157();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2101679270) {
                            break label122;
                        }

                        var7 = 1052141401 ^ var7;
                        C464 var2 = this;
                        int var3 = var2.f3019;
                        if (var3 <= (1860254258 ^ var7)) {
                            label113:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                                    case 114560545:
                                        var7 ^= 532221870;
                                    case 688815848:
                                        break label113;
                                    case 798819635:
                                    default:
                                        break label123;
                                    case 1748366342:
                                }
                            }

                            byte var20 = (byte)(1901606300 ^ var7);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1967018781) {
                                var7 = 1905411803 ^ var7;
                                return (boolean)var20;
                            }
                            break label136;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1997132179) {
                            var7 = 84574520 ^ var7;
                            byte var4 = (byte)(1810610955 ^ var7);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1599985747) {
                                var7 = m3171(var7, 479095110);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var7) != 123023382) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var8) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var7)) {
                                        case -1154575773:
                                            var7 = m3171(var7, 1107016452);
                                            break;
                                        case 1490723288:
                                            var7 = 1032142195 ^ var7;
                                            break;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1259124159) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                                            case 107387047:
                                            default:
                                                break label136;
                                            case 164814181:
                                                var7 = 911481359 ^ var7;
                                                return (boolean)var4;
                                            case 419905809:
                                                return (boolean)var4;
                                            case 797789863:
                                        }
                                    }
                                }
                                break label123;
                            }
                            break label122;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1997132179) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (979517326 ^ var7)) {
                            int var10000 = 94656531 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1639036918
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1771364988 ^ var7)) {
                                var10000 = 1122946331 ^ var7;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1490723288
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (430783902 ^ var7)) {
                                    var10000 = 2046769764 ^ var7;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 106142264) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (645275175 ^ var7)) {
                        int var17 = 1154692941 ^ var7;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2101679270
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (408518011 ^ var7)) {
                            var17 = 629921432 ^ var7;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1599985747
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1778495417 ^ var7)) {
                                var17 = 817187994 ^ var7;
                                throw new IOException();
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1259124159) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (1017446129 ^ var7));

            int var15 = 1496214329 ^ var7;
            throw new RuntimeException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1967018781) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != (347330721 ^ var7));

        int var16 = 2040283192 ^ var7;
        throw new IOException("double");
    }

    public String previous() {
        int var13 = 1239799035 ^ 845770470 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -93306752) {
            var13 = 750311311 ^ var13;
            C464 var1 = this;
            byte var4 = var1.hasPrevious();
            if (var4 == (871817119 ^ var13)) {
                var13 = m3171(var13, 235139708);
                NoSuchElementException var8 = new NoSuchElementException();
                throw var8;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1615397639) {
                var13 = 818700477 ^ var13;
                C464 var5 = this;
                String[] var6 = var5.f3018;
                C464 var2 = this;
                int var9 = var2.f3019;
                byte var3 = (byte)(54181667 ^ var13);
                int var10 = var9 - var3;
                var2.f3019 = var10;
                return var6[var10];
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1615397639) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (184037029 ^ var13));

            int var17 = 1510041070 ^ var13;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -93306752) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1911454314 ^ var13));

            int var10000 = 1589501672 ^ var13;
            throw new RuntimeException("double");
        }
    }

    @Override
    public int previousIndex() {
        int var7 = 304861757 ^ 1078720533 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1256931031) {
            var7 = 388360866 ^ var7;
            C464 var1 = this;
            int var3 = var1.f3019;
            byte var2 = (byte)(562524806 ^ var7);
            return var3 - var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1256931031) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (53905074 ^ var7)) {
                int var10000 = 1689518252 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 205231161
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (308114345 ^ var7)) {
                    var10000 = 634998444 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public void remove() {
        int var5 = 1758640732 ^ 404898525 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1584245664) {
            var5 = 1059741790 ^ var5;
            String var2 = altvfsjhmz(m3163(), var5);
            UnsupportedOperationException var1 = new UnsupportedOperationException(var2);
            throw var1;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1489065617) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2133995711 ^ var5)) {
                int var10000 = 92786149 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1584245664
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (318503252 ^ var5)) {
                    var10000 = 999393676 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public void set(String par0) {
        int var6 = 13979504 ^ 2055995675 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -186653904) {
            var6 = 1421072222 ^ var6;
            String var3 = altvfsjhmz(m3164(), var6);
            UnsupportedOperationException var2 = new UnsupportedOperationException(var3);
            throw var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -186653904) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1929404711 ^ var6)) {
                int var10000 = 1766664023 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1363237314
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1511765399 ^ var6)) {
                    var10000 = 1970012731 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void add(String par0) {
        int var6 = 1192342375 ^ 1975852572 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1330578510) {
            var6 = 1570766023 ^ var6;
            String var3 = altvfsjhmz(m3165(), var6);
            UnsupportedOperationException var2 = new UnsupportedOperationException(var3);
            throw var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1548688776) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (2128580960 ^ var6)) {
                int var10000 = 1938300259 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1330578510
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (573734661 ^ var6)) {
                    var10000 = 410408056 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    private void m3157() {
        int var37;
        label140: {
            label139: {
                var37 = 1023904071 ^ 521543940 ^ 1690481165;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 915985010) {
                    var37 = 566986532 ^ var37;
                    C464 var1 = this;
                    String[] var6 = var1.f3018;
                    if (var6 != null) {
                        var37 = m3171(var37, 283999793);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 952429395) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 952429395) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (1097050364 ^ var37));

                        int var54 = 1813666125 ^ var37;
                        throw new IOException("double");
                    }

                    var37 = 1331143349 ^ var37;
                    C464 var7 = this;
                    char[] var8 = var7.f3017;
                    if (var8 != null) {
                        var37 = 701124321 ^ var37;
                        C464 var9 = this;
                        C464 var2 = this;
                        char[] var15 = var2.f3017;
                        byte var3 = (byte)(25522494 ^ var37);
                        C464 var4 = this;
                        char[] var28 = var4.f3017;
                        int var29 = var28.length;
                        List var10 = var9.tokenize(var15, var3, var29);
                        List var5 = var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 204179952) {
                            var37 = 250842734 ^ var37;
                            C464 var11 = this;
                            List var16 = var5;
                            byte var23 = (byte)(259456848 ^ var37);
                            String[] var24 = new String[var23];
                            Object[] var17 = var16.toArray(var24);
                            String[] var18 = (String[])var17;
                            var11.f3018 = var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2075654784) {
                                var37 = 2021858315 ^ var37;
                                return;
                            }
                            break label140;
                        }
                        break label139;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1115291385) {
                        break label140;
                    }

                    var37 = 510148361 ^ var37;
                    C464 var12 = this;
                    Object var19 = null;
                    byte var25 = (byte)(908525782 ^ var37);
                    byte var30 = (byte)(908525782 ^ var37);
                    List var13 = var12.tokenize((char[])var19, var25, var30);
                    List var31 = var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1321728335) {
                        var37 = 485224254 ^ var37;
                        C464 var14 = this;
                        List var20 = var31;
                        byte var26 = (byte)(718073832 ^ var37);
                        String[] var27 = new String[var26];
                        Object[] var21 = var20.toArray(var27);
                        String[] var22 = (String[])var21;
                        var14.f3018 = var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1449623361) {
                            var37 = 387748109 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -293341399) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -293341399) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (751793451 ^ var37));

                                int var47 = 396448278 ^ var37;
                                throw new IllegalAccessException("double");
                            }

                            var37 = m3171(var37, 472737356);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 31096378) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var35) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                    case 266913097:
                                        var37 = 412869230 ^ var37;
                                        break;
                                    case 1220126930:
                                        var37 = 1886506973 ^ var37;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -885533127) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -885533127) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (1830245827 ^ var37));

                                    int var46 = 1763191139 ^ var37;
                                    throw new IOException("double");
                                }

                                var37 = m3171(var37, 1318263196);
                                return;
                            }
                        }
                        break label139;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1321728335) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (463802618 ^ var37)) {
                        int var10000 = 1545010341 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 915985010
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1119563653 ^ var37)) {
                            var10000 = 2099318112 ^ var37;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 204179952) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1115453337 ^ var37)) {
                    int var48 = 1546751110 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1449623361
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1248327710 ^ var37)) {
                        var48 = 110353963 ^ var37;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1220126930) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1159693528 ^ var37)) {
                int var50 = 1613166200 ^ var37;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2075654784
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1252573627 ^ var37)) {
                    var50 = 773147454 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1079043365
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1366308564 ^ var37)) {
                        var50 = 1198622741 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1115291385
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (416320078 ^ var37)) {
                            var50 = 485672208 ^ var37;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    protected List<String> tokenize(char[] par0, int par1, int par2) {
        int var31;
        label253: {
            label246: {
                label222: {
                    var31 = 916466427 ^ 1173077409 ^ 1690481165;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1136055624) {
                        var31 = 1514058461 ^ var31;
                        char[] var4 = par0;
                        if (var4 == null) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                    case 110360620:
                                        var31 = 331580923 ^ var31;
                                        return Collections.emptyList();
                                    case 905697567:
                                        return Collections.emptyList();
                                    case 1508276624:
                                    default:
                                        break label222;
                                    case 1980869042:
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1841085522) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 225692480) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1568105979 ^ var31)) {
                                    int var54 = 1034122938 ^ var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1841085522
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (197558957 ^ var31)) {
                                        var54 = 455337260 ^ var31;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        var31 = 239414495 ^ var31;
                        int var12 = par2;
                        if (var12 == (1139981141 ^ var31)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 529914538) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 529914538) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (46236690 ^ var31));

                                int var53 = 1187695075 ^ var31;
                                throw new IOException("double");
                            }

                            var31 = 495364388 ^ var31;
                            return Collections.emptyList();
                        }

                        var31 = m3171(var31, 239250298);
                        C13 var13 = new C13();
                        C13 var9 = var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1837138298) {
                            break label246;
                        }

                        var31 ^= 1910161051;
                        ArrayList var14 = new ArrayList();
                        ArrayList var10 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -480938591) {
                            break label246;
                        }

                        var31 = 918958364 ^ var31;
                        int var15 = par1;
                        int var11 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1432681792) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -207580278) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (586446789 ^ var31)) {
                                    int var47 = 524946488 ^ var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1432681792
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (941694531 ^ var31)) {
                                        var47 = 979457773 ^ var31;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1617464129
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (649713057 ^ var31)) {
                                            var47 = 1932199712 ^ var31;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }

                        var31 = 136556529 ^ var31;

                        label219:
                        while (true) {
                            int var16 = var11;
                            if (var16 < (42938457 ^ var31)) {
                                var31 = 477233492 ^ var31;
                                return var10;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 343507656) {
                                break label253;
                            }

                            var31 = 1845641485 ^ var31;
                            int var17 = var11;
                            int var24 = par2;
                            if (var17 >= var24) {
                                var31 = 1919959129 ^ var31;
                                return var10;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1684769443) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1684769443) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1902070717 ^ var31));

                                int var44 = 1379596390 ^ var31;
                                throw new RuntimeException("double");
                            }

                            var31 = 1125207739 ^ var31;
                            C464 var18 = this;
                            char[] var25 = par0;
                            int var5 = var11;
                            int var6 = par2;
                            C13 var7 = var9;
                            ArrayList var8 = var10;
                            int var19 = var18.m3159(var25, var5, var6, var7, var8);
                            var11 = var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 2095185785) {
                                break label222;
                            }

                            var31 = 959729753 ^ var31;
                            int var20 = var11;
                            int var26 = par2;
                            if (var20 >= var26) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1253868112) {
                                    break label253;
                                }

                                var31 ^= 415966356;
                                C464 var21 = this;
                                ArrayList var27 = var10;
                                String var28 = altvfsjhmz(m3166(), var31);
                                var21.m3158(var27, var28);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1931106576) {
                                    break;
                                }

                                var31 = m3171(var31, 577657418);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var31) != 89750964) {
                                        throw null;
                                    }

                                    throw new RuntimeException();
                                } catch (RuntimeException var32) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var31)) {
                                        case 225692480:
                                            var31 = m3171(var31, 1664110218);
                                            break;
                                        case 1617464129:
                                            var31 = m3171(var31, 1318266506);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 351387411) {
                                        break label246;
                                    }

                                    var31 = 1611728827 ^ var31;
                                }
                            } else {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                        case 199642840:
                                            var31 ^= 338124783;
                                        case 800292867:
                                            continue label219;
                                        case 895313522:
                                        default:
                                            break label219;
                                        case 2086002206:
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1136055624) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1614906872 ^ var31)) {
                            int var10000 = 514000088 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1931106576
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (271262481 ^ var31)) {
                                var10000 = 986436444 ^ var31;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 2095185785) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (2096148898 ^ var31));

                int var56 = 82837756 ^ var31;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1837138298) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1629131669 ^ var31)) {
                    int var50 = 1222194683 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 351387411
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1491003651 ^ var31)) {
                        var50 = 333486553 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -480938591
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (675156196 ^ var31)) {
                            var50 = 1385218441 ^ var31;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 343507656) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (824864652 ^ var31)) {
                int var45 = 1006179590 ^ var31;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1253868112
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (770469 ^ var31)) {
                    var45 = 704706125 ^ var31;
                    throw new IOException("double");
                }
            }
        }
    }

    private void m3158(List<String> par0, String par1) {
        int var16;
        label116: {
            var16 = 344867077 ^ 578382452 ^ 1690481165;
            label85:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1850946590) {
                label112: {
                    var16 ^= 797099126;
                    String var3 = par1;
                    if (var3 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -306517933) {
                            break label85;
                        }

                        var16 ^= 783220246;
                        String var5 = par1;
                        int var6 = var5.length();
                        if (var6 != (1394189084 ^ var16)) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                    case 16908063:
                                        var16 ^= 1358863874;
                                        break label112;
                                    case 342102293:
                                        break;
                                    case 517849809:
                                    default:
                                        break label85;
                                    case 1085458585:
                                        break label112;
                                }
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -1731389214) {
                            break label116;
                        }

                        var16 ^= 918199209;
                    } else {
                        var16 = m3171(var16, 403989951);
                    }

                    C464 var7 = this;
                    byte var8 = var7.isIgnoreEmptyTokens();
                    if (var8 != (1705195701 ^ var16)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 756663723) {
                            var16 = 262611262 ^ var16;
                            return;
                        }
                        break label85;
                    }

                    var16 = m3171(var16, 14636543);
                    C464 var9 = this;
                    byte var10 = var9.isEmptyTokenAsNull();
                    if (var10 != (1702653258 ^ var16)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 736324179) {
                            break label85;
                        }

                        var16 ^= 1332866010;
                        Object var11 = null;
                        par1 = (String)var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1349268609) {
                            break label116;
                        }

                        var16 ^= 703249294;
                    } else {
                        label92:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                                case 77690563:
                                    var16 ^= 1721454676;
                                case 755554917:
                                    break label92;
                                case 795179738:
                                default:
                                    break label116;
                                case 1586805769:
                            }
                        }
                    }
                }

                List var12 = par0;
                String var4 = par1;
                boolean var13 = var12.add(var4);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 523888880) {
                    var16 = 1524263953 ^ var16;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 523888880) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (197054114 ^ var16)) {
                    int var21 = 355700870 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1850946590
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1764746915 ^ var16)) {
                        var21 = 976143137 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -306517933
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1987251744 ^ var16)) {
                            var21 = 1238216347 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 736324179
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (986236832 ^ var16)) {
                                var21 = 937965744 ^ var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -907376518
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (485182698 ^ var16)) {
                                    var21 = 177709676 ^ var16;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 756663723
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (641649494 ^ var16)) {
                                        var21 = 2083765029 ^ var16;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1344326747) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1101454421 ^ var16)) {
                int var10000 = 132333187 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1731389214
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (973773317 ^ var16)) {
                    var10000 = 1412431141 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1349268609
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1111857482 ^ var16)) {
                        var10000 = 1975293413 ^ var16;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    private int m3159(char[] par0, int par1, int par2, C13 par3, List<String> par4) {
        int var97;
        label343: {
            label342: {
                label341: {
                    label340: {
                        label352: {
                            var97 = 1658839923 ^ 1884596693 ^ 1690481165;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1303394981) {
                                var97 = 515846069 ^ var97;

                                while (true) {
                                    int var6 = par1;
                                    int var7 = par2;
                                    if (var6 < var7) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1203157235) {
                                            break label340;
                                        }

                                        var97 = 426805964 ^ var97;
                                        C464 var16 = this;
                                        C278 var17 = var16.getIgnoredMatcher();
                                        char[] var47 = par0;
                                        int var8 = par1;
                                        int var9 = par1;
                                        int var10 = par2;
                                        int var18 = var17.isMatch(var47, var8, var9, var10);
                                        C464 var48 = this;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1942819181) {
                                            break label342;
                                        }

                                        var97 ^= 599144201;
                                        C278 var49 = var48.getTrimmerMatcher();
                                        char[] var62 = par0;
                                        int var72 = par1;
                                        int var80 = par1;
                                        int var11 = par2;
                                        int var50 = var49.isMatch(var62, var72, var80, var11);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1853663526) {
                                            break label342;
                                        }

                                        var97 ^= 1962706768;
                                        int var19 = Math.max(var18, var50);
                                        int var14 = var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 912747609) {
                                            break label342;
                                        }

                                        var97 = 1959538818 ^ var97;
                                        int var20 = var14;
                                        if (var20 != (1375788297 ^ var97)) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1878595510) {
                                                break label352;
                                            }

                                            var97 ^= 1958594331;
                                            C464 var21 = this;
                                            C278 var22 = var21.getDelimiterMatcher();
                                            char[] var51 = par0;
                                            int var63 = par1;
                                            int var73 = par1;
                                            int var81 = par2;
                                            int var23 = var22.isMatch(var51, var63, var73, var81);
                                            if (var23 <= (649927186 ^ var97)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 904450193) {
                                                    break label340;
                                                }

                                                var97 ^= 279954676;
                                                C464 var24 = this;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1332283599) {
                                                    break label343;
                                                }

                                                var97 = 2120918838 ^ var97;
                                                C278 var25 = var24.getQuoteMatcher();
                                                char[] var52 = par0;
                                                int var64 = par1;
                                                int var74 = par1;
                                                int var82 = par2;
                                                int var26 = var25.isMatch(var52, var64, var74, var82);
                                                if (var26 <= (1215855056 ^ var97)) {
                                                    var97 = m3171(var97, 314492966);
                                                    int var27 = par1;
                                                    int var53 = var14;
                                                    int var28 = var27 + var53;
                                                    par1 = var28;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -701132878) {
                                                        break;
                                                    }

                                                    var97 = 800991620 ^ var97;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1413168237) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1413168237
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                != (610825544 ^ var97)
                                                        );

                                                        int var108 = 1100640610 ^ var97;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var97 = m3171(var97, 108006030);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97) != 249622464) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var96) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                            case -1740335133:
                                                                var97 = m3171(var97, 518466475);
                                                                break;
                                                            case 746023643:
                                                                var97 = m3171(var97, 140596236);
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1870514875) {
                                                            break label352;
                                                        }

                                                        var97 ^= 85552713;
                                                        continue;
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1136905858) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1136905858) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (163192113 ^ var97)
                                                    );

                                                    int var107 = 1104740361 ^ var97;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var97 = 1957422645 ^ var97;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -425918679) {
                                                    break label352;
                                                }

                                                label328:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                        case 98187544:
                                                            var97 ^= 1310314705;
                                                        case 345373018:
                                                            break label328;
                                                        case 1324372175:
                                                            break;
                                                        case 1408898909:
                                                        default:
                                                            break label343;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var97) != 241667006) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var95) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var97)) {
                                                        case -1772979805:
                                                            var97 ^= 2010593660;
                                                            break;
                                                        case 1610026497:
                                                            var97 ^= 786667400;
                                                            break;
                                                        default:
                                                            throw new IOException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 686535232) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 686535232
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                != (545109256 ^ var97)
                                                        );

                                                        int var10000 = 819328977 ^ var97;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }

                                                label321:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                        case 80452606:
                                                            var97 ^= 1801566967;
                                                        case 632130824:
                                                            break label321;
                                                        case 1311838372:
                                                            break;
                                                        case 1876266843:
                                                        default:
                                                            break label341;
                                                    }
                                                }
                                            } else {
                                                var97 = m3171(var97, 1220662957);
                                            }
                                        } else {
                                            label294:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var97)) {
                                                    case 249691713:
                                                        var97 ^= 1014763958;
                                                    case 331615984:
                                                        break label294;
                                                    case 879004378:
                                                        break;
                                                    case 1320915621:
                                                    default:
                                                        break label340;
                                                }
                                            }
                                        }
                                    } else {
                                        var97 = m3171(var97, 109714337);
                                    }

                                    int var29 = par1;
                                    int var54 = par2;
                                    if (var29 >= var54) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1944479227) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1944479227) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (2141564163 ^ var97));

                                            int var112 = 878487433 ^ var97;
                                            throw new IllegalAccessException("double");
                                        }

                                        var97 ^= 1536614786;
                                        C464 var45 = this;
                                        List var61 = par4;
                                        String var71 = altvfsjhmz(m3167(), var97);
                                        var45.m3158(var61, var71);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1353618967) {
                                            var97 = 934784448 ^ var97;
                                            return (byte)(-39682302 ^ var97);
                                        }
                                    } else {
                                        var97 = m3171(var97, 383849972);
                                        C464 var30 = this;
                                        C278 var31 = var30.getDelimiterMatcher();
                                        char[] var55 = par0;
                                        int var65 = par1;
                                        int var75 = par1;
                                        int var83 = par2;
                                        int var32 = var31.isMatch(var55, var65, var75, var83);
                                        int var91 = var32;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -990983589) {
                                            var97 = 465619427 ^ var97;
                                            int var33 = var91;
                                            if (var33 > (1667043496 ^ var97)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 451446083) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 451446083) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (657886120 ^ var97)
                                                    );

                                                    int var133 = 952843652 ^ var97;
                                                    throw new RuntimeException("double");
                                                }

                                                var97 = 260763919 ^ var97;
                                                C464 var42 = this;
                                                List var59 = par4;
                                                String var70 = altvfsjhmz(m3168(), var97);
                                                var42.m3158(var59, var70);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1723796795) {
                                                    var97 = 695004806 ^ var97;
                                                    int var43 = par1;
                                                    int var60 = var91;
                                                    return var43 + var60;
                                                }
                                                break label342;
                                            }

                                            var97 = m3171(var97, 1278203679);
                                            C464 var34 = this;
                                            C278 var35 = var34.getQuoteMatcher();
                                            char[] var56 = par0;
                                            int var66 = par1;
                                            int var76 = par1;
                                            int var84 = par2;
                                            int var36 = var35.isMatch(var56, var66, var76, var84);
                                            int var15 = var36;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 2073443769) {
                                                var97 ^= 449060181;
                                                int var37 = var15;
                                                if (var37 <= (901176034 ^ var97)) {
                                                    var97 = 516906929 ^ var97;
                                                    C464 var38 = this;
                                                    char[] var57 = par0;
                                                    int var67 = par1;
                                                    int var77 = par2;
                                                    C13 var85 = par3;
                                                    List var87 = par4;
                                                    byte var12 = (byte)(729384275 ^ var97);
                                                    byte var13 = (byte)(729384275 ^ var97);
                                                    return var38.m3160(var57, var67, var77, var85, var87, var12, var13);
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1380526319) {
                                                    var97 = 1063217011 ^ var97;
                                                    C464 var40 = this;
                                                    char[] var58 = par0;
                                                    int var68 = par1;
                                                    int var78 = var15;
                                                    int var69 = var68 + var78;
                                                    int var79 = par2;
                                                    C13 var86 = par3;
                                                    List var88 = par4;
                                                    int var89 = par1;
                                                    int var90 = var15;
                                                    return var40.m3160(var58, var69, var79, var86, var88, var89, var90);
                                                }
                                                break label341;
                                            }
                                            break label340;
                                        }
                                    }
                                    break label352;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -701132878) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1191513565 ^ var97)) {
                                    int var109 = 2060590313 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1303394981
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (464380799 ^ var97)) {
                                        var109 = 292031766 ^ var97;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 746023643) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (341288833 ^ var97)) {
                                int var113 = 1152791839 ^ var97;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -425918679
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1812062488 ^ var97)) {
                                    var113 = 1726968684 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1740335133
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1316818110 ^ var97)) {
                                        var113 = 578398448 ^ var97;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1353618967
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (2047539621 ^ var97)) {
                                            var113 = 186554196 ^ var97;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1610026497
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (504617061 ^ var97)) {
                                                var113 = 465729951 ^ var97;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1870514875
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1319358919 ^ var97)
                                                    )
                                                 {
                                                    var113 = 1494285421 ^ var97;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -990983589
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                            == (1578915812 ^ var97)) {
                                                        var113 = 76238378 ^ var97;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1878595510
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97)
                                                                == (500264447 ^ var97)) {
                                                            var113 = 699812202 ^ var97;
                                                            throw new IOException();
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 1203157235) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (22642191 ^ var97)) {
                            int var121 = 509754624 ^ var97;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 904450193
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1858967934 ^ var97)) {
                                var121 = 985505272 ^ var97;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1772979805
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1834187020 ^ var97)) {
                                    var121 = 900907516 ^ var97;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 2073443769
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (2053504278 ^ var97)) {
                                        var121 = 1718986688 ^ var97;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != 317458408) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (710119590 ^ var97)) {
                        int var125 = 1106053061 ^ var97;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 769161482
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1980878959 ^ var97)) {
                            var125 = 115580278 ^ var97;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1380526319
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (657756693 ^ var97)) {
                                var125 = 1211597261 ^ var97;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1942819181) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1205387600 ^ var97)) {
                    int var128 = 462519571 ^ var97;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1464724616
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (2087891704 ^ var97)) {
                        var128 = 1281326557 ^ var97;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 1723796795
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (819220783 ^ var97)) {
                            var128 = 1528715212 ^ var97;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == -1853663526
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (807836097 ^ var97)) {
                                var128 = 1255123880 ^ var97;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == 912747609
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) == (1134004734 ^ var97)) {
                                    var128 = 545841127 ^ var97;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != -1332283599) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var97) != (118047894 ^ var97));

        int var111 = 735400542 ^ var97;
        throw new IllegalAccessException("double");
    }

    private int m3160(char[] par0, int par1, int par2, C13 par3, List<String> par4, int par5, int par6) {
        int var142;
        label799: {
            label798: {
                label797: {
                    label796: {
                        label795: {
                            label794: {
                                label793: {
                                    label792: {
                                        label791: {
                                            label790: {
                                                label789: {
                                                    label788: {
                                                        label787: {
                                                            label860: {
                                                                label785: {
                                                                    label784: {
                                                                        label825: {
                                                                            var142 = 1105185768
                                                                                ^ 1164187470
                                                                                ^ 1690481165;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var142
                                                                                )
                                                                                == 63665499) {
                                                                                var142 = 345652062 ^ var142;
                                                                                C13 var8 = par3;
                                                                                C13 var20 = var8.clear();
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    != -1491423317) {
                                                                                    break label825;
                                                                                }

                                                                                var142 = 652033761 ^ var142;
                                                                                int var21 = par1;
                                                                                int var14 = var21;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    != -1846323038) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != -1846323038
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            == (2136004594 ^ var142)) {
                                                                                            int var207 = 1386602375
                                                                                                ^ var142;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    == 515088393
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    == (
                                                                                                        18117928
                                                                                                            ^ var142
                                                                                                    )) {
                                                                                                var207 = 528933608
                                                                                                    ^ var142;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == 1510758155
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == (
                                                                                                            1038937427
                                                                                                                ^ var142
                                                                                                        )) {
                                                                                                    var207 = 997733012
                                                                                                        ^ var142;
                                                                                                    throw new IOException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var142 = 2021080469 ^ var142;
                                                                                int var22 = par6;
                                                                                byte var23;
                                                                                if (var22 > (709449345 ^ var142)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != 1380627465) {
                                                                                        break label798;
                                                                                    }

                                                                                    var142 = 885996951 ^ var142;
                                                                                    var23 = (byte)(512125719 ^ var142);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != -197961552) {
                                                                                        break label793;
                                                                                    }

                                                                                    label777:
                                                                                    while (true) {
                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var142
                                                                                        )) {
                                                                                            case 186937852:
                                                                                                var142 ^= 1652698949;
                                                                                            case 498619610:
                                                                                                break label777;
                                                                                            case 1599071261:
                                                                                            default:
                                                                                                break label792;
                                                                                            case 1809335593:
                                                                                        }
                                                                                    }

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var142
                                                                                            )
                                                                                            != 4733028) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new RuntimeException();
                                                                                    } catch (RuntimeException var129) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var142
                                                                                        )) {
                                                                                            case -534633829:
                                                                                                var142 = m3171(
                                                                                                    var142, 1685861459
                                                                                                );
                                                                                                break;
                                                                                            case 690068800:
                                                                                                var142 = m3171(
                                                                                                    var142, 492585896
                                                                                                );
                                                                                                break;
                                                                                            default:
                                                                                                throw new IllegalAccessException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != -1010597888) {
                                                                                        break label796;
                                                                                    }

                                                                                    var142 = m3171(var142, 1143487033);
                                                                                } else {
                                                                                    var142 = m3171(var142, 1341738752);
                                                                                    var23 = (byte)(1706039681 ^ var142);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != 763415563) {
                                                                                        break label784;
                                                                                    }

                                                                                    var142 = 971002808 ^ var142;
                                                                                }

                                                                                byte var15 = var23;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    != -494775862) {
                                                                                    break label785;
                                                                                }

                                                                                var142 = 383961266 ^ var142;
                                                                                byte var24 = (byte)(1253212811 ^ var142);
                                                                                int var16 = var24;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    != 1435767898) {
                                                                                    break label860;
                                                                                }

                                                                                var142 = 603812450 ^ var142;

                                                                                label770:
                                                                                while (true) {
                                                                                    int var25 = var14;
                                                                                    int var9 = par2;
                                                                                    if (var25 >= var9) {
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var142
                                                                                            )) {
                                                                                                case 202017676:
                                                                                                    var142 ^= 1684682768;
                                                                                                case 1020964741:
                                                                                                    C464 var71 = this;
                                                                                                    List var91 = par4;
                                                                                                    C13 var104 = par3;
                                                                                                    byte var115 = (byte)(
                                                                                                        220580089
                                                                                                            ^ var142
                                                                                                    );
                                                                                                    int var122 = var16;
                                                                                                    String var105 = var104.substring(
                                                                                                        var115, var122
                                                                                                    );
                                                                                                    var71.m3158(
                                                                                                        var91, var105
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == 1764640712) {
                                                                                                        var142 = 1854803005
                                                                                                            ^ var142;
                                                                                                        return (byte)(
                                                                                                            -1672201413
                                                                                                                ^ var142
                                                                                                        );
                                                                                                    }

                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                != 1764640712
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != (
                                                                                                                1260236821
                                                                                                                    ^ var142
                                                                                                            )
                                                                                                    );

                                                                                                    int var201 = 1617836811
                                                                                                        ^ var142;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                case 496069518:
                                                                                                default:
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                != 492709411
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != (
                                                                                                                1683064556
                                                                                                                    ^ var142
                                                                                                            )
                                                                                                    );

                                                                                                    int var200 = 414595905
                                                                                                        ^ var142;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                case 739083751:
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != 1249871691) {
                                                                                        break label787;
                                                                                    }

                                                                                    var142 ^= 466637353;
                                                                                    byte var26 = var15;
                                                                                    if (var26 != (1923064512 ^ var142)) {
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            != -1795353085) {
                                                                                            break label797;
                                                                                        }

                                                                                        var142 = 1498594236 ^ var142;
                                                                                        C464 var27 = this;
                                                                                        char[] var73 = par0;
                                                                                        int var10 = var14;
                                                                                        int var11 = par2;
                                                                                        int var12 = par5;
                                                                                        int var13 = par6;
                                                                                        byte var28 = var27.m3161(
                                                                                            var73,
                                                                                            var10,
                                                                                            var11,
                                                                                            var12,
                                                                                            var13
                                                                                        );
                                                                                        if (var28
                                                                                            != (734861692 ^ var142)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 1583926241) {
                                                                                                break label794;
                                                                                            }

                                                                                            var142 = 709423965 ^ var142;
                                                                                            C464 var29 = this;
                                                                                            char[] var74 = par0;
                                                                                            int var92 = var14;
                                                                                            int var106 = par6;
                                                                                            int var93 = var92 + var106;
                                                                                            int var107 = par2;
                                                                                            int var116 = par5;
                                                                                            int var123 = par6;
                                                                                            byte var30 = var29.m3161(
                                                                                                var74,
                                                                                                var93,
                                                                                                var107,
                                                                                                var116,
                                                                                                var123
                                                                                            );
                                                                                            if (var30
                                                                                                != (25553441 ^ var142)) {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 204427528) {
                                                                                                    break label788;
                                                                                                }

                                                                                                var142 = 191017127
                                                                                                    ^ var142;
                                                                                                C13 var31 = par3;
                                                                                                char[] var75 = par0;
                                                                                                int var94 = var14;
                                                                                                int var108 = par6;
                                                                                                C13 var32 = var31.append(
                                                                                                    var75,
                                                                                                    var94,
                                                                                                    var108
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 1463473200) {
                                                                                                    break label790;
                                                                                                }

                                                                                                var142 = 11541280
                                                                                                    ^ var142;
                                                                                                int var33 = var14;
                                                                                                int var76 = par6;
                                                                                                byte var95 = (byte)(
                                                                                                    173490596 ^ var142
                                                                                                );
                                                                                                int var77 = var76
                                                                                                    * var95;
                                                                                                int var34 = var33
                                                                                                    + var77;
                                                                                                var14 = var34;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 1387924784) {
                                                                                                    break label791;
                                                                                                }

                                                                                                var142 = 1548451
                                                                                                    ^ var142;
                                                                                                C13 var35 = par3;
                                                                                                int var36 = var35.size();
                                                                                                var16 = var36;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 1376192552) {
                                                                                                    break label795;
                                                                                                }

                                                                                                var142 = 1333120617
                                                                                                    ^ var142;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 698973026) {
                                                                                                    break label799;
                                                                                                }

                                                                                                var142 = m3171(
                                                                                                    var142, 1558618894
                                                                                                );

                                                                                                try {
                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var142
                                                                                                        )
                                                                                                        != 34194990) {
                                                                                                        throw null;
                                                                                                    }

                                                                                                    throw new IOException();
                                                                                                } catch (IOException var133) {
                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                        var142
                                                                                                    )) {
                                                                                                        case -828611824:
                                                                                                            var142 = 1661541356
                                                                                                                ^ var142;
                                                                                                            break;
                                                                                                        case 1510758155:
                                                                                                            var142 = 295378287
                                                                                                                ^ var142;
                                                                                                            break;
                                                                                                        default:
                                                                                                            throw new RuntimeException(
                                                                                                                "Error in hash"
                                                                                                            );
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        != -690701197) {
                                                                                                        break label784;
                                                                                                    }

                                                                                                    var142 = 328558439
                                                                                                        ^ var142;
                                                                                                    continue;
                                                                                                }
                                                                                            }

                                                                                            var142 = 1307661804
                                                                                                ^ var142;
                                                                                            byte var37 = (byte)(
                                                                                                1282719693 ^ var142
                                                                                            );
                                                                                            var15 = var37;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 1671822954) {
                                                                                                break label798;
                                                                                            }

                                                                                            var142 = 939476846 ^ var142;
                                                                                            int var38 = var14;
                                                                                            int var78 = par6;
                                                                                            int var39 = var38 + var78;
                                                                                            var14 = var39;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != -597703397) {
                                                                                                break label825;
                                                                                            }

                                                                                            var142 = 353820171 ^ var142;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 1961440579) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != 1961440579
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        != (
                                                                                                            1408979384
                                                                                                                ^ var142
                                                                                                        )
                                                                                                );

                                                                                                int var155 = 1550791517
                                                                                                    ^ var142;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var142
                                                                                                )) {
                                                                                                    case 105911416:
                                                                                                        var142 ^= 1387665434;
                                                                                                    case 1182049266:
                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var142
                                                                                                                )
                                                                                                                != 76805459
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new IOException();
                                                                                                        } catch (IOException var128) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var142
                                                                                                            )) {
                                                                                                                case -1636815288:
                                                                                                                    var142 ^= 1698464959;
                                                                                                                    break;
                                                                                                                case -514198127:
                                                                                                                    var142 = m3171(
                                                                                                                        var142,
                                                                                                                        1255784388
                                                                                                                    );
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new IOException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                == -1215034445
                                                                                                                )
                                                                                                             {
                                                                                                                var142 = m3171(
                                                                                                                    var142,
                                                                                                                    532509087
                                                                                                                );
                                                                                                                continue label770;
                                                                                                            }
                                                                                                        }
                                                                                                    case 1528618667:
                                                                                                    default:
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var142
                                                                                                                    )
                                                                                                                    != -1215034445
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                != (
                                                                                                                    920405534
                                                                                                                        ^ var142
                                                                                                                )
                                                                                                        );

                                                                                                        int var10000 = 1505130263
                                                                                                            ^ var142;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    case 202449412:
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        var142 = 1110168476 ^ var142;
                                                                                    } else {
                                                                                        label765:
                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var142
                                                                                            )) {
                                                                                                case 236272075:
                                                                                                    var142 ^= 100180623;
                                                                                                case 439563705:
                                                                                                    break label765;
                                                                                                case 1730560891:
                                                                                                default:
                                                                                                    break label788;
                                                                                                case 1995279178:
                                                                                            }
                                                                                        }

                                                                                        C464 var44 = this;
                                                                                        C278 var45 = var44.getDelimiterMatcher();
                                                                                        char[] var81 = par0;
                                                                                        int var97 = var14;
                                                                                        int var109 = par1;
                                                                                        int var117 = par2;
                                                                                        int var46 = var45.isMatch(
                                                                                            var81,
                                                                                            var97,
                                                                                            var109,
                                                                                            var117
                                                                                        );
                                                                                        int var17 = var46;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            != -1153957253) {
                                                                                            break label789;
                                                                                        }

                                                                                        var142 = 770829817 ^ var142;
                                                                                        int var47 = var17;
                                                                                        if (var47
                                                                                            > (1519840694 ^ var142)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                == -726176334) {
                                                                                                var142 = 290590694
                                                                                                    ^ var142;
                                                                                                C464 var68 = this;
                                                                                                List var89 = par4;
                                                                                                C13 var102 = par3;
                                                                                                byte var114 = (byte)(
                                                                                                    1271194192 ^ var142
                                                                                                );
                                                                                                int var121 = var16;
                                                                                                String var103 = var102.substring(
                                                                                                    var114, var121
                                                                                                );
                                                                                                var68.m3158(
                                                                                                    var89, var103
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    == 1579618946) {
                                                                                                    var142 = 46999654
                                                                                                        ^ var142;
                                                                                                    int var69 = var14;
                                                                                                    int var90 = var17;
                                                                                                    return var69
                                                                                                        + var90;
                                                                                                }
                                                                                                break label795;
                                                                                            }
                                                                                            break;
                                                                                        }

                                                                                        var142 = m3171(
                                                                                            var142, 476736336
                                                                                        );
                                                                                        int var48 = par6;
                                                                                        if (var48
                                                                                            > (1190954726 ^ var142)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 937703218) {
                                                                                                break label793;
                                                                                            }

                                                                                            var142 = 1591629725
                                                                                                ^ var142;
                                                                                            C464 var49 = this;
                                                                                            char[] var82 = par0;
                                                                                            int var98 = var14;
                                                                                            int var110 = par2;
                                                                                            int var118 = par5;
                                                                                            int var124 = par6;
                                                                                            byte var50 = var49.m3161(
                                                                                                var82,
                                                                                                var98,
                                                                                                var110,
                                                                                                var118,
                                                                                                var124
                                                                                            );
                                                                                            if (var50
                                                                                                != (404935035 ^ var142)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != -1055487016) {
                                                                                                    break;
                                                                                                }

                                                                                                var142 = 636935320
                                                                                                    ^ var142;
                                                                                                byte var51 = (byte)(
                                                                                                    1037307362 ^ var142
                                                                                                );
                                                                                                var15 = var51;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != -291475687) {
                                                                                                    break label787;
                                                                                                }

                                                                                                var142 = 812925341
                                                                                                    ^ var142;
                                                                                                int var52 = var14;
                                                                                                int var83 = par6;
                                                                                                int var53 = var52
                                                                                                    + var83;
                                                                                                var14 = var53;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 1828873200) {
                                                                                                    break label796;
                                                                                                }

                                                                                                var142 = 1327293281
                                                                                                    ^ var142;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 367360250) {
                                                                                                    break label860;
                                                                                                }

                                                                                                var142 = m3171(
                                                                                                    var142, 447293400
                                                                                                );

                                                                                                try {
                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var142
                                                                                                        )
                                                                                                        != 178905364) {
                                                                                                        throw null;
                                                                                                    }

                                                                                                    throw new IllegalAccessException();
                                                                                                } catch (IllegalAccessException var132) {
                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                        var142
                                                                                                    )) {
                                                                                                        case -1062451654:
                                                                                                            var142 = m3171(
                                                                                                                var142,
                                                                                                                775843556
                                                                                                            );
                                                                                                            break;
                                                                                                        case 403013675:
                                                                                                            var142 = 355161638
                                                                                                                ^ var142;
                                                                                                            break;
                                                                                                        default:
                                                                                                            throw new IllegalAccessException(
                                                                                                                "Error in hash"
                                                                                                            );
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        != -1319161573) {
                                                                                                        break;
                                                                                                    }

                                                                                                    var142 = m3171(
                                                                                                        var142,
                                                                                                        526653130
                                                                                                    );
                                                                                                    continue;
                                                                                                }
                                                                                            }

                                                                                            var142 = m3171(
                                                                                                var142, 323878973
                                                                                            );
                                                                                        } else {
                                                                                            label755:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var142
                                                                                                )) {
                                                                                                    case 36292084:
                                                                                                        break;
                                                                                                    case 61809205:
                                                                                                    default:
                                                                                                        break label825;
                                                                                                    case 159974305:
                                                                                                        var142 ^= 1301305248;
                                                                                                    case 1960534327:
                                                                                                        break label755;
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        C464 var54 = this;
                                                                                        C278 var55 = var54.getIgnoredMatcher();
                                                                                        char[] var84 = par0;
                                                                                        int var99 = var14;
                                                                                        int var111 = par1;
                                                                                        int var119 = par2;
                                                                                        int var56 = var55.isMatch(
                                                                                            var84,
                                                                                            var99,
                                                                                            var111,
                                                                                            var119
                                                                                        );
                                                                                        int var18 = var56;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            != 1533446704) {
                                                                                            break label790;
                                                                                        }

                                                                                        var142 ^= 1784209738;
                                                                                        int var57 = var18;
                                                                                        if (var57
                                                                                            > (1630810124 ^ var142)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 161579107) {
                                                                                                break label825;
                                                                                            }

                                                                                            var142 = 764230005 ^ var142;
                                                                                            int var66 = var14;
                                                                                            int var88 = var18;
                                                                                            int var67 = var66 + var88;
                                                                                            var14 = var67;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 1707625418) {
                                                                                                break label795;
                                                                                            }

                                                                                            var142 = 1595623032
                                                                                                ^ var142;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != -1659734008) {
                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != -1659734008
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == (
                                                                                                            72041041
                                                                                                                ^ var142
                                                                                                        )) {
                                                                                                        int var173 = 732548709
                                                                                                            ^ var142;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                == -1004687901
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                == (
                                                                                                                    1231262402
                                                                                                                        ^ var142
                                                                                                                )) {
                                                                                                            var173 = 1383975187
                                                                                                                ^ var142;
                                                                                                            throw new IllegalAccessException(
                                                                                                                "double"
                                                                                                            );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            label666:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var142
                                                                                                )) {
                                                                                                    case 101345971:
                                                                                                        var142 ^= 240853111;
                                                                                                        break label666;
                                                                                                    case 110089943:
                                                                                                        break;
                                                                                                    case 402798545:
                                                                                                        break label666;
                                                                                                    case 949890307:
                                                                                                    default:
                                                                                                        break label785;
                                                                                                }
                                                                                            }

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 169040397) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new IllegalAccessException();
                                                                                            } catch (IllegalAccessException var131) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var142
                                                                                                )) {
                                                                                                    case -271877200:
                                                                                                        var142 = 228245229
                                                                                                            ^ var142;
                                                                                                        break;
                                                                                                    case 515088393:
                                                                                                        var142 = m3171(
                                                                                                            var142,
                                                                                                            867542426
                                                                                                        );
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new IllegalAccessException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != -2095149864) {
                                                                                                    break label789;
                                                                                                }

                                                                                                var142 = m3171(
                                                                                                    var142, 2032935282
                                                                                                );
                                                                                                continue;
                                                                                            }
                                                                                        }

                                                                                        var142 = m3171(
                                                                                            var142, 1778645936
                                                                                        );
                                                                                        C464 var58 = this;
                                                                                        C278 var59 = var58.getTrimmerMatcher();
                                                                                        char[] var85 = par0;
                                                                                        int var100 = var14;
                                                                                        int var112 = par1;
                                                                                        int var120 = par2;
                                                                                        int var60 = var59.isMatch(
                                                                                            var85,
                                                                                            var100,
                                                                                            var112,
                                                                                            var120
                                                                                        );
                                                                                        int var19 = var60;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            != 1505648096) {
                                                                                            break label791;
                                                                                        }

                                                                                        var142 = 17813564 ^ var142;
                                                                                        int var61 = var19;
                                                                                        if (var61
                                                                                            > (171449216 ^ var142)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 1371593728) {
                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != 1371593728
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        != (
                                                                                                            1596338401
                                                                                                                ^ var142
                                                                                                        )
                                                                                                );

                                                                                                int var170 = 1856345152
                                                                                                    ^ var142;
                                                                                                throw new RuntimeException(
                                                                                                    "double"
                                                                                                );
                                                                                            }

                                                                                            var142 = 1459330138
                                                                                                ^ var142;
                                                                                            C13 var62 = par3;
                                                                                            char[] var86 = par0;
                                                                                            int var101 = var14;
                                                                                            int var113 = var19;
                                                                                            C13 var63 = var62.append(
                                                                                                var86, var101, var113
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != -434356526) {
                                                                                                break label793;
                                                                                            }

                                                                                            var142 ^= 2073243118;
                                                                                            int var64 = var14;
                                                                                            int var87 = var19;
                                                                                            int var65 = var64 + var87;
                                                                                            var14 = var65;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 981815713) {
                                                                                                break label793;
                                                                                            }

                                                                                            var142 = 1668709347
                                                                                                ^ var142;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                != 557223610) {
                                                                                                break label794;
                                                                                            }

                                                                                            var142 = m3171(
                                                                                                var142, 1830879718
                                                                                            );

                                                                                            try {
                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 259983961) {
                                                                                                    throw null;
                                                                                                }

                                                                                                throw new RuntimeException();
                                                                                            } catch (RuntimeException var130) {
                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                    var142
                                                                                                )) {
                                                                                                    case 1212055945:
                                                                                                        var142 = 63733287
                                                                                                            ^ var142;
                                                                                                        break;
                                                                                                    case 1464147546:
                                                                                                        var142 = 1612910045
                                                                                                            ^ var142;
                                                                                                        break;
                                                                                                    default:
                                                                                                        throw new RuntimeException(
                                                                                                            "Error in hash"
                                                                                                        );
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    != 1448964273) {
                                                                                                    do {
                                                                                                        while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                != 1448964273
                                                                                                        ) {
                                                                                                        }
                                                                                                    } while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            != (
                                                                                                                1961308398
                                                                                                                    ^ var142
                                                                                                            )
                                                                                                    );

                                                                                                    int var167 = 2112861604
                                                                                                        ^ var142;
                                                                                                    throw new RuntimeException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }

                                                                                                var142 = 1132748543
                                                                                                    ^ var142;
                                                                                                continue;
                                                                                            }
                                                                                        }

                                                                                        var142 = m3171(
                                                                                            var142, 1675546976
                                                                                        );
                                                                                    }

                                                                                    C13 var40 = par3;
                                                                                    char[] var79 = par0;
                                                                                    int var96 = var14;
                                                                                    var14 += 1776732897 ^ var142;
                                                                                    char var80 = var79[var96];
                                                                                    C13 var41 = var40.append(var80);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != 1328961283) {
                                                                                        break;
                                                                                    }

                                                                                    var142 = 2097618504 ^ var142;
                                                                                    C13 var42 = par3;
                                                                                    int var43 = var42.size();
                                                                                    var16 = var43;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != -1492212416) {
                                                                                        break label792;
                                                                                    }

                                                                                    var142 = m3171(var142, 1818386708);

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var142
                                                                                            )
                                                                                            != 159336607) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IOException();
                                                                                    } catch (IOException var134) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var142
                                                                                        )) {
                                                                                            case -1004687901:
                                                                                                var142 = 1689897438
                                                                                                    ^ var142;
                                                                                                break;
                                                                                            case 249106976:
                                                                                                var142 = 501308966
                                                                                                    ^ var142;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            != -506207472) {
                                                                                            break label797;
                                                                                        }

                                                                                        while (true) {
                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var142
                                                                                            )) {
                                                                                                case 112282823:
                                                                                                    var142 ^= 1970637963;
                                                                                                    continue label770;
                                                                                                case 911293844:
                                                                                                default:
                                                                                                    break label799;
                                                                                                case 1218780053:
                                                                                                    break;
                                                                                                case 1242980051:
                                                                                                    continue label770;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        != -1055487016
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    == (1470851134 ^ var142)) {
                                                                                    int var185 = 877304027 ^ var142;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            == 1328961283
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            == (351732485 ^ var142)) {
                                                                                        var185 = 657222090 ^ var142;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                == 63665499
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var142
                                                                                                )
                                                                                                == (1880923001 ^ var142)
                                                                                            )
                                                                                         {
                                                                                            var185 = 958118916 ^ var142;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    == -534633829
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var142
                                                                                                    )
                                                                                                    == (
                                                                                                        1659630530
                                                                                                            ^ var142
                                                                                                    )) {
                                                                                                var185 = 1219063259
                                                                                                    ^ var142;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == -726176334
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var142
                                                                                                        )
                                                                                                        == (
                                                                                                            1071053087
                                                                                                                ^ var142
                                                                                                        )) {
                                                                                                    var185 = 614255368
                                                                                                        ^ var142;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            == 403013675
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var142
                                                                                                            )
                                                                                                            == (
                                                                                                                1472947810
                                                                                                                    ^ var142
                                                                                                            )) {
                                                                                                        var185 = 1252173854
                                                                                                            ^ var142;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                == -1319161573
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var142
                                                                                                                )
                                                                                                                == (
                                                                                                                    178897311
                                                                                                                        ^ var142
                                                                                                                )) {
                                                                                                            var185 = 2057854287
                                                                                                                ^ var142;
                                                                                                            throw new IOException();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    != -597703397
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var142
                                                                                )
                                                                                == (920466602 ^ var142)) {
                                                                                int var210 = 1878922410 ^ var142;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        == -1491423317
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var142
                                                                                        )
                                                                                        == (81453114 ^ var142)) {
                                                                                    var210 = 1925306056 ^ var142;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            == 161579107
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var142
                                                                                            )
                                                                                            == (463842464 ^ var142)) {
                                                                                        var210 = 418225520 ^ var142;
                                                                                        throw new RuntimeException(
                                                                                            "double"
                                                                                        );
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                                != 763415563
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            == (1437526917 ^ var142)) {
                                                                            int var205 = 149758184 ^ var142;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    == -690701197
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var142
                                                                                    )
                                                                                    == (1086173637 ^ var142)) {
                                                                                var205 = 625590032 ^ var142;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            != -494775862
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                        != (202713136 ^ var142)
                                                                );

                                                                int var204 = 1552134755 ^ var142;
                                                                throw new IOException("double");
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                        != 367360250
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                    == (535457521 ^ var142)) {
                                                                    int var202 = 1752922906 ^ var142;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            == 1435767898
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            == (1226838552 ^ var142)) {
                                                                        var202 = 730174689 ^ var142;
                                                                        throw new RuntimeException("double");
                                                                    }
                                                                }
                                                            }
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 249106976
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                == (1922626824 ^ var142)) {
                                                                int var197 = 2039485537 ^ var142;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                        == -291475687
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                        == (1197202939 ^ var142)) {
                                                                    var197 = 77832384 ^ var142;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            == 1249871691
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                            == (103028536 ^ var142)) {
                                                                        var197 = 999536410 ^ var142;
                                                                        throw new IllegalAccessException("double");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 204427528) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                            == (2009530860 ^ var142)) {
                                                            int var158 = 1387837037 ^ var142;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 690068800
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                    == (2026850065 ^ var142)) {
                                                                var158 = 1973980077 ^ var142;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != -2095149864) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                        == (331843959 ^ var142)) {
                                                        int var195 = 1706674819 ^ var142;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -1153957253
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                                == (61196649 ^ var142)) {
                                                            var195 = 244328488 ^ var142;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1533446704) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1559429029 ^ var142)) {
                                                    int var175 = 931547792 ^ var142;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1463473200
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                            == (1431815926 ^ var142)) {
                                                        var175 = 1838792184 ^ var142;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1387924784) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1894841117 ^ var142)) {
                                                int var171 = 651057436 ^ var142;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1505648096
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                        == (361193280 ^ var142)) {
                                                    var171 = 102408538 ^ var142;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != -1062451654) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1540127058 ^ var142)) {
                                            int var165 = 1889941239 ^ var142;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -1492212416
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (2094161263 ^ var142)) {
                                                var165 = 1122583474 ^ var142;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != -434356526) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (631631179 ^ var142)) {
                                        int var180 = 213249196 ^ var142;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 981815713
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (83619857 ^ var142)) {
                                            var180 = 1766638617 ^ var142;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1212055945
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (2069322647 ^ var142)) {
                                                var180 = 1811076286 ^ var142;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 937703218
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                        == (257417168 ^ var142)) {
                                                    var180 = 1053986029 ^ var142;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -197961552
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142)
                                                            == (175146985 ^ var142)) {
                                                        var180 = 2067921687 ^ var142;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 557223610) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (2064861969 ^ var142)) {
                                    int var168 = 94000780 ^ var142;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1583926241
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (644807497 ^ var142)) {
                                        var168 = 1765674526 ^ var142;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1707625418) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (67045374 ^ var142)) {
                                int var192 = 1298086527 ^ var142;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1579618946
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1534323951 ^ var142)) {
                                    var192 = 1333484574 ^ var142;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1376192552
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1821160051 ^ var142)) {
                                        var192 = 1292811583 ^ var142;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1828873200) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (357672697 ^ var142)) {
                            int var177 = 669783116 ^ var142;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -271877200
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1035217308 ^ var142)) {
                                var177 = 1909869085 ^ var142;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -1010597888
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (56567516 ^ var142)) {
                                    var177 = 503088835 ^ var142;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1464147546) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (562751925 ^ var142)) {
                        int var162 = 1078884858 ^ var142;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -506207472
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1292340177 ^ var142)) {
                            var162 = 1163841205 ^ var142;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -1795353085
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (470210406 ^ var142)) {
                                var162 = 418947084 ^ var142;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 1380627465) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1678404558 ^ var142)) {
                    int var156 = 1321418054 ^ var142;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == 1671822954
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1317824581 ^ var142)) {
                        var156 = 1722965591 ^ var142;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) != 698973026) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (1432614478 ^ var142)) {
                int var160 = 43088618 ^ var142;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == -828611824
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var142) == (2020995245 ^ var142)) {
                    var160 = 494786398 ^ var142;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    private boolean m3161(char[] par0, int par1, int par2, int par3, int par4) {
        int var28 = 1986400461 ^ 249993994 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -502149552) {
            var28 ^= 484944831;
            byte var6 = (byte)(10850933 ^ var28);
            int var10 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 86807464) {
                var28 ^= 915572316;

                label132:
                while (true) {
                    int var11 = var10;
                    int var7 = par4;
                    if (var11 >= var7) {
                        var28 = m3171(var28, 1632868439);
                        return (boolean)((byte)(1466207359 ^ var28));
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1313300151) {
                        break;
                    }

                    var28 ^= 139895407;
                    int var12 = par1;
                    int var18 = var10;
                    int var13 = var12 + var18;
                    int var19 = par2;
                    if (var13 >= var19) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                case 148729670:
                                    var28 ^= 1961567008;
                                    return (boolean)((byte)(1250596198 ^ var28));
                                case 581959810:
                                    break;
                                case 2035326808:
                                    return (boolean)((byte)(1250596198 ^ var28));
                                case 2086281494:
                                default:
                                    break label132;
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -217206223) {
                        break;
                    }

                    var28 ^= 5517984;
                    char[] var14 = par0;
                    int var20 = par1;
                    int var8 = var10;
                    int var21 = var20 + var8;
                    char var15 = var14[var21];
                    char[] var22 = par0;
                    int var24 = par3;
                    int var9 = var10;
                    int var25 = var24 + var9;
                    char var23 = var22[var25];
                    if (var15 != var23) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -240376015) {
                            var28 ^= 1958678912;
                            return (boolean)((byte)(1250596198 ^ var28));
                        }
                        break;
                    }

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                            case 143101768:
                                var28 ^= 1171291398;
                            case 125756261:
                                var10 += 2078669281 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -550514941) {
                                    var28 = 2135137187 ^ var28;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 73136312) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var29) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                            case 624103960:
                                                var28 = 49922231 ^ var28;
                                                break;
                                            case 2061120178:
                                                var28 = 1225057442 ^ var28;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 855447456) {
                                            break label132;
                                        }

                                        var28 ^= 812168925;
                                        continue label132;
                                    }
                                }
                            case 1392132608:
                            default:
                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -550514941) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1210446029 ^ var28)) {
                                        int var10000 = 60049010 ^ var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1155243022
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (600038737 ^ var28)) {
                                            var10000 = 1842999420 ^ var28;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            case 1503870324:
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1313300151) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (512613766 ^ var28)) {
                int var33 = 1439298851 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -240376015
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1396562529 ^ var28)) {
                    var33 = 721268819 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 855447456
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (243642831 ^ var28)) {
                        var33 = 764722449 ^ var28;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -217206223
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (399325436 ^ var28)) {
                            var33 = 140435013 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -502149552
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1798103541 ^ var28)) {
                                var33 = 885193912 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 2061120178
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (426556928 ^ var28)) {
                                    var33 = 1136624735 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1414834994
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1897366496 ^ var28)) {
                                        var33 = 95459784 ^ var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 86807464
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (186817197 ^ var28)) {
                                            var33 = 1091266211 ^ var28;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public C278 getDelimiterMatcher() {
        int var5 = 751497625 ^ 1160738408 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1765388256) {
            var5 = 1534878885 ^ var5;
            C464 var1 = this;
            return var1.f3020;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1765388256) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1090161129 ^ var5)) {
                int var10000 = 2129898215 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1294300470
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1140298728 ^ var5)) {
                    var10000 = 191427369 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C464 setDelimiterMatcher(C278 par0) {
        int var11 = 1674756870 ^ 1446352186 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1993399926) {
            var11 = 2001772121 ^ var11;
            C278 var2 = par0;
            if (var2 == null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 866898753) {
                    var11 = 361129482 ^ var11;
                    C464 var4 = this;
                    C439 var3 = C439.INSTANCE;
                    C278 var7 = var3.noneMatcher();
                    var4.f3020 = var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1617370351) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1617370351) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (973184333 ^ var11));

                        int var18 = 434453575 ^ var11;
                        throw new IllegalAccessException("double");
                    }

                    var11 = m3171(var11, 1184822958);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var11) != 59016070) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var12) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var11)) {
                            case -1418766749:
                                var11 = 1004638691 ^ var11;
                                break;
                            case 1392585168:
                                var11 = 1156341269 ^ var11;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1952700794) {
                        var11 = m3171(var11, 547074154);
                        return this;
                    }
                }
            } else {
                var11 ^= 580279606;
                C464 var6 = this;
                C278 var8 = par0;
                var6.f3020 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 655964912) {
                    var11 = 1794436123 ^ var11;
                    return this;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 655964912) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1149886462 ^ var11)) {
                    int var19 = 443580389 ^ var11;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 1952700794
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1476019208 ^ var11)) {
                        var19 = 898702168 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1418766749
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (203260883 ^ var11)) {
                            var19 = 33173512 ^ var11;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 866898753
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1202166208 ^ var11)) {
                                var19 = 1708649087 ^ var11;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1993399926) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (1581644255 ^ var11));

            int var10000 = 1875978833 ^ var11;
            throw new IOException("double");
        }
    }

    public C464 setDelimiterChar(char par0) {
        int var9 = 911025282 ^ 1654024372 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2133855783) {
            var9 = 822050735 ^ var9;
            C464 var2 = this;
            C439 var3 = C439.INSTANCE;
            char var4 = par0;
            C278 var6 = var3.charMatcher(var4);
            return var2.setDelimiterMatcher(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 120851616) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1303584196 ^ var9)) {
                int var10000 = 1444197118 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2133855783
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1476896935 ^ var9)) {
                    var10000 = 342370654 ^ var9;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setDelimiterString(String par0) {
        int var9 = 1756965702 ^ 1063080303 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1724497631) {
            var9 = 1991408757 ^ var9;
            C464 var2 = this;
            C439 var3 = C439.INSTANCE;
            String var4 = par0;
            C278 var6 = var3.stringMatcher(var4);
            return var2.setDelimiterMatcher(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 749052554) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1465433882 ^ var9)) {
                int var10000 = 1626595013 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1724497631
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (212169855 ^ var9)) {
                    var10000 = 1692783930 ^ var9;
                    throw new IOException();
                }
            }
        }
    }

    public C278 getQuoteMatcher() {
        int var5 = 1422345797 ^ 65410804 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1625352735) {
            var5 = 353976563 ^ var5;
            C464 var1 = this;
            return var1.f3021;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1625352735) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2129292237 ^ var5)) {
                int var10000 = 1192334268 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 936710777
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (275692163 ^ var5)) {
                    var10000 = 1207820176 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setQuoteMatcher(C278 par0) {
        int var8 = 1084078038 ^ 513406160 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -701003687) {
            var8 ^= 208238121;
            C278 var2 = par0;
            if (var2 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1250150127) {
                    var8 ^= 1963457499;
                    C464 var4 = this;
                    C278 var3 = par0;
                    var4.f3021 = var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 490989514) {
                        var8 = 1060987626 ^ var8;
                        return this;
                    }
                }
            } else {
                label46:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                        case 166994814:
                            var8 = 1245354289 ^ var8;
                            return this;
                        case 1325685736:
                            return this;
                        case 1744941774:
                        default:
                            break label46;
                        case 1909518008:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1250150127) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (447187936 ^ var8)) {
                int var10000 = 2093260159 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -701003687
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (10057348 ^ var8)) {
                    var10000 = 661845590 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -458690405
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2066848718 ^ var8)) {
                        var10000 = 556418595 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 490989514
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1924162875 ^ var8)) {
                            var10000 = 796987916 ^ var8;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    public C464 setQuoteChar(char par0) {
        int var9 = 1364474636 ^ 2059491945 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2059311938) {
            var9 = 438636554 ^ var9;
            C464 var2 = this;
            C439 var3 = C439.INSTANCE;
            char var4 = par0;
            C278 var6 = var3.charMatcher(var4);
            return var2.setQuoteMatcher(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1416226030) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1453791985 ^ var9)) {
                int var10000 = 4512728 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2059311938
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (642526384 ^ var9)) {
                    var10000 = 656742281 ^ var9;
                    throw new IOException();
                }
            }
        }
    }

    public C278 getIgnoredMatcher() {
        int var5 = 300968219 ^ 1396612650 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 811739617) {
            var5 = 357824084 ^ var5;
            C464 var1 = this;
            return var1.f3022;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 811739617) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (163590128 ^ var5)) {
                int var10000 = 1027516999 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1694655679
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (350136867 ^ var5)) {
                    var10000 = 478756537 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setIgnoredMatcher(C278 par0) {
        int var8 = 888219339 ^ 1987857997 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 847172697) {
            var8 = 1307282476 ^ var8;
            C278 var2 = par0;
            if (var2 != null) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1562555707) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1562555707) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1925135353 ^ var8));

                    int var15 = 2132976469 ^ var8;
                    throw new RuntimeException("double");
                }

                var8 = 1485818794 ^ var8;
                C464 var4 = this;
                C278 var3 = par0;
                var4.f3022 = var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1721964439) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -52611926) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1378543282 ^ var8)) {
                            int var13 = 1120708072 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1721964439
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (212429364 ^ var8)) {
                                var13 = 820967566 ^ var8;
                                throw new RuntimeException();
                            }
                        }
                    }
                }

                var8 = 1823488920 ^ var8;
            } else {
                var8 = 876605490 ^ var8;
            }

            return this;
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 847172697) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1910102815 ^ var8));

            int var10000 = 1757159038 ^ var8;
            throw new RuntimeException("double");
        }
    }

    public C464 setIgnoredChar(char par0) {
        int var9 = 1741575824 ^ 1780146827 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1219506355) {
            var9 = 1728429027 ^ var9;
            C464 var2 = this;
            C439 var3 = C439.INSTANCE;
            char var4 = par0;
            C278 var6 = var3.charMatcher(var4);
            return var2.setIgnoredMatcher(var6);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1219506355) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1063262543 ^ var9)) {
                int var10000 = 2009799397 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1889398696
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1548325181 ^ var9)) {
                    var10000 = 629118810 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C278 getTrimmerMatcher() {
        int var5 = 630194087 ^ 1510337261 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -632997320) {
            var5 = 820003815 ^ var5;
            C464 var1 = this;
            return var1.f3023;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1564943617) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (321992135 ^ var5)) {
                int var10000 = 845326982 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -632997320
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1951160864 ^ var5)) {
                    var10000 = 682338689 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setTrimmerMatcher(C278 par0) {
        int var8 = 2107684688 ^ 2017581712 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 153026155) {
            var8 ^= 978707612;
            C278 var2 = par0;
            if (var2 == null) {
                var8 = m3171(var8, 1098132911);
                return this;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -609101174) {
                var8 = 902569831 ^ var8;
                C464 var4 = this;
                C278 var3 = par0;
                var4.f3023 = var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1976639923) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1976639923) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (759660889 ^ var8));

                    int var14 = 901023030 ^ var8;
                    throw new RuntimeException("double");
                }

                var8 = 1958228680 ^ var8;
                return this;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -804210704) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2077267090 ^ var8)) {
                int var10000 = 239033174 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 153026155
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1542116096 ^ var8)) {
                    var10000 = 770193775 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -609101174
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (813896334 ^ var8)) {
                        var10000 = 35027628 ^ var8;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public boolean isEmptyTokenAsNull() {
        int var5 = 1029087178 ^ 1729641648 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -194999367) {
            var5 = 66954765 ^ var5;
            C464 var1 = this;
            return var1.f3024;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -194999367) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1288898254 ^ var5)) {
                int var10000 = 536460021 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -343032879
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1476801212 ^ var5)) {
                    var10000 = 794625566 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setEmptyTokenAsNull(boolean par0) {
        int var7 = 1971407207 ^ 397641567 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 931389864) {
            var7 ^= 915539469;
            C464 var2 = this;
            boolean var3 = par0;
            var2.f3024 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2095853119) {
                var7 = 1793341843 ^ var7;
                return this;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2095853119) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (296078046 ^ var7)) {
                int var10000 = 1682402605 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -734913190
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (913773245 ^ var7)) {
                    var10000 = 1324721190 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 931389864
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2146465863 ^ var7)) {
                        var10000 = 1860367826 ^ var7;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public boolean isIgnoreEmptyTokens() {
        int var5 = 1412503246 ^ 801719450 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -103349560) {
            var5 = 850624229 ^ var5;
            C464 var1 = this;
            return var1.f3025;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1816983009) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1435138549 ^ var5)) {
                int var10000 = 2021063085 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -103349560
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1863994950 ^ var5)) {
                    var10000 = 1680182029 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C464 setIgnoreEmptyTokens(boolean par0) {
        int var7 = 154438211 ^ 1051041328 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1700973582) {
            var7 ^= 417248824;
            C464 var2 = this;
            boolean var3 = par0;
            var2.f3025 = var3;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1550352946) {
                var7 = 1431712148 ^ var7;
                return this;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1550352946) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1168740841 ^ var7)) {
                int var10000 = 1083396316 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -153547120
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (583768492 ^ var7)) {
                    var10000 = 672572569 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1700973582
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1196383997 ^ var7)) {
                        var10000 = 566592568 ^ var7;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public String getContent() {
        int var9 = 1765084567 ^ 1949048638 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -824376029) {
            var9 = 1275160851 ^ var9;
            C464 var1 = this;
            char[] var3 = var1.f3017;
            if (var3 != null) {
                var9 = 1176733073 ^ var9;
                C464 var2 = this;
                char[] var6 = var2.f3017;
                return new String(var6);
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1361687111) {
                var9 = 1601801971 ^ var9;
                return null;
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1361687111) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1313193103 ^ var9));

            int var14 = 1885379827 ^ var9;
            throw new IllegalAccessException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1427782179) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1829814834 ^ var9)) {
                    int var10000 = 1832953899 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -824376029
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (174839594 ^ var9)) {
                        var10000 = 2044667202 ^ var9;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public Object clone() {
        int var8 = 2004659406 ^ 732649954 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1062586103) {
            var8 ^= 695815530;

            try {
                C464 var1 = this;
                Object var3 = var1.cloneReset();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1956621736) {
                    var8 ^= 1787720035;
                    return var3;
                }
            } catch (CloneNotSupportedException var9) {
                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var8)) {
                    case -1956621736:
                        var8 = 1455377779 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1050294722) {
                            var8 = 18113763 ^ var8;
                            return null;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1050294722) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1722596344 ^ var8));

                        int var10000 = 2110220412 ^ var8;
                        throw new IllegalAccessException("double");
                    default:
                        throw new IllegalAccessException("Error in hash");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1956621736) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2095175748 ^ var8)) {
                int var12 = 1029040818 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 909713114
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1762814531 ^ var8)) {
                    var12 = 843852719 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1062586103
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1167842262 ^ var8)) {
                        var12 = 2064005673 ^ var8;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    Object cloneReset() throws CloneNotSupportedException {
        int var17 = 218015482 ^ 1900011346 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -937534168) {
            var17 ^= 1099019022;
            C464 var1 = this;
            Object var4 = var1.clone();
            C464 var5 = (C464)var4;
            C464 var3 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -1005337254) {
                label49: {
                    var17 = 1897280924 ^ var17;
                    C464 var6 = var3;
                    char[] var7 = var6.f3017;
                    if (var7 != null) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1285712313) {
                            break label49;
                        }

                        var17 ^= 2033940824;
                        C464 var8 = var3;
                        C464 var2 = var3;
                        char[] var12 = var2.f3017;
                        Object var13 = var12.clone();
                        char[] var14 = (char[])var13;
                        var8.f3017 = var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -2055625862) {
                            break label49;
                        }

                        var17 ^= 1444838124;
                    } else {
                        var17 ^= 790954932;
                    }

                    C464 var9 = var3;
                    C464 var10 = var9.reset();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 898266136) {
                        var17 = 828972299 ^ var17;
                        return var3;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -2055625862) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (179258815 ^ var17)) {
                        int var21 = 304950264 ^ var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 898266136
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1918468077 ^ var17)) {
                            var21 = 1803884968 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1285712313
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1426988225 ^ var17)) {
                                var21 = 425991062 ^ var17;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1005337254) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (616278046 ^ var17)) {
                int var10000 = 227435206 ^ var17;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == -937534168
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (219658626 ^ var17)) {
                    var10000 = 172251492 ^ var17;
                    throw new IOException("double");
                }
            }
        }
    }

    @Override
    public String toString() {
        int var13 = 579840308 ^ 582077867 ^ 1690481165;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 669430931) {
            var13 = 395227345 ^ var13;
            C464 var1 = this;
            String[] var2 = var1.f3018;
            if (var2 != null) {
                var13 = m3171(var13, 1920523398);
                StringBuilder var4 = new StringBuilder();
                String var8 = altvfsjhmz(m3170(), var13);
                StringBuilder var5 = var4.append(var8);
                C464 var9 = this;
                List var10 = var9.getTokenList();
                StringBuilder var6 = var5.append(var10);
                return var6.toString();
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1684852197) {
                var13 = 926232480 ^ var13;
                return altvfsjhmz(m3169(), var13);
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1684852197) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (456129977 ^ var13));

            int var18 = 1949065565 ^ var13;
            throw new IOException("double");
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 574246682) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (157362679 ^ var13)) {
                    int var10000 = 1215995317 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 669430931
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (396833619 ^ var13)) {
                        var10000 = 1961257429 ^ var13;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        int var56;
        label146: {
            label145: {
                label144: {
                    label143: {
                        f3029 = new String[18];
                        f3029[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        f3029[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                        var56 = 915511786 ^ 1480277240 ^ Integer.parseInt("1348367405");
                        f3028 = m3162();
                        int var48 = new Random(-1642324941571475780L).nextInt();
                        f3026 = -2028549166 ^ var48;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -140080647) {
                            var56 = 2005324556 ^ var56;
                            C464 var0 = new C464();
                            f3015 = var0;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1267732890) {
                                break label143;
                            }

                            var56 = 69837384 ^ var56;
                            C464 var1 = f3015;
                            C439 var26 = C439.INSTANCE;
                            C278 var27 = var26.commaMatcher();
                            C464 var2 = var1.setDelimiterMatcher(var27);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 1792869338) {
                                var56 = 1029258023 ^ var56;
                                C464 var3 = f3015;
                                C439 var28 = C439.INSTANCE;
                                C278 var29 = var28.doubleQuoteMatcher();
                                C464 var4 = var3.setQuoteMatcher(var29);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -2146116893) {
                                    break label144;
                                }

                                var56 = 298584472 ^ var56;
                                C464 var5 = f3015;
                                C439 var30 = C439.INSTANCE;
                                C278 var31 = var30.noneMatcher();
                                C464 var6 = var5.setIgnoredMatcher(var31);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 242521635) {
                                    var56 = 391307286 ^ var56;
                                    C464 var7 = f3015;
                                    C439 var32 = C439.INSTANCE;
                                    C278 var33 = var32.trimMatcher();
                                    C464 var8 = var7.setTrimmerMatcher(var33);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -1260153197) {
                                        break label144;
                                    }

                                    var56 = 1217336788 ^ var56;
                                    C464 var9 = f3015;
                                    byte var34 = (byte)(1041458950 ^ var56);
                                    C464 var10 = var9.setEmptyTokenAsNull((boolean)var34);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -258262991) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -258262991) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != (12826829 ^ var56));

                                        int var68 = 1983498568 ^ var56;
                                        throw new IOException("double");
                                    }

                                    var56 = 1041810030 ^ var56;
                                    C464 var11 = f3015;
                                    byte var35 = (byte)(763240 ^ var56);
                                    C464 var12 = var11.setIgnoreEmptyTokens((boolean)var35);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 6105920) {
                                        var56 = 503106767 ^ var56;
                                        C464 var13 = new C464();
                                        f3016 = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -272937672) {
                                            break label145;
                                        }

                                        var56 ^= 1347678373;
                                        C464 var14 = f3016;
                                        C439 var36 = C439.INSTANCE;
                                        C278 var37 = var36.tabMatcher();
                                        C464 var15 = var14.setDelimiterMatcher(var37);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1831127058) {
                                            break label145;
                                        }

                                        var56 = 486572402 ^ var56;
                                        C464 var16 = f3016;
                                        C439 var38 = C439.INSTANCE;
                                        C278 var39 = var38.doubleQuoteMatcher();
                                        C464 var17 = var16.setQuoteMatcher(var39);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -2061450366) {
                                            break label146;
                                        }

                                        var56 = 1050506880 ^ var56;
                                        C464 var18 = f3016;
                                        C439 var40 = C439.INSTANCE;
                                        C278 var41 = var40.noneMatcher();
                                        C464 var19 = var18.setIgnoredMatcher(var41);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1909159811) {
                                            break label145;
                                        }

                                        var56 = 32823197 ^ var56;
                                        C464 var20 = f3016;
                                        C439 var42 = C439.INSTANCE;
                                        C278 var43 = var42.trimMatcher();
                                        C464 var21 = var20.setTrimmerMatcher(var43);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 2121124715) {
                                            var56 = 608554955 ^ var56;
                                            C464 var22 = f3016;
                                            byte var44 = (byte)(1267234470 ^ var56);
                                            C464 var23 = var22.setEmptyTokenAsNull((boolean)var44);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1547941170) {
                                                break label146;
                                            }

                                            var56 = 1749958824 ^ var56;
                                            C464 var24 = f3016;
                                            byte var45 = (byte)(600192526 ^ var56);
                                            C464 var25 = var24.setIgnoreEmptyTokens((boolean)var45);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 506572913) {
                                                var56 = 296614861 ^ var56;
                                                return;
                                            }
                                            break label145;
                                        }
                                        break label143;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 6105920) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1417644837 ^ var56)) {
                                int var10000 = 247658621 ^ var56;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -140080647
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (674643778 ^ var56)) {
                                    var10000 = 1801312384 ^ var56;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 1792869338
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (449894836 ^ var56)) {
                                        var10000 = 966840607 ^ var56;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 242521635
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1157209911 ^ var56)) {
                                            var10000 = 116922402 ^ var56;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -1822527975
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (1230496412 ^ var56)) {
                                                var10000 = 1617166886 ^ var56;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1267732890) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (286075306 ^ var56)) {
                            int var71 = 1669123267 ^ var56;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 2121124715
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (715454082 ^ var56)) {
                                var71 = 186925092 ^ var56;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != -1260153197) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (107565336 ^ var56)) {
                        int var69 = 1459079705 ^ var56;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -2146116893
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (331548178 ^ var56)) {
                            var69 = 1301120530 ^ var56;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1831127058) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (915467849 ^ var56)) {
                    int var64 = 1533933713 ^ var56;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 506572913
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (2097128831 ^ var56)) {
                        var64 = 1443074836 ^ var56;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -272937672
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (657941290 ^ var56)) {
                            var64 = 1434407976 ^ var56;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == 1909159811
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (558059527 ^ var56)) {
                                var64 = 1132033522 ^ var56;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) != 1547941170) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (153140867 ^ var56)) {
                int var62 = 1747010092 ^ var56;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == -2061450366
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var56) == (548506483 ^ var56)) {
                    var62 = 1596906390 ^ var56;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static String altvfsjhmz(byte[] par0, int par1) {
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
            byte[] var27 = f3028;
            int var31 = var7;
            byte[] var34 = f3028;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m3162() {
        return new byte[]{
            70,
            102,
            60,
            78,
            99,
            25,
            26,
            14,
            41,
            21,
            67,
            93,
            79,
            2,
            108,
            119,
            99,
            35,
            21,
            58,
            58,
            91,
            66,
            100,
            113,
            120,
            46,
            107,
            85,
            44,
            58,
            16,
            21,
            96,
            61,
            84,
            13,
            84,
            108,
            116,
            63,
            111,
            69,
            109,
            43,
            47,
            66,
            108,
            12,
            51,
            52,
            117,
            1
        };
    }

    private static byte[] m3163() {
        return new byte[]{
            -113,
            -85,
            15,
            12,
            83,
            72,
            43,
            82,
            29,
            77,
            113,
            24,
            127,
            87,
            88,
            110,
            82,
            62,
            34,
            40,
            9,
            2,
            114,
            35,
            64,
            105,
            26,
            41,
            103,
            113,
            10,
            83,
            33,
            36,
            12,
            16,
            58,
            22,
            95,
            43,
            15,
            41,
            116,
            40,
            31,
            125,
            112,
            59
        };
    }

    private static byte[] m3164() {
        return new byte[]{
            -119,
            -85,
            8,
            9,
            82,
            72,
            44,
            78,
            17,
            5,
            114,
            70,
            123,
            22,
            93,
            42,
            85,
            100,
            45,
            34,
            11,
            28,
            118,
            62,
            64,
            63,
            24,
            42,
            109,
            100,
            11,
            82,
            33,
            59,
            12,
            18,
            59,
            20,
            84,
            41,
            14,
            57
        };
    }

    private static byte[] m3165() {
        return new byte[]{
            -119,
            -96,
            15,
            26,
            91,
            75,
            42,
            83,
            30,
            12,
            122,
            71,
            122,
            26,
            90,
            46,
            90,
            103,
            36,
            35,
            9,
            27,
            122,
            60,
            65,
            50,
            25,
            47,
            108,
            111,
            15,
            88,
            35,
            63,
            4,
            17,
            60,
            25,
            95,
            36,
            7,
            61
        };
    }

    private static byte[] m3166() {
        return new byte[0];
    }

    private static byte[] m3167() {
        return new byte[0];
    }

    private static byte[] m3168() {
        return new byte[0];
    }

    private static byte[] m3169() {
        return new byte[]{
            -119,
            -88,
            8,
            40,
            86,
            95,
            40,
            74,
            28,
            69,
            114,
            2,
            123,
            80,
            89,
            17,
            81,
            122,
            32,
            104,
            11,
            15,
            118,
            63,
            68,
            35,
            28,
            39,
            96,
            112,
            11,
            83,
            33,
            14,
            8,
            8,
            63,
            13,
            89,
            57,
            14,
            126,
            113,
            44,
            30,
            114,
            112,
            49,
            57,
            111,
            5,
            42,
            53,
            26,
            83,
            116,
            124,
            48,
            44,
            71,
            63,
            56,
            33,
            15,
            104,
            24,
            48,
            46,
            66,
            7
        };
    }

    private static byte[] m3170() {
        return new byte[]{
            -119,
            -82,
            8,
            37,
            83,
            94,
            34,
            69,
            24,
            75,
            119,
            11,
            127,
            86,
            84,
            26,
            82,
            123,
            33,
            105,
            10,
            13,
            122,
            51,
            64,
            38,
            26,
            41,
            101,
            122,
            2,
            91
        };
    }

    private static int m3171(int par0, int par1) {
        return par0 ^ par1;
    }
}
