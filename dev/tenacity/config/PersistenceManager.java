package dev.tenacity.config;
import dev.tenacity.Client;

import dev.tenacity.config.ConfigManager;
import dev.tenacity.config.DragManager;
import dev.tenacity.ui.altmanager.helpers.AltManagerUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class PersistenceManager {
    private static final long f714 = 3000L;
    private static boolean f715;
    private static boolean f716;
    private static boolean f717;
    private static long f718;
    private static long f719;
    private static long f720;
    private static int f721;
    private transient int f722;
    private static String f723 = ByteBuffer.wrap(m511()).asCharBuffer().toString();
    private static String[] f724 = new String[15];

    public PersistenceManager() {
        super();
        int var4 = 801957275 ^ 2128396274;
        
        
        var4 = m512(var4, 1969920001);
        var4 = 1557352276 ^ 357888202 ^ Integer.parseInt("1845329398");
        this.f722 = 876559365 ^ f721;
        var4 = 224078092 ^ var4;
    }

    public static synchronized void markConfigDirty() {
        int var5 = 2040369328 ^ 292730830 ^ 1952221268;
        var5 = 90145566 ^ var5;
        long var0 = System.currentTimeMillis();
        f718 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -815701600) {
            var5 = 544905366 ^ var5;
            byte var2 = (byte)(966177955 ^ var5);
            f715 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -860510959) {
                var5 = 1711787883 ^ var5;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -860510959) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != (1180008427 ^ var5));

                int var10 = 774698093 ^ var5;
                throw new IOException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -57942454) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1046622913 ^ var5)) {
                    int var10000 = 1155125539 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -815701600
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1794121459 ^ var5)) {
                        var10000 = 1927234532 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static synchronized void markDragDirty() {
        int var5 = 1136682705 ^ 2064083377 ^ 1952221268;
        var5 = 173245096 ^ var5;
        long var0 = System.currentTimeMillis();
        f719 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 910175458) {
            var5 ^= 1285110834;
            byte var2 = (byte)(173095343 ^ var5);
            f716 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1384762736) {
                var5 = 175951322 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 910175458) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1221513211 ^ var5)) {
                int var10000 = 1042653834 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1384762736
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (673841592 ^ var5)) {
                    var10000 = 887580031 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public static synchronized void markAltsDirty() {
        int var5 = 712318387 ^ 506876087 ^ 1952221268;
        var5 = 152794664 ^ var5;
        long var0 = System.currentTimeMillis();
        f720 = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1210424258) {
            var5 ^= 588808119;
            byte var2 = (byte)(1780272334 ^ var5);
            f717 = (var2 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1357276795) {
                var5 = 6377591 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1408034243) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1642293461 ^ var5)) {
                int var10000 = 542968940 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1210424258
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1188773008 ^ var5)) {
                    var10000 = 1789649704 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1357276795
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (157734184 ^ var5)) {
                        var10000 = 616700044 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static synchronized void tick() {
        int var36;
        label138: {
            label146: {
                var36 = 207725840 ^ 1007613026 ^ 1952221268;
                var36 = 904165164 ^ var36;
                long var0 = System.currentTimeMillis();
                long var4 = var0;
                label118:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1900187565) {
                    var36 ^= 857584795;
                    byte var6 = (byte)((f715) ? 1 : 0);
                    if (var6 != (1120541329 ^ var36)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 374396042) {
                            break label118;
                        }

                        var36 ^= 1919539397;
                        long var7 = var4;
                        long var2 = f718;
                        long var9 = var7 - var2;
                        long var24 = 3000L;
                        long var51;
                        int var11 = (var51 = var9 - var24) == 0L ? 0 : (var51 < 0L ? -1 : 1);
                        if (var11 >= (816038484 ^ var36)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -2061626719) {
                                break label118;
                            }

                            var36 ^= 1778925198;
                            m508();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -715135278) {
                                break label138;
                            }

                            var36 ^= 1332418790;
                        } else {
                            label131:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                    case 219356297:
                                        break;
                                    case 238909473:
                                        var36 ^= 627254888;
                                    case 307140302:
                                        break label131;
                                    case 433174571:
                                    default:
                                        break label138;
                                }
                            }
                        }
                    } else {
                        label125:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var36)) {
                                case 23581106:
                                    var36 ^= 1460338349;
                                    break label125;
                                case 377593839:
                                default:
                                    break label118;
                                case 427601376:
                                    break;
                                case 2014065269:
                                    break label125;
                            }
                        }
                    }

                    byte var12 = (byte)((f716) ? 1 : 0);
                    if (var12 != (364962876 ^ var36)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -1375264288) {
                            break label118;
                        }

                        var36 ^= 722124655;
                        long var13 = var4;
                        long var26 = f719;
                        long var15 = var13 - var26;
                        long var28 = 3000L;
                        long var52;
                        int var17 = (var52 = var15 - var28) == 0L ? 0 : (var52 < 0L ? -1 : 1);
                        if (var17 >= (1053449043 ^ var36)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -162342247) {
                                break label138;
                            }

                            var36 = 1854072953 ^ var36;
                            m509();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -2109367982) {
                                break label146;
                            }

                            var36 = 1884847779 ^ var36;
                        } else {
                            var36 ^= 517641946;
                        }
                    } else {
                        var36 ^= 902834613;
                    }

                    byte var18 = (byte)((f717) ? 1 : 0);
                    if (var18 == (537972105 ^ var36)) {
                        var36 = 1631048972 ^ var36;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 8809545) {
                        var36 = 1608943935 ^ var36;
                        long var19 = var4;
                        long var30 = f720;
                        long var21 = var19 - var30;
                        long var32 = 3000L;
                        long var53;
                        int var23 = (var53 = var21 - var32) == 0L ? 0 : (var53 < 0L ? -1 : 1);
                        if (var23 < (2146845878 ^ var36)) {
                            var36 = m512(var36, 1053908019);
                            return;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -5102157) {
                            break label146;
                        }

                        var36 = 1339281771 ^ var36;
                        m510();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -2127778071) {
                            var36 = 1895992664 ^ var36;
                            return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != 374396042) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (448682154 ^ var36)) {
                        int var42 = 1219587638 ^ var36;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -2127778071
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (606224161 ^ var36)) {
                            var42 = 1419213379 ^ var36;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1900187565
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1723672651 ^ var36)) {
                                var42 = 405687127 ^ var36;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 8809545
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1165083583 ^ var36)) {
                                    var42 = 347372412 ^ var36;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -2061626719
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (765013915 ^ var36)) {
                                        var42 = 1012691977 ^ var36;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == 154715178
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (734873989 ^ var36)) {
                                            var42 = 1321722778 ^ var36;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -1375264288
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (540758705 ^ var36)) {
                                                var42 = 1738114902 ^ var36;
                                                throw new RuntimeException();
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -2109367982) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1434664867 ^ var36)) {
                    int var49 = 1808461947 ^ var36;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -5102157
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (218394546 ^ var36)) {
                        var49 = 1883980301 ^ var36;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) != -715135278) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (1384306789 ^ var36)) {
                int var10000 = 40400368 ^ var36;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == -162342247
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var36) == (2079453893 ^ var36)) {
                    var10000 = 1570631492 ^ var36;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public static synchronized void flushDirty() {
        int var6;
        label91: {
            var6 = 16864446 ^ 464037019 ^ 1952221268;
            var6 = 1158908114 ^ var6;
            byte var0 = (byte)((f715) ? 1 : 0);
            if (var0 != (736555171 ^ var6)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1597474073) {
                    break label91;
                }

                var6 = 140136566 ^ var6;
                m508();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 501548713) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 501548713) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (1904375586 ^ var6));

                    int var10000 = 1560379610 ^ var6;
                    throw new RuntimeException("double");
                }

                var6 = 43853251 ^ var6;
            } else {
                var6 = 180843957 ^ var6;
            }

            label93: {
                byte var1 = (byte)((f716) ? 1 : 0);
                if (var1 != (555844886 ^ var6)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 151791793) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 151791793) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != (236399972 ^ var6));

                        int var12 = 1216474410 ^ var6;
                        throw new RuntimeException("double");
                    }

                    var6 = 787498575 ^ var6;
                    m509();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 2123242184) {
                        break label93;
                    }

                    var6 ^= 1230311320;
                } else {
                    var6 = m512(var6, 1738885591);
                }

                byte var2 = (byte)((f717) ? 1 : 0);
                if (var2 == (1183108289 ^ var6)) {
                    var6 = m512(var6, 934047395);
                    return;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 874931722) {
                    var6 = 654272967 ^ var6;
                    m510();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 64825395) {
                        var6 = 290654052 ^ var6;
                        return;
                    }
                    break label91;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 874931722) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (932368228 ^ var6)) {
                    int var13 = 184519893 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 2123242184
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (65378628 ^ var6)) {
                        var13 = 1508068604 ^ var6;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1991961837) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1974276506 ^ var6)) {
                int var15 = 872212398 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 64825395
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1087228638 ^ var6)) {
                    var15 = 1493138904 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1597474073
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1018034569 ^ var6)) {
                        var15 = 22458800 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public static synchronized void saveAltsNow() {
        int var3 = 1340207014 ^ 469740899 ^ 1952221268;
        var3 = 2052348499 ^ var3;
        m510();
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == -793475566) {
            var3 = 1646174501 ^ var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) != -1069445319) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1654605008 ^ var3)) {
                    int var10000 = 1794028307 ^ var3;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == -793475566
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3) == (1200242174 ^ var3)) {
                        var10000 = 1695064744 ^ var3;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    private static void m508() {
        int var8 = 365541387 ^ 1038481697 ^ 1952221268;
        var8 = 246453625 ^ var8;
        Client var0 = Client.INSTANCE;
        ConfigManager var1 = var0.getConfigManager();
        if (var1 == null) {
            var8 = m512(var8, 265690320);
        } else if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1778196422) {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1778196422) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (601668017 ^ var8));

            int var18 = 447766824 ^ var8;
            throw new RuntimeException("double");
        } else {
            var8 = 791411018 ^ var8;
            Client var2 = Client.INSTANCE;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -279106965) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -279106965) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1301833287 ^ var8));

                int var17 = 1611013165 ^ var8;
                throw new IOException("double");
            } else {
                var8 = 210036173 ^ var8;
                ConfigManager var3 = var2.getConfigManager();
                byte var4 = var3.saveDefaultConfig();
                if (var4 != (1903116416 ^ var8)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1954937853) {
                        var8 ^= 480292430;
                        byte var5 = (byte)(1842343630 ^ var8);
                        f715 = (var5 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1853847155) {
                            var8 = 819572249 ^ var8;
                            return;
                        }
                    }
                } else {
                    label66:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                            case 197655959:
                                var8 = 746127447 ^ var8;
                                return;
                            case 791868397:
                                break;
                            case 862185088:
                            default:
                                break label66;
                            case 1169446362:
                                return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1853847155) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (125895725 ^ var8)) {
                        int var10000 = 68706110 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1954937853
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1172268550 ^ var8)) {
                            var10000 = 1192638949 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -390986054
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (587319263 ^ var8)) {
                                var10000 = 943305025 ^ var8;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }
    }

    private static void m509() {
        int var4 = 1353060447 ^ 420628545 ^ 1952221268;
        var4 = 886052182 ^ var4;
        byte var0 = DragManager.saveDragData();
        if (var0 != (154715420 ^ var4)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1237723360) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1237723360) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1715954921 ^ var4));

                int var10 = 925940913 ^ var4;
                throw new IOException("double");
            }

            var4 = 697448681 ^ var4;
            byte var1 = (byte)(548077045 ^ var4);
            f716 = (var1 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 89649065) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 89649065) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (2138915309 ^ var4)) {
                        int var10000 = 1395329244 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1614955688
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1592878594 ^ var4)) {
                            var10000 = 1425602856 ^ var4;
                            throw new RuntimeException();
                        }
                    }
                }
            }

            var4 = 861751966 ^ var4;
        } else {
            var4 = 449802871 ^ var4;
        }
    }

    private static void m510() {
        int var4 = 654608945 ^ 1537266869 ^ 1952221268;
        var4 = 519535045 ^ var4;
        byte var0 = AltManagerUtils.saveAlts();
        if (var0 != (370126613 ^ var4)) {
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1333954392) {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1333954392) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1365876022 ^ var4));

                int var10 = 1314905472 ^ var4;
                throw new RuntimeException("double");
            }

            var4 = 462404442 ^ var4;
            byte var1 = (byte)(226497615 ^ var4);
            f717 = (var1 != 0);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != 1811980920) {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1011103750) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1585570962 ^ var4)) {
                        int var10000 = 994797126 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == 1811980920
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (692261541 ^ var4)) {
                            var10000 = 1223249695 ^ var4;
                            throw new IOException();
                        }
                    }
                }
            }

            var4 = 1442278576 ^ var4;
        } else {
            var4 = 1316542442 ^ var4;
        }
    }

    static {
        f724[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f724[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f724[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
        f724[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
        f724[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
        f724[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
        f724[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
        f724[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f724[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f724[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
        f724[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
        f724[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
        f724[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
        f724[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f724[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
        int var3 = new Random(3779779640015275671L).nextInt();
        f721 = -1303183634 ^ var3;
    }

    public static String ikkbfxvims(byte[] par0, int par1) {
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
        String var29 = f723;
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

    private static byte[] m511() {
        return new byte[0];
    }

    private static int m512(int par0, int par1) {
        return par1 ^ par0;
    }
}
