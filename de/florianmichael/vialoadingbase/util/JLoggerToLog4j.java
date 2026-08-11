package de.florianmichael.vialoadingbase.util;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.MessageFormat;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class JLoggerToLog4j extends Logger {
    private final org.apache.logging.log4j.Logger f1250;
    private static int f1251;
    private transient int f1252;
    private static String f1253 = ByteBuffer.wrap(m1071()).asCharBuffer().toString();
    private static String[] f1254 = new String[15];

    public JLoggerToLog4j(org.apache.logging.log4j.Logger par0) {
        super("logger", (String)var4);
        int var9 = 56312530 ^ 1285676601;
        
        String var3 = "logger";
        Object var4 = null;
        
        var9 = 1193708790 ^ var9;
        var9 = 321553408 ^ 1001623483 ^ Integer.parseInt("541399974");
        this.f1252 = 368735340 ^ f1251;
        var9 = 516908226 ^ var9;
        var9 = 1187350342 ^ var9;
        JLoggerToLog4j var5 = this;
        org.apache.logging.log4j.Logger var6 = par0;
        var5.f1250 = var6;
        var9 = 826864882 ^ var9;
    }

    @Override
    public void log(LogRecord par0) {
        int var9 = 2058648554 ^ 1497031040 ^ 1739684380;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 570360754) {
            var9 ^= 1031603599;
            JLoggerToLog4j var2 = this;
            LogRecord var3 = par0;
            Level var5 = var3.getLevel();
            LogRecord var4 = par0;
            String var6 = var4.getMessage();
            var2.log(var5, var6);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -904450101) {
                var9 = 1094655203 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -904450101) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (82103477 ^ var9)) {
                int var10000 = 1921300887 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1007695663
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1882605357 ^ var9)) {
                    var10000 = 617393782 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 570360754
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (464160964 ^ var9)) {
                        var10000 = 368697345 ^ var9;
                        throw new IOException();
                    }
                }
            }
        }
    }

    @Override
    public void log(Level par0, String par1) {
        int var28;
        label348: {
            label378: {
                label346: {
                    label345: {
                        label360: {
                            var28 = 1367845544 ^ 1335615401 ^ 1739684380;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -848791317) {
                                var28 ^= 721825592;
                                Level var3 = par0;
                                Level var4 = Level.FINE;
                                if (var3 == var4) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1789329110) {
                                        break label348;
                                    }

                                    var28 = 414461909 ^ var28;
                                    JLoggerToLog4j var5 = this;
                                    org.apache.logging.log4j.Logger var6 = var5.f1250;
                                    String var18 = par1;
                                    var6.debug(var18);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1358462850) {
                                        break label378;
                                    }

                                    var28 = m1072(var28, 2126556899);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 108100811) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var32) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                            case -1493366631:
                                                var28 = 559121161 ^ var28;
                                                break;
                                            case -369089726:
                                                var28 = 1221338738 ^ var28;
                                                break;
                                            default:
                                                throw new IOException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1402924848) {
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                                case 163551134:
                                                    var28 = 1923517283 ^ var28;
                                                    return;
                                                case 796836089:
                                                default:
                                                    break label346;
                                                case 1728850420:
                                                    return;
                                                case 2050773610:
                                            }
                                        }
                                    }
                                } else {
                                    label358: {
                                        label341:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                                case 2874604:
                                                    var28 ^= 1923905089;
                                                case 868965013:
                                                    break label341;
                                                case 935019701:
                                                default:
                                                    break label360;
                                                case 2115175463:
                                            }
                                        }

                                        Level var7 = par0;
                                        Level var19 = Level.WARNING;
                                        if (var7 == var19) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 3846945) {
                                                var28 = 963469204 ^ var28;
                                                JLoggerToLog4j var16 = this;
                                                org.apache.logging.log4j.Logger var17 = var16.f1250;
                                                String var25 = par1;
                                                var17.warn(var25);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -883929216) {
                                                    var28 = 543607491 ^ var28;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 243827518) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var30) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                                            case -932832871:
                                                                var28 = 615801247 ^ var28;
                                                                break;
                                                            case -181080456:
                                                                var28 = m1072(var28, 52313955);
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -305851040) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                        != -305851040
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                    != (1624658794 ^ var28)
                                                            );

                                                            int var54 = 306640548 ^ var28;
                                                            throw new IOException("double");
                                                        }
                                                    }

                                                    label285:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                                            case 160802453:
                                                                var28 = 2056391637 ^ var28;
                                                                return;
                                                            case 223658091:
                                                                break;
                                                            case 837970534:
                                                            default:
                                                                break label285;
                                                            case 947248245:
                                                                return;
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1493366631) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (650003129 ^ var28)
                                                        )
                                                     {
                                                        int var52 = 805425420 ^ var28;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -883929216
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                == (1958615761 ^ var28)) {
                                                            var52 = 1635223465 ^ var28;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                            break label345;
                                        }

                                        label333:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                                case 101019231:
                                                    break label333;
                                                case 235804518:
                                                    var28 ^= 1248284745;
                                                    break label333;
                                                case 1373839963:
                                                    break;
                                                case 2146406506:
                                                default:
                                                    break label345;
                                            }
                                        }

                                        Level var8 = par0;
                                        Level var20 = Level.SEVERE;
                                        if (var8 == var20) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 1392521579) {
                                                var28 = 1798468543 ^ var28;
                                                JLoggerToLog4j var9 = this;
                                                org.apache.logging.log4j.Logger var10 = var9.f1250;
                                                String var21 = par1;
                                                var10.error(var21);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 177450128) {
                                                    var28 = m1072(var28, 1413224740);

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 92645326) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var29) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                                            case -1418500686:
                                                                var28 = 1874971561 ^ var28;
                                                                break;
                                                            case 2137639722:
                                                                var28 = 1967300218 ^ var28;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -713213703) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                        != -713213703
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var28)
                                                                    != (676925090 ^ var28)
                                                            );

                                                            int var49 = 904785844 ^ var28;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var28 = 1569001062 ^ var28;
                                                        return;
                                                    }
                                                }
                                                break label378;
                                            }
                                            break label346;
                                        }

                                        label325:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var28)) {
                                                case 236609943:
                                                    var28 ^= 178136762;
                                                case 566259072:
                                                    break label325;
                                                case 1991215713:
                                                    break;
                                                case 2094507567:
                                                default:
                                                    break label358;
                                            }
                                        }

                                        Level var11 = par0;
                                        Level var22 = Level.INFO;
                                        if (var11 != var22) {
                                            var28 = m1072(var28, 799596825);
                                            JLoggerToLog4j var14 = this;
                                            org.apache.logging.log4j.Logger var15 = var14.f1250;
                                            String var24 = par1;
                                            var15.trace(var24);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 2058751090) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 2058751090) {
                                                    }
                                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (64317543 ^ var28));

                                                int var48 = 2121350488 ^ var28;
                                                throw new IOException("double");
                                            }

                                            var28 = 679241975 ^ var28;
                                            return;
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 133235899) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 133235899) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1881247163 ^ var28));

                                            int var47 = 1530696124 ^ var28;
                                            throw new IllegalAccessException("double");
                                        }

                                        var28 ^= 49027582;
                                        JLoggerToLog4j var12 = this;
                                        org.apache.logging.log4j.Logger var13 = var12.f1250;
                                        String var23 = par1;
                                        var13.info(var23);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 277990219) {
                                            var28 = m1072(var28, 812016684);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var28) != 264316609) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var31) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var28)) {
                                                    case -1818039766:
                                                        var28 = 1130739265 ^ var28;
                                                        break;
                                                    case 323726248:
                                                        var28 = 326671985 ^ var28;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -2003871712) {
                                                var28 = m1072(var28, 1983595133);
                                                return;
                                            }
                                            break label348;
                                        }
                                        break label360;
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -848791317) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (588211870 ^ var28)) {
                                    int var55 = 12290484 ^ var28;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -369089726
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (62990148 ^ var28)) {
                                        var55 = 1772377348 ^ var28;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1818039766
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (549500247 ^ var28)) {
                                            var55 = 1544703637 ^ var28;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1402924848
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1346290242 ^ var28)) {
                                                var55 = 1742560495 ^ var28;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -181080456) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (2144683634 ^ var28)) {
                                int var10000 = 1819230638 ^ var28;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 277990219
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (244637812 ^ var28)) {
                                    var10000 = 847652563 ^ var28;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 3846945) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1614833174 ^ var28)) {
                            int var50 = 755840981 ^ var28;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -1418500686
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (517860038 ^ var28)) {
                                var50 = 431972925 ^ var28;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1392521579) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != (1112882033 ^ var28));

                int var59 = 66102830 ^ var28;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != 1358462850) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1945614425 ^ var28)) {
                    int var60 = 171575575 ^ var28;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == 177450128
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (333155320 ^ var28)) {
                        var60 = 1971294404 ^ var28;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) != -1789329110) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1863509175 ^ var28)) {
                int var62 = 1491035090 ^ var28;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == -2003871712
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var28) == (1504986138 ^ var28)) {
                    var62 = 524746607 ^ var28;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void log(Level par0, String par1, Object par2) {
        int var39;
        label325: {
            label324: {
                label349: {
                    label322: {
                        label335: {
                            var39 = 281638972 ^ 1300447118 ^ 1739684380;
                            label311:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -673583759) {
                                var39 = 329144127 ^ var39;
                                Level var4 = par0;
                                Level var5 = Level.FINE;
                                if (var4 != var5) {
                                    var39 = 1738530663 ^ var39;
                                    Level var9 = par0;
                                    Level var21 = Level.WARNING;
                                    if (var9 == var21) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 2010492850) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 2010492850) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (1955710139 ^ var39));

                                            int var68 = 49362017 ^ var39;
                                            throw new IOException("double");
                                        }

                                        var39 = 2091680608 ^ var39;
                                        JLoggerToLog4j var18 = this;
                                        org.apache.logging.log4j.Logger var19 = var18.f1250;
                                        String var27 = par1;
                                        Object var31 = par2;
                                        var19.warn(var27, var31);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1833847631) {
                                            var39 = m1072(var39, 727812150);

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 14424161) {
                                                    throw null;
                                                }

                                                throw new IllegalAccessException();
                                            } catch (IllegalAccessException var36) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                    case -910297856:
                                                        var39 = 1935707053 ^ var39;
                                                        break;
                                                    case 511472763:
                                                        var39 = 161004418 ^ var39;
                                                        break;
                                                    default:
                                                        throw new RuntimeException("Error in hash");
                                                }
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 1387898987) {
                                                var39 = m1072(var39, 1066309569);
                                                return;
                                            }
                                            break label324;
                                        }
                                        break label349;
                                    }

                                    label305:
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                            case 151359094:
                                                var39 ^= 1994962631;
                                            case 856516131:
                                                break label305;
                                            case 1390481358:
                                            default:
                                                break label335;
                                            case 1885579035:
                                        }
                                    }

                                    Level var10 = par0;
                                    Level var22 = Level.SEVERE;
                                    if (var10 == var22) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1064298103) {
                                            var39 = 719682216 ^ var39;
                                            JLoggerToLog4j var16 = this;
                                            org.apache.logging.log4j.Logger var17 = var16.f1250;
                                            String var26 = par1;
                                            Object var30 = par2;
                                            var17.error(var26, var30);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1749300024) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -642956207) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (186046582 ^ var39)
                                                        )
                                                     {
                                                        int var59 = 853789426 ^ var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -330656702
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                == (1685661796 ^ var39)) {
                                                            var59 = 1912770437 ^ var39;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1749300024
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                    == (582138455 ^ var39)) {
                                                                var59 = 1047760459 ^ var39;
                                                                throw new RuntimeException("double");
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            label275:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                                    case 79653231:
                                                        var39 ^= 229260946;
                                                    case 1159226796:
                                                        break label275;
                                                    case 1334815541:
                                                    default:
                                                        break label325;
                                                    case 1661084645:
                                                }
                                            }

                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 214214392) {
                                                    throw null;
                                                }

                                                throw new RuntimeException();
                                            } catch (RuntimeException var35) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                    case -619796191:
                                                        var39 = 1749731911 ^ var39;
                                                        break;
                                                    case -85313448:
                                                        var39 = m1072(var39, 1282824296);
                                                        break;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1722221798) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1722221798) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                            != (1391495544 ^ var39)
                                                    );

                                                    int var58 = 32160263 ^ var39;
                                                    throw new RuntimeException("double");
                                                }

                                                var39 = 116571567 ^ var39;
                                                return;
                                            }
                                        }
                                        break label324;
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                            case 12069085:
                                            default:
                                                break label322;
                                            case 212000316:
                                                var39 ^= 1907892897;
                                            case 888076917:
                                                Level var11 = par0;
                                                Level var23 = Level.INFO;
                                                if (var11 != var23) {
                                                    var39 = m1072(var39, 945369494);
                                                    JLoggerToLog4j var14 = this;
                                                    org.apache.logging.log4j.Logger var15 = var14.f1250;
                                                    String var25 = par1;
                                                    Object var29 = par2;
                                                    var15.trace(var25, var29);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1885831117) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -1885831117
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                == (2030511008 ^ var39)) {
                                                                int var53 = 877183398 ^ var39;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                        == -1362291102
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39)
                                                                        == (924390490 ^ var39)) {
                                                                    var53 = 599868069 ^ var39;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var39 = 606778058 ^ var39;
                                                    return;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1297157250) {
                                                    break label322;
                                                }

                                                var39 = 1397377334 ^ var39;
                                                JLoggerToLog4j var12 = this;
                                                org.apache.logging.log4j.Logger var13 = var12.f1250;
                                                String var24 = par1;
                                                Object var28 = par2;
                                                var13.info(var24, var28);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -687651536) {
                                                    break label349;
                                                }

                                                var39 = m1072(var39, 2136050589);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 84463091) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var38) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                                        case -642956207:
                                                            var39 = m1072(var39, 1596122348);
                                                            break;
                                                        case 764352987:
                                                            var39 = 27701085 ^ var39;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 549086003) {
                                                    var39 = 835645098 ^ var39;
                                                    return;
                                                }
                                                break label335;
                                            case 496861438:
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1261130889) {
                                    break label325;
                                }

                                var39 = 175201033 ^ var39;
                                JLoggerToLog4j var7 = this;
                                org.apache.logging.log4j.Logger var8 = var7.f1250;
                                String var20 = par1;
                                Object var6 = par2;
                                var8.debug(var20, var6);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 413240513) {
                                    break label335;
                                }

                                label318:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var39)) {
                                        case 66519810:
                                            var39 ^= 2124243728;
                                        case 930004941:
                                            break label318;
                                        case 1878393819:
                                        default:
                                            break label311;
                                        case 1913930035:
                                    }
                                }

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var39) != 87708270) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var37) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var39)) {
                                        case -330656702:
                                            var39 = m1072(var39, 765055974);
                                            break;
                                        case 518075713:
                                            var39 ^= 1405921222;
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -2138829965) {
                                    var39 = 633938850 ^ var39;
                                    return;
                                }
                                break label324;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -673583759) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (503596693 ^ var39)) {
                                    int var10000 = 1355329439 ^ var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -910297856
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (741839364 ^ var39)) {
                                        var10000 = 1550113491 ^ var39;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 549086003) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1312224257 ^ var39)) {
                                int var51 = 1625252455 ^ var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 413240513
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (52727825 ^ var39)) {
                                    var51 = 1015037142 ^ var39;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1297157250) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != (373941043 ^ var39));

                    int var55 = 1354884076 ^ var39;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != -687651536) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1953610682 ^ var39)) {
                        int var62 = 474847821 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1833847631
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2060097616 ^ var39)) {
                            var62 = 794811988 ^ var39;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1387898987) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1041687890 ^ var39)) {
                    int var64 = 1077787209 ^ var39;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -1064298103
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1061728542 ^ var39)) {
                        var64 = 1386787228 ^ var39;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -2138829965
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1999964988 ^ var39)) {
                            var64 = 2001276356 ^ var39;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == 518075713
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (485027860 ^ var39)) {
                                var64 = 1766898102 ^ var39;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) != 1261130889) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (2068842463 ^ var39)) {
                int var56 = 608462234 ^ var39;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == -619796191
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var39) == (1036225323 ^ var39)) {
                    var56 = 1223134314 ^ var39;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void log(Level par0, String par1, Object[] par2) {
        int var11 = 1677071876 ^ 294047038 ^ 1739684380;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -1374877392) {
            var11 = 923975180 ^ var11;
            JLoggerToLog4j var4 = this;
            Level var5 = par0;
            String var6 = par1;
            Object[] var7 = par2;
            String var8 = MessageFormat.format(var6, var7);
            var4.log(var5, var8);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == 379124049) {
                var11 = 1922761759 ^ var11;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != 379124049) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (520351347 ^ var11)) {
                        int var14 = 2037617373 ^ var11;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == -2109679190
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) == (1749184376 ^ var11)) {
                            var14 = 845988929 ^ var11;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != -1374877392) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var11) != (17152275 ^ var11));

            int var10000 = 1428686831 ^ var11;
            throw new IOException("double");
        }
    }

    @Override
    public void log(Level par0, String par1, Throwable par2) {
        int var34 = 1820567775 ^ 740334856 ^ 1739684380;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 949124697) {
            label324: {
                label323: {
                    label343: {
                        var34 = 682500705 ^ var34;
                        Level var4 = par0;
                        Level var5 = Level.FINE;
                        if (var4 == var5) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 2112056656) {
                                var34 ^= 2004509795;
                                JLoggerToLog4j var18 = this;
                                org.apache.logging.log4j.Logger var19 = var18.f1250;
                                String var27 = par1;
                                Throwable var31 = par2;
                                var19.debug(var27, var31);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -969912757) {
                                    var34 = m1072(var34, 1090152419);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 217394509) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var37) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                            case -1042058927:
                                                var34 = 1552414123 ^ var34;
                                                break;
                                            case 1810872170:
                                                var34 = 700869996 ^ var34;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 635231243) {
                                        var34 = 1349067600 ^ var34;
                                        return;
                                    }
                                    break label324;
                                }
                            }
                        } else {
                            label344: {
                                var34 = m1072(var34, 2069694939);
                                Level var7 = par0;
                                Level var20 = Level.WARNING;
                                if (var7 == var20) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1492442229) {
                                        break label344;
                                    }

                                    var34 ^= 1787833935;
                                    JLoggerToLog4j var8 = this;
                                    org.apache.logging.log4j.Logger var9 = var8.f1250;
                                    String var21 = par1;
                                    Throwable var6 = par2;
                                    var9.warn(var21, var6);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -209038864) {
                                        label286:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                case 184246697:
                                                    var34 ^= 758227380;
                                                case 229688093:
                                                    break label286;
                                                case 646487607:
                                                    break;
                                                case 1536688004:
                                                default:
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1779450983) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                            != (1222822456 ^ var34)
                                                    );

                                                    int var56 = 1754795654 ^ var34;
                                                    throw new RuntimeException("double");
                                            }
                                        }

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 55442203) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var38) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                case -1710793647:
                                                    var34 = m1072(var34, 736035115);
                                                    break;
                                                case 1623277129:
                                                    var34 ^= 881315176;
                                                    break;
                                                default:
                                                    throw new IOException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -989899512) {
                                            var34 = 743264880 ^ var34;
                                            return;
                                        }
                                    }
                                } else {
                                    label342: {
                                        label317:
                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                case 41207419:
                                                    var34 ^= 775473475;
                                                    break label317;
                                                case 958727631:
                                                    break;
                                                case 1471660192:
                                                    break label317;
                                                case 1549490137:
                                                default:
                                                    break label342;
                                            }
                                        }

                                        Level var10 = par0;
                                        Level var22 = Level.SEVERE;
                                        if (var10 == var22) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -691181166) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -691181166) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (1179450085 ^ var34)
                                                );

                                                int var55 = 13084059 ^ var34;
                                                throw new RuntimeException("double");
                                            }

                                            var34 ^= 1803748298;
                                            JLoggerToLog4j var11 = this;
                                            org.apache.logging.log4j.Logger var12 = var11.f1250;
                                            String var23 = par1;
                                            Throwable var28 = par2;
                                            var12.error(var23, var28);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1965721663) {
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                        case 262111834:
                                                            var34 ^= 990745742;
                                                        case 544634895:
                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)
                                                                    != 67701523) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var35) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                                    case 204107480:
                                                                        var34 = 983888551 ^ var34;
                                                                        break;
                                                                    case 1387910064:
                                                                        var34 = 829850890 ^ var34;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -653394975) {
                                                                var34 = 267585453 ^ var34;
                                                                return;
                                                            }
                                                            break label324;
                                                        case 1040281974:
                                                        default:
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                        != -1710793647
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                    != (896635955 ^ var34)
                                                            );

                                                            int var54 = 449982579 ^ var34;
                                                            throw new RuntimeException("double");
                                                        case 1595139254:
                                                    }
                                                }
                                            }
                                            break label343;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                case 386377:
                                                    var34 ^= 1259210735;
                                                case 1855361433:
                                                    Level var13 = par0;
                                                    Level var24 = Level.INFO;
                                                    if (var13 == var24) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1900194072) {
                                                            break label323;
                                                        }

                                                        var34 ^= 110314749;
                                                        JLoggerToLog4j var16 = this;
                                                        org.apache.logging.log4j.Logger var17 = var16.f1250;
                                                        String var26 = par1;
                                                        Throwable var30 = par2;
                                                        var17.info(var26, var30);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1171820288) {
                                                            var34 = 637081939 ^ var34;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)
                                                                    != 38813139) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var36) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                                    case -1779450983:
                                                                        var34 = m1072(var34, 284652049);
                                                                        break;
                                                                    case -704249934:
                                                                        var34 = 2022324884 ^ var34;
                                                                        break;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 307505937) {
                                                                break label323;
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                                    case 40910887:
                                                                        var34 = 379076019 ^ var34;
                                                                        return;
                                                                    case 194344433:
                                                                        break;
                                                                    case 526198529:
                                                                        return;
                                                                    case 2012663434:
                                                                    default:
                                                                        break label323;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        label296:
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                                case 43109083:
                                                                    var34 ^= 1313061986;
                                                                    break label296;
                                                                case 608631144:
                                                                default:
                                                                    break label343;
                                                                case 1436448410:
                                                                    break;
                                                                case 1937535352:
                                                                    break label296;
                                                            }
                                                        }

                                                        JLoggerToLog4j var14 = this;
                                                        org.apache.logging.log4j.Logger var15 = var14.f1250;
                                                        String var25 = par1;
                                                        Throwable var29 = par2;
                                                        var15.trace(var25, var29);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -56576518) {
                                                            var34 = 1799794286 ^ var34;
                                                            return;
                                                        }
                                                    }
                                                case 792662303:
                                                default:
                                                    break label344;
                                                case 1409561700:
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -989899512) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (964342924 ^ var34)) {
                                        int var57 = 1534360493 ^ var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -209038864
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (659751028 ^ var34)) {
                                            var57 = 1560329655 ^ var34;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1492442229) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (368420189 ^ var34)) {
                                int var59 = 1645042358 ^ var34;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -969912757
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1763456082 ^ var34)) {
                                    var59 = 2003334149 ^ var34;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1500133751
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (891355328 ^ var34)) {
                                        var59 = 1322956787 ^ var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 204107480
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1366254722 ^ var34)) {
                                            var59 = 1087056789 ^ var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -56576518
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1521432766 ^ var34)) {
                                                var59 = 1624961660 ^ var34;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1810872170
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1546427560 ^ var34)
                                                    )
                                                 {
                                                    var59 = 1865632278 ^ var34;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1171820288
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                            == (1530501189 ^ var34)) {
                                                        var59 = 524509230 ^ var34;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 2112056656
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                == (1829647661 ^ var34)) {
                                                            var59 = 1834969320 ^ var34;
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

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1042058927) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (678844850 ^ var34)) {
                            int var52 = 1255998900 ^ var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1965721663
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (561584388 ^ var34)) {
                                var52 = 218286485 ^ var34;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 307505937) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1501170062 ^ var34)) {
                        int var49 = 498899182 ^ var34;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1623277129
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (779448224 ^ var34)) {
                            var49 = 995815905 ^ var34;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1900194072
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (239502300 ^ var34)) {
                                var49 = 479452151 ^ var34;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -653394975) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1145822574 ^ var34)) {
                    int var67 = 730637576 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 635231243
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (676853026 ^ var34)) {
                        var67 = 84482812 ^ var34;
                        throw new IOException("double");
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 949124697) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1238665815 ^ var34)) {
                    int var10000 = 1549673571 ^ var34;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -704249934
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1740005458 ^ var34)) {
                        var10000 = 940929915 ^ var34;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    static {
        f1254[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f1254[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f1254[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f1254[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f1254[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f1254[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f1254[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f1254[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f1254[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f1254[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f1254[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f1254[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f1254[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f1254[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f1254[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-4816479166121382737L).nextInt();
        f1251 = 1874073721 ^ var3;
    }

    public static String csebqmhdih(byte[] par0, int par1) {
        int var2 = par1;
        String var13 = Integer.toString(var2);
        byte[] var14 = var13.getBytes();
        byte[] var8 = var14;
        byte[] var15 = par0;
        byte var3 = 0;
        byte var16 = var15[var3];
        short var36 = 255;
        int var17 = var16 & var36;
        byte var37 = 24;
        int var18 = var17 << var37;
        byte[] var38 = par0;
        byte var4 = 1;
        byte var39 = var38[var4];
        short var68 = 255;
        int var40 = var39 & var68;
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
        int var24 = var23 & var50;
        byte var51 = 24;
        int var25 = var24 << var51;
        byte[] var52 = par0;
        byte var75 = 5;
        byte var53 = var52[var75];
        short var76 = 255;
        int var54 = var53 & var76;
        byte var77 = 16;
        int var55 = var54 << var77;
        int var26 = var25 | var55;
        byte[] var56 = par0;
        byte var78 = 6;
        byte var57 = var56[var78];
        short var79 = 255;
        int var58 = var57 & var79;
        byte var80 = 8;
        int var59 = var58 << var80;
        int var27 = var26 | var59;
        byte[] var60 = par0;
        byte var81 = 7;
        byte var61 = var60[var81];
        short var82 = 255;
        int var62 = var61 & var82;
        int var28 = var27 | var62;
        int var10 = var28;
        String var29 = f1253;
        int var63 = var10;
        int var83 = var10;
        int var5 = var9;
        int var84 = var83 + var5;
        String var30 = var29.substring(var63, var84);
        Charset var64 = StandardCharsets.UTF_16BE;
        byte[] var31 = var30.getBytes(var64);
        byte[] var11 = var31;
        byte var32 = 0;
        int var12 = var32;

        while (true) {
            int var33 = var12;
            byte[] var65 = var11;
            int var66 = var65.length;
            if (var33 >= var66) {
                byte[] var85 = var11;
                Charset var89 = StandardCharsets.UTF_16BE;
                return new String(var85, var89);
            }

            byte[] var35 = var11;
            int var67 = var12;
            byte var86 = var35[var67];
            byte[] var90 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var91 = var90[var92];
            int var87 = var86 ^ var91;
            byte var88 = (byte)var87;
            var35[var67] = var88;
            var12++;
        }
    }

    private static byte[] m1071() {
        return new byte[0];
    }

    private static int m1072(int par0, int par1) {
        return par1 ^ par0;
    }
}
