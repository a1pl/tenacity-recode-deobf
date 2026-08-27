package dev.tenacity.utils.misc;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.logging.Level;
import net.java.games.input.Component;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;
import net.java.games.input.Mouse;
import net.java.games.input.Controller.Type;
import org.apache.logging.log4j.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public final class RawMouseUtil {
    private static final Mouse[] f1398;
    private static final long f1399 = 1L;
    private Object f1400;
    private AtomicLong f1401;
    private Consumer<String> f1402;
    private Thread f1403;
    private volatile Mouse[] f1404;
    private volatile boolean f1405;
    private volatile boolean f1406;
    private volatile boolean f1407;
    private static int f1408;
    private transient int f1409;
    private static String f1410 = ByteBuffer.wrap(m1200()).asCharBuffer().toString();
    private static String[] f1411 = new String[13];

    public RawMouseUtil(Consumer<String> par0) {
        super();
        int var23 = 457188426 ^ 18826898;
        
        
        var23 = 664177714 ^ var23;
        var23 = 1750547686 ^ 531072084 ^ Integer.parseInt("1245271640");
        this.f1409 = 1864873946 ^ f1408;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var23)) {
                case 129434412:
                    var23 ^= 1071288263;
                case 1561193767:
                    var23 = 1316945533 ^ var23;
                    RawMouseUtil var6 = this;
                    Object var3 = new Object();
                    var6.f1400 = var3;
                    var23 = 92627647 ^ var23;
                    RawMouseUtil var7 = this;
                    AtomicLong var14 = new AtomicLong();
                    var7.f1401 = var14;
                    var23 = 804949962 ^ var23;
                    RawMouseUtil var8 = this;
                    Mouse[] var15 = f1398;
                    var8.f1404 = var15;
                    var23 = 928542916 ^ var23;
                    RawMouseUtil var9 = this;
                    boolean var16 = true;
                    var9.f1407 = var16;
                    var23 = 1006522224 ^ var23;
                    RawMouseUtil var10 = this;
                    Consumer var17 = par0;
                    var10.f1402 = var17;
                    var23 = 1506094827 ^ var23;
                    RawMouseUtil var11 = this;
                    RawMouseUtil var4 = this;
                    Runnable var20 = var4::m1173;
                    String var5 = "Tenacity Raw Mouse Poller";
                    Thread var18 = new Thread(var20, var5);
                    var11.f1403 = var18;
                    var23 = 1204531525 ^ var23;
                    RawMouseUtil var12 = this;
                    Thread var13 = var12.f1403;
                    boolean var19 = true;
                    var13.setDaemon(var19);
                    var23 = 682378332 ^ var23;
                    return;
                case 1316978902:
                    break;
                case 1914018551:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public void setActive(boolean par0) {
        Throwable var5;
        label264: {
            int var24;
            label258: {
                label230: {
                    label229: {
                        label228: {
                            var24 = 2044638573 ^ 1596165235 ^ 1290872830;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1348531971) {
                                var24 = 371152055 ^ var24;
                                RawMouseUtil var2 = this;
                                var2.clearDeltas();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -526757189) {
                                    break label228;
                                }

                                var24 = 2011784348 ^ var24;
                                RawMouseUtil var6 = this;
                                byte var3 = (byte)((par0) ? 1 : 0);
                                var6.f1405 = (var3 != 0);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1607562840) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 977417795) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (975247951 ^ var24)) {
                                            int var46 = 1675974509 ^ var24;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1607562840
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1428281499 ^ var24)) {
                                                var46 = 1755078299 ^ var24;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -824610639
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (283036894 ^ var24)) {
                                                    var46 = 1995733708 ^ var24;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                var24 = 480083359 ^ var24;
                                byte var7 = (byte)((par0) ? 1 : 0);
                                if (var7 != (392647508 ^ var24)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1153787232) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1153787232) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1730963604 ^ var24));

                                        int var34 = 109239934 ^ var24;
                                        throw new IllegalAccessException("double");
                                    }

                                    var24 = 768349070 ^ var24;
                                    RawMouseUtil var8 = this;
                                    var8.m1172();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -715520303) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -715520303) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1921189285 ^ var24));

                                        int var10000 = 353473801 ^ var24;
                                        throw new RuntimeException("double");
                                    }

                                    var24 = 1232538382 ^ var24;
                                    RawMouseUtil var9 = this;
                                    Mouse[] var10 = var9.f1404;
                                    int var11 = var10.length;
                                    if (var11 == (1943817172 ^ var24)) {
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1629331805) {
                                            break label228;
                                        }

                                        var24 = 1745961947 ^ var24;
                                        RawMouseUtil var12 = this;
                                        byte var21 = (byte)(466421774 ^ var24);
                                        var12.f1407 = (var21 != 0);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -563593096) {
                                            break label230;
                                        }

                                        var24 ^= 1025406126;
                                    } else {
                                        var24 = m1201(var24, 1427060597);
                                    }
                                } else {
                                    var24 = 833892341 ^ var24;
                                }

                                RawMouseUtil var13 = this;
                                Object var14 = var13.f1400;
                                Object var4 = var14;
                                synchronized (var14){} // $VF: monitorenter 
                                label224:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 916186377) {
                                    var24 ^= 2005670349;

                                    try {
                                        RawMouseUtil var15 = this;
                                        Object var16 = var15.f1400;
                                        var16.notifyAll();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1963250846) {
                                            break label224;
                                        }

                                        var24 ^= 996178250;
                                        Object var17 = var4;
                                        // $VF: monitorexit
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1375265075) {
                                            break label229;
                                        }

                                        var24 ^= 75897019;
                                    } catch (Throwable var27) {
                                        Throwable var35 = var27;
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                                            case -1963250846:
                                                var24 ^= 1174261876;
                                                break;
                                            case 1375265075:
                                                var24 ^= 2124261694;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        while (true) {
                                            try {
                                                Throwable var18 = var35;
                                                var5 = var18;
                                                Object var19 = var4;
                                                // $VF: monitorexit
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1525307200) {
                                                    var24 ^= 1441386153;
                                                    break label264;
                                                }
                                                break label224;
                                            } catch (Throwable var26) {
                                                var35 = var26;
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                                                    case -1525307200:
                                                        var24 = m1201(var24, 0);
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1976050923) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1976050923) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (268678409 ^ var24));

                                        int var38 = 1748495479 ^ var24;
                                        throw new IllegalAccessException("double");
                                    }

                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var24)) {
                                            case 109450825:
                                                var24 ^= 1466051211;
                                                break label258;
                                            case 219578178:
                                            default:
                                                break label230;
                                            case 1014627971:
                                                break;
                                            case 1291683331:
                                                break label258;
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1348531971) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (620401862 ^ var24)) {
                                    int var41 = 59264538 ^ var24;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1963250846
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (698980494 ^ var24)) {
                                        var41 = 1173177104 ^ var24;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 916186377
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1190280374 ^ var24)) {
                                            var41 = 98869707 ^ var24;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 173792650
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1936314892 ^ var24)) {
                                                var41 = 1865950858 ^ var24;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1525307200
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (458925811 ^ var24)) {
                                                    var41 = 1617316931 ^ var24;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -1629331805) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (415028645 ^ var24)) {
                                int var49 = 587056180 ^ var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -526757189
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1500714837 ^ var24)) {
                                    var49 = 1726092795 ^ var24;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1375265075) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (936304744 ^ var24)) {
                            int var39 = 1639080978 ^ var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 597584440
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1613901592 ^ var24)) {
                                var39 = 1568113484 ^ var24;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -563593096) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1848914075 ^ var24));

                int var36 = 179168765 ^ var24;
                throw new IOException("double");
            }

            try {
                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var24) != 1609873) {
                    throw null;
                }

                throw new IllegalAccessException();
            } catch (IllegalAccessException var25) {
                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var24)) {
                    case -824610639:
                        var24 = m1201(var24, 457676753);
                        break;
                    case 977417795:
                        var24 = m1201(var24, 1171586831);
                        break;
                    default:
                        throw new RuntimeException("Error in hash");
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 350604857) {
                    var24 = m1201(var24, 653227136);
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 350604857) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (1902815203 ^ var24));

                int var37 = 977574930 ^ var24;
                throw new RuntimeException("double");
            }
        }

        Throwable var20 = var5;
        throw var20;
    }

    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    public void requestRescan() {
        int var22;
        label165: {
            label164: {
                var22 = 6313020 ^ 597451358 ^ 1290872830;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2020117731) {
                    var22 = 396727228 ^ var22;
                    RawMouseUtil var1 = this;
                    var1.clearDeltas();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -985394941) {
                        break label164;
                    }

                    var22 = 2140209004 ^ var22;
                    RawMouseUtil var5 = this;
                    Mouse[] var2 = f1398;
                    var5.f1404 = var2;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 969140832) {
                        var22 = 200556176 ^ var22;
                        RawMouseUtil var6 = this;
                        byte var15 = (byte)(214713309 ^ var22);
                        var6.f1407 = (var15 != 0);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1717706464) {
                            break label164;
                        }

                        var22 ^= 776972969;
                        RawMouseUtil var7 = this;
                        Object var8 = var7.f1400;
                        Object var3 = var8;
                        synchronized (var8){} // $VF: monitorenter 
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 337595305) {
                            break label164;
                        }

                        var22 ^= 86730656;

                        try {
                            RawMouseUtil var9 = this;
                            Object var10 = var9.f1400;
                            var10.notifyAll();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1027897001) {
                                break label165;
                            }

                            var22 ^= 1203958646;
                            Object var11 = var3;
                            // $VF: monitorexit
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 55831835) {
                                break label164;
                            }

                            var22 ^= 1072807080;
                        } catch (Throwable var21) {
                            Throwable var28 = var21;
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                case 55831835:
                                    var22 = 901359598 ^ var22;
                                    break;
                                case 1027897001:
                                    var22 = 1920685208 ^ var22;
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            Throwable var4;
                            while (true) {
                                try {
                                    Throwable var12 = var28;
                                    var4 = var12;
                                    Object var13 = var3;
                                    // $VF: monitorexit
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1365323158) {
                                        var22 ^= 2134485572;
                                        break;
                                    }
                                } catch (Throwable var19) {
                                    var28 = var19;
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                        case -1365323158:
                                            var22 = m1201(var22, 0);
                                            continue;
                                        default:
                                            throw new IOException("Error in hash");
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1365323158) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1587859025 ^ var22));

                                int var29 = 1647225944 ^ var22;
                                throw new IOException("double");
                            }

                            Throwable var14 = var4;
                            throw var14;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -52557734) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -52557734) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (65926136 ^ var22));

                            int var30 = 336802295 ^ var22;
                            throw new RuntimeException("double");
                        }

                        var22 = 782526859 ^ var22;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22) != 191571783) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var20) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                case -1979890685:
                                    var22 = 326825533 ^ var22;
                                    break;
                                case 726028003:
                                    var22 = 120428385 ^ var22;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 304805355) {
                            var22 = m1201(var22, 786514959);
                            return;
                        }
                        break label164;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1979890685) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1910537499 ^ var22)) {
                        int var10000 = 1080065161 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 969140832
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1917810470 ^ var22)) {
                            var10000 = 1626181573 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2020117731
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1217567956 ^ var22)) {
                                var10000 = 574285936 ^ var22;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1696650642) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (909812213 ^ var22)) {
                    int var32 = 1682272876 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1717706464
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1934995280 ^ var22)) {
                        var32 = 1799471783 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 304805355
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (673933908 ^ var22)) {
                            var32 = 733392693 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 337595305
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (275312117 ^ var22)) {
                                var32 = 1754387210 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 55831835
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (488238946 ^ var22)) {
                                    var32 = 1544113289 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -985394941
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (745285282 ^ var22)) {
                                        var32 = 1094139643 ^ var22;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1027897001) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (2021941268 ^ var22));

        int var31 = 415869525 ^ var22;
        throw new IOException("double");
    }

    public boolean isReady() {
        int var15;
        label132: {
            label145: {
                label139: {
                    var15 = 1308832276 ^ 1822887127 ^ 1290872830;
                    label128:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1923664363) {
                        var15 = 762126954 ^ var15;
                        RawMouseUtil var1 = this;
                        byte var2 = (byte)((var1.f1405) ? 1 : 0);
                        if (var2 != (1127758679 ^ var15)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 432134842) {
                                break label145;
                            }

                            var15 = 1701514442 ^ var15;
                            RawMouseUtil var3 = this;
                            Thread var4 = var3.f1403;
                            byte var5 = (byte)((var4.isAlive()) ? 1 : 0);
                            if (var5 != (642987933 ^ var15)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 848936169) {
                                    break label132;
                                }

                                var15 = 269937086 ^ var15;
                                RawMouseUtil var6 = this;
                                Mouse[] var7 = var6.f1404;
                                int var8 = var7.length;
                                if (var8 > (910548515 ^ var15)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1305546471) {
                                        break label145;
                                    }

                                    var15 = 367006674 ^ var15;
                                    byte var9 = (byte)(598068720 ^ var15);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 489582473) {
                                        var15 = 638513742 ^ var15;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 89165416) {
                                                throw null;
                                            }

                                            throw new IllegalAccessException();
                                        } catch (IllegalAccessException var13) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                                                case -630334405:
                                                    var15 = 186132274 ^ var15;
                                                    break;
                                                case 760872440:
                                                    var15 = m1201(var15, 1979622154);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -2102598229) {
                                            break label132;
                                        }

                                        while (true) {
                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                                                case 161853387:
                                                    var15 = 1317278551 ^ var15;
                                                    return (var9 != 0);
                                                case 647564187:
                                                default:
                                                    break label139;
                                                case 1892029711:
                                                    return (var9 != 0);
                                                case 2057386249:
                                            }
                                        }
                                    }
                                    break label128;
                                }

                                var15 = 1128789446 ^ var15;
                            } else {
                                var15 ^= 1397824632;
                            }
                        } else {
                            var15 = m1201(var15, 909775026);
                        }

                        byte var27 = (byte)(1963076581 ^ var15);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1475256533) {
                            var15 = 1272161287 ^ var15;
                            return (var27 != 0);
                        }
                        break label139;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -158564591) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (407250400 ^ var15)) {
                            int var10000 = 118273356 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1923664363
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (521448290 ^ var15)) {
                                var10000 = 1645264339 ^ var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 489582473
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2146511885 ^ var15)) {
                                    var10000 = 932417845 ^ var15;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1475256533) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1088844959 ^ var15));

                int var26 = 1895791287 ^ var15;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1305546471) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1260100447 ^ var15)) {
                    int var24 = 298187666 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 432134842
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1338349459 ^ var15)) {
                        var24 = 632473902 ^ var15;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 848936169) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1077045830 ^ var15)) {
                int var21 = 1855573272 ^ var15;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -630334405
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1524935313 ^ var15)) {
                    var21 = 542441294 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -2102598229
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1403733636 ^ var15)) {
                        var21 = 1722676604 ^ var15;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public long drainDeltas() {
        int var8 = 101354137 ^ 1632338850 ^ 1290872830;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1568765481) {
            var8 = 31953991 ^ var8;
            RawMouseUtil var1 = this;
            AtomicLong var4 = var1.f1401;
            long var2 = 0L;
            return var4.getAndSet(var2);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1388172305) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (339922386 ^ var8)) {
                int var10000 = 349587881 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1568765481
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (506835345 ^ var8)) {
                    var10000 = 1550946210 ^ var8;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void clearDeltas() {
        int var7 = 1563680516 ^ 403088626 ^ 1290872830;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1310908480) {
            var7 ^= 1125661882;
            RawMouseUtil var1 = this;
            AtomicLong var4 = var1.f1401;
            long var2 = 0L;
            var4.set(var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1457718674) {
                var7 = 2074624635 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1457718674) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1516122443 ^ var7)) {
                int var10000 = 1618491915 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1310908480
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1660985062 ^ var7)) {
                    var10000 = 1962370029 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -1952377271
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (373570261 ^ var7)) {
                        var10000 = 38903913 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static int unpackX(long par0) {
        int var10 = 1600900456 ^ 37705412 ^ 601264164;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -200254397) {
            var10 = 85342194 ^ var10;
            long var2 = par0;
            byte var4 = (byte)(2073312346 ^ var10);
            long var5 = var2 >> var4;
            return (int)var5;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -200254397) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1128863317 ^ var10)) {
                int var10000 = 1744069411 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -593370157
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (150786937 ^ var10)) {
                    var10000 = 1687196696 ^ var10;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public static int unpackY(long par0) {
        int var7 = 1596001794 ^ 1387277811 ^ 601264164;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1916640937) {
            var7 = 1710032612 ^ var7;
            long var2 = par0;
            return (int)var2;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 1916640937) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (339485922 ^ var7)) {
                int var10000 = 1288819594 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1565895050
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1826137555 ^ var7)) {
                    var10000 = 873271543 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    // $VF: Could not create synchronized statement, marking monitor enters and exits
    // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
    private void m1172() {
        Throwable var3;
        label244: {
            int var19;
            label245: {
                label229: {
                    label228: {
                        var19 = 1860460698 ^ 547765010 ^ 1290872830;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 362537904) {
                            var19 ^= 1093635894;
                            RawMouseUtil var1 = this;
                            byte var4 = (byte)((var1.f1406) ? 1 : 0);
                            if (var4 != (1134359360 ^ var19)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 484940290) {
                                    var19 = 1321005389 ^ var19;
                                    return;
                                }
                                break label228;
                            }

                            var19 = m1201(var19, 1887903904);
                            RawMouseUtil var5 = this;
                            Object var6 = var5.f1400;
                            Object var2 = var6;
                            synchronized (var6){} // $VF: monitorenter 
                            label225:
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1730240767) {
                                var19 ^= 1170004104;

                                label222: {
                                    Throwable var10000;
                                    label221: {
                                        label220: {
                                            label219: {
                                                label218: {
                                                    label217: {
                                                        label216: {
                                                            try {
                                                                RawMouseUtil var7 = this;
                                                                byte var8 = (byte)((var7.f1406) ? 1 : 0);
                                                                if (var8 == (1990658920 ^ var19)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != -1254597821) {
                                                                        break label228;
                                                                    }

                                                                    var19 ^= 1961890486;
                                                                    RawMouseUtil var9 = this;
                                                                    byte var16 = (byte)(39262687 ^ var19);
                                                                    var9.f1406 = (var16 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != 314101488) {
                                                                        break label229;
                                                                    }

                                                                    var19 ^= 130951261;
                                                                    RawMouseUtil var10 = this;
                                                                    Thread var11 = var10.f1403;
                                                                    var11.start();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19)
                                                                        != 751406104) {
                                                                        break label245;
                                                                    }

                                                                    var19 ^= 634487510;
                                                                    break label216;
                                                                }
                                                            } catch (Throwable var24) {
                                                                var10000 = var24;
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                    case -1254597821:
                                                                        break label217;
                                                                    case 38116009:
                                                                        break label220;
                                                                    case 314101488:
                                                                        break label219;
                                                                    case 751406104:
                                                                        break label218;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            var19 = m1201(var19, 1458550845);
                                                        }

                                                        try {
                                                            Object var12 = var2;
                                                            // $VF: monitorexit
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 38116009) {
                                                                break label225;
                                                            }

                                                            var19 ^= 2055559731;
                                                            break label222;
                                                        } catch (Throwable var23) {
                                                            var10000 = var23;
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                                case -1254597821:
                                                                    break;
                                                                case 38116009:
                                                                    break label220;
                                                                case 314101488:
                                                                    break label219;
                                                                case 751406104:
                                                                    break label218;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }
                                                    }

                                                    var19 ^= 242628895;
                                                    break label221;
                                                }

                                                var19 ^= 2101871604;
                                                break label221;
                                            }

                                            var19 = m1201(var19, 2055613353);
                                            break label221;
                                        }

                                        var19 ^= 1486455074;
                                    }

                                    while (true) {
                                        try {
                                            Throwable var13 = var10000;
                                            var3 = var13;
                                            Object var14 = var2;
                                            // $VF: monitorexit
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -964062277) {
                                                var19 ^= 1396302944;
                                                break label244;
                                            }
                                            break label225;
                                        } catch (Throwable var22) {
                                            var10000 = var22;
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                case -964062277:
                                                    var19 ^= 0;
                                                    break;
                                                default:
                                                    throw new IllegalAccessException("Error in hash");
                                            }
                                        }
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -697349326) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1598468281) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (93754696 ^ var19)) {
                                            int var27 = 432453374 ^ var19;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -697349326
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1864789367 ^ var19)) {
                                                var27 = 1601823664 ^ var19;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                label185:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var19)) {
                                        case 56188559:
                                            break;
                                        case 267300600:
                                            var19 ^= 62074004;
                                        case 1029724996:
                                            break label185;
                                        case 1321870950:
                                        default:
                                            break label228;
                                    }
                                }

                                label255: {
                                    label158: {
                                        label157: {
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19) != 224773882) {
                                                    throw null;
                                                }
                                            } catch (RuntimeException var21) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                    case -1172388965:
                                                        break label158;
                                                    case -873058414:
                                                        break label157;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }

                                            try {
                                                throw new RuntimeException();
                                            } catch (RuntimeException var20) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                                                    case -1172388965:
                                                        break label158;
                                                    case -873058414:
                                                        break;
                                                    default:
                                                        throw new IOException("Error in hash");
                                                }
                                            }
                                        }

                                        var19 = m1201(var19, 65860680);
                                        break label255;
                                    }

                                    var19 ^= 768731593;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -728658478) {
                                    var19 = 463202403 ^ var19;
                                    return;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 38116009) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (52273209 ^ var19)) {
                                int var29 = 569257441 ^ var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1730240767
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (595977453 ^ var19)) {
                                    var29 = 394905327 ^ var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 139382474
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (957350106 ^ var19)) {
                                        var29 = 1705470746 ^ var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -728658478
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1055336127 ^ var19)) {
                                            var29 = 77202078 ^ var19;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 362537904
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (712083684 ^ var19)) {
                                                var29 = 670422689 ^ var19;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -964062277
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1561843473 ^ var19)
                                                    )
                                                 {
                                                    var29 = 1110624766 ^ var19;
                                                    throw new IOException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 484940290) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (514320080 ^ var19)) {
                            int var37 = 56205303 ^ var19;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1254597821
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (63280658 ^ var19)) {
                                var37 = 274741810 ^ var19;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 314101488) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (939384512 ^ var19));

                int var36 = 664659388 ^ var19;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 751406104) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1375375165 ^ var19));

            int var35 = 1773035197 ^ var19;
            throw new IllegalAccessException("double");
        }

        Throwable var15 = var3;
        throw var15;
    }

    private void m1173() {
        int var37;
        label406: {
            label405: {
                label404: {
                    label440: {
                        label402: {
                            label401: {
                                label400: {
                                    label425: {
                                        var37 = 119049554 ^ 1277390714 ^ 1290872830;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1045835440) {
                                            var37 ^= 539673871;

                                            label397:
                                            while (true) {
                                                Thread var1 = Thread.currentThread();
                                                byte var6 = (byte)((var1.isInterrupted()) ? 1 : 0);
                                                if (var6 != (668991705 ^ var37)) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                            case 222438980:
                                                                var37 = 1070093475 ^ var37;
                                                                return;
                                                            case 1144787347:
                                                                break;
                                                            case 1781243525:
                                                            default:
                                                                break label425;
                                                            case 1810859600:
                                                                return;
                                                        }
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1056966345) {
                                                    break label400;
                                                }

                                                var37 ^= 315466060;
                                                RawMouseUtil var7 = this;
                                                byte var8 = (byte)((var7.m1174()) ? 1 : 0);
                                                if (var8 == (892182933 ^ var37)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1452471127) {
                                                        var37 = 1855812545 ^ var37;
                                                        return;
                                                    }
                                                    break label404;
                                                }

                                                label356:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                        case 37859903:
                                                            break label356;
                                                        case 117988413:
                                                            var37 ^= 397263816;
                                                            break label356;
                                                        case 1213344663:
                                                        default:
                                                            break label401;
                                                        case 1236560193:
                                                    }
                                                }

                                                RawMouseUtil var9 = this;
                                                byte var10 = (byte)((var9.f1407) ? 1 : 0);
                                                if (var10 != (578839133 ^ var37)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 335745769) {
                                                        break;
                                                    }

                                                    var37 ^= 302857294;
                                                    RawMouseUtil var11 = this;
                                                    var11.m1176();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -2073366375) {
                                                        break label404;
                                                    }

                                                    var37 ^= 1890627630;
                                                } else {
                                                    label347:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                            case 47750164:
                                                                var37 ^= 1656589408;
                                                            case 203204494:
                                                                break label347;
                                                            case 849570774:
                                                            default:
                                                                break label402;
                                                            case 1350115557:
                                                        }
                                                    }
                                                }

                                                RawMouseUtil var12 = this;
                                                Mouse[] var13 = var12.f1404;
                                                Mouse[] var4 = var13;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 32469482) {
                                                    break label440;
                                                }

                                                var37 ^= 1359187944;
                                                Mouse[] var14 = var4;
                                                int var15 = var14.length;
                                                if (var15 == (289300949 ^ var37)) {
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1980559704) {
                                                        break label405;
                                                    }

                                                    var37 ^= 108162664;
                                                    RawMouseUtil var24 = this;
                                                    long var28 = 50L;
                                                    var24.m1175(var28);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1168081432) {
                                                        break label400;
                                                    }

                                                    var37 ^= 906601008;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 170749033) {
                                                        break label401;
                                                    }

                                                    var37 = 1978602325 ^ var37;

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 67798376) {
                                                            throw null;
                                                        }

                                                        throw new RuntimeException();
                                                    } catch (RuntimeException var33) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                            case -1521092926:
                                                                var37 = 1459225043 ^ var37;
                                                                break;
                                                            case 1075754691:
                                                                var37 = 1783851475 ^ var37;
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 310769752) {
                                                            break label402;
                                                        }

                                                        var37 ^= 632340434;
                                                    }
                                                } else {
                                                    label327:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                            case 23645362:
                                                                var37 ^= 65659492;
                                                                break label327;
                                                            case 204205991:
                                                            default:
                                                                break label404;
                                                            case 241457610:
                                                                break;
                                                            case 1773483400:
                                                                break label327;
                                                        }
                                                    }

                                                    label419: {
                                                        try {
                                                            RawMouseUtil var16 = this;
                                                            Mouse[] var2 = var4;
                                                            var16.m1177(var2);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1766056568
                                                                )
                                                             {
                                                                break label425;
                                                            }

                                                            var37 ^= 822757148;
                                                        } catch (Throwable var35) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                                case -1766056568:
                                                                    var37 ^= 890486271;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 1042412145) {
                                                                        break label425;
                                                                    }

                                                                    var37 ^= 1019493256;
                                                                    RawMouseUtil var20 = this;
                                                                    Mouse[] var25 = f1398;
                                                                    var20.f1404 = var25;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != -671076816) {
                                                                        break label404;
                                                                    }

                                                                    var37 ^= 662023615;
                                                                    RawMouseUtil var21 = this;
                                                                    var21.clearDeltas();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != -475184183) {
                                                                        break label397;
                                                                    }

                                                                    var37 ^= 1429680957;
                                                                    Logger var22 = Client.LOGGER;
                                                                    String var26 = blzyfndobm(m1190(), var37);
                                                                    var22.error(var26, var35);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 1242880547) {
                                                                        break label440;
                                                                    }

                                                                    var37 ^= 748365659;
                                                                    RawMouseUtil var23 = this;
                                                                    String var27 = blzyfndobm(m1189(), var37);
                                                                    var23.m1182(var27);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                        != 785244410) {
                                                                        break label397;
                                                                    }

                                                                    var37 ^= 260171356;
                                                                    break label419;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 518923625) {
                                                            break label401;
                                                        }

                                                        var37 = m1201(var37, 820382583);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 88338829) {
                                                                throw null;
                                                            }

                                                            throw new RuntimeException();
                                                        } catch (RuntimeException var34) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                                case -1713471792:
                                                                    var37 = m1201(var37, 2018065600);
                                                                    break;
                                                                case 1853280810:
                                                                    var37 = m1201(var37, 649865567);
                                                                    break;
                                                                default:
                                                                    throw new IllegalAccessException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1536661715) {
                                                                break label425;
                                                            }

                                                            label379:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                                    case 3071088:
                                                                        var37 ^= 556443993;
                                                                        break label379;
                                                                    case 521175574:
                                                                    default:
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                                    != 1853280810
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                                != (533025340 ^ var37)
                                                                        );

                                                                        int var10000 = 1102801561 ^ var37;
                                                                        throw new IOException("double");
                                                                    case 868828555:
                                                                        break;
                                                                    case 1251196120:
                                                                        break label379;
                                                                }
                                                            }
                                                        }
                                                    }

                                                    long var17 = 1L;
                                                    m1183(var17);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1388499482) {
                                                        break label404;
                                                    }

                                                    var37 = 1028142740 ^ var37;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1199348037) {
                                                        break label406;
                                                    }

                                                    label371:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var37)) {
                                                            case 112174576:
                                                                var37 ^= 1291393810;
                                                            case 118285874:
                                                                break label371;
                                                            case 453728326:
                                                            default:
                                                                break label406;
                                                            case 1130723509:
                                                        }
                                                    }

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var37) != 68445156) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var32) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var37)) {
                                                            case -548684247:
                                                                var37 = 1261314544 ^ var37;
                                                                break;
                                                            case -230349975:
                                                                var37 = 1318056536 ^ var37;
                                                                break;
                                                            default:
                                                                throw new RuntimeException("Error in hash");
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -2042973781) {
                                                        break label405;
                                                    }

                                                    var37 ^= 1462195948;
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1045835440) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (153781480 ^ var37)) {
                                                int var53 = 795003172 ^ var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 335745769
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1088710859 ^ var37)
                                                    )
                                                 {
                                                    var53 = 1720618526 ^ var37;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 785244410
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                            == (1565931070 ^ var37)) {
                                                        var53 = 543905930 ^ var37;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -475184183
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37)
                                                                == (685047403 ^ var37)) {
                                                            var53 = 2093932013 ^ var37;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1536661715) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (984888262 ^ var37)) {
                                            int var64 = 440921699 ^ var37;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1042412145
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (92061940 ^ var37)) {
                                                var64 = 1291446210 ^ var37;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1766056568
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (462018589 ^ var37)) {
                                                    var64 = 924016180 ^ var37;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1075754691) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1223203952 ^ var37)) {
                                        int var61 = 256865437 ^ var37;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1168081432
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (680238092 ^ var37)) {
                                            var61 = 1109142998 ^ var37;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1056966345
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (271651414 ^ var37)) {
                                                var61 = 1854265372 ^ var37;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 170749033) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1033446254 ^ var37)) {
                                    int var47 = 1080075902 ^ var37;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 518923625
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (892442207 ^ var37)) {
                                        var47 = 1913444530 ^ var37;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 310769752) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (1444962870 ^ var37));

                        int var46 = 1074147887 ^ var37;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 1242880547) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (392008614 ^ var37)) {
                            int var51 = 796985176 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 32469482
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (330947416 ^ var37)) {
                                var51 = 57978019 ^ var37;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -671076816) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1847507105 ^ var37)) {
                        int var57 = 1232254515 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -2073366375
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (646368720 ^ var37)) {
                            var57 = 1532124252 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 1388499482
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1182306283 ^ var37)) {
                                var57 = 1922827559 ^ var37;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1452471127
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1541801750 ^ var37)) {
                                    var57 = 780564137 ^ var37;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -2042973781) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1283823821 ^ var37)) {
                    int var49 = 166655778 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1980559704
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1990889558 ^ var37)) {
                        var49 = 300425495 ^ var37;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != -1199348037) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1667377026 ^ var37)) {
                int var41 = 1806411303 ^ var37;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -548684247
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (610810129 ^ var37)) {
                    var41 = 1687222048 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -230349975
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (500744304 ^ var37)) {
                        var41 = 621981992 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -578383198
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (550711900 ^ var37)) {
                            var41 = 810367956 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1521092926
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1562211245 ^ var37)) {
                                var41 = 1180102941 ^ var37;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    private boolean m1174() {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.tenacity.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.tenacity.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.tenacity.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
        //
        // Bytecode:
        // 000: ldc_w 1875175125
        // 003: ldc_w 1672932105
        // 006: ldc 1290872830
        // 008: ixor
        // 009: ixor
        // 00a: istore 21
        // 00c: iload 21
        // 00e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 011: ldc_w 68768018
        // 014: if_icmpne 5af
        // 017: ldc_w 505303467
        // 01a: iload 21
        // 01c: ixor
        // 01d: istore 21
        // 01f: aload 0
        // 020: astore 1
        // 021: aload 1
        // 022: getfield a/RawMouseUtil.f1400 Ljava/lang/Object;
        // 025: astore 5
        // 027: aload 5
        // 029: astore 2
        // 02a: aload 5
        // 02c: monitorenter
        // 02d: iload 21
        // 02f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 032: ldc_w -185869238
        // 035: if_icmpne 651
        // 038: ldc_w 1891004440
        // 03b: iload 21
        // 03d: ixor
        // 03e: istore 21
        // 040: aload 0
        // 041: astore 6
        // 043: aload 6
        // 045: getfield a/RawMouseUtil.f1405 Z
        // 048: istore 7
        // 04a: iload 7
        // 04c: ldc_w 774572945
        // 04f: iload 21
        // 051: ixor
        // 052: if_icmpne 29c
        // 055: iload 21
        // 057: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 05a: ldc_w 1901616265
        // 05d: if_icmpne 272
        // 060: ldc_w 441034412
        // 063: iload 21
        // 065: ixor
        // 066: istore 21
        // 068: aload 0
        // 069: astore 8
        // 06b: aload 8
        // 06d: getfield a/RawMouseUtil.f1400 Ljava/lang/Object;
        // 070: astore 9
        // 072: aload 9
        // 074: invokevirtual java/lang/Object.wait ()V
        // 077: iload 21
        // 079: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 07c: ldc_w -1558877719
        // 07f: if_icmpne 53b
        // 082: ldc_w 220591634
        // 085: iload 21
        // 087: ixor
        // 088: istore 21
        // 08a: iload 21
        // 08c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 08f: ldc_w -902112903
        // 092: if_icmpne 69b
        // 095: goto 0fd
        // 098: astore 10
        // 09a: aload 10
        // 09c: astore 3
        // 09d: iload 21
        // 09f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0a2: ldc_w -832904725
        // 0a5: if_icmpne 4b3
        // 0a8: ldc_w 1578379772
        // 0ab: iload 21
        // 0ad: ixor
        // 0ae: istore 21
        // 0b0: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
        // 0b3: astore 11
        // 0b5: aload 11
        // 0b7: invokevirtual java/lang/Thread.interrupt ()V
        // 0ba: iload 21
        // 0bc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0bf: ldc_w 1056681481
        // 0c2: if_icmpne 1b6
        // 0c5: ldc_w 377059008
        // 0c8: iload 21
        // 0ca: ixor
        // 0cb: istore 21
        // 0cd: ldc_w 832963329
        // 0d0: iload 21
        // 0d2: ixor
        // 0d3: i2b
        // 0d4: istore 12
        // 0d6: aload 2
        // 0d7: astore 18
        // 0d9: aload 18
        // 0db: monitorexit
        // 0dc: iload 21
        // 0de: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0e1: ldc_w -1926227959
        // 0e4: if_icmpne 5d9
        // 0e7: ldc_w 1472553945
        // 0ea: iload 21
        // 0ec: ixor
        // 0ed: istore 21
        // 0ef: iload 12
        // 0f1: ireturn
        // 0f2: nop
        // 0f3: nop
        // 0f4: nop
        // 0f5: nop
        // 0f6: nop
        // 0f7: nop
        // 0f8: nop
        // 0f9: nop
        // 0fa: nop
        // 0fb: nop
        // 0fc: athrow
        // 0fd: iload 21
        // 0ff: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 102: lookupswitch 785 4 251296236 42 537750910 -5 842168080 50 1014744532 785
        // 12c: ldc_w 1477522849
        // 12f: iload 21
        // 131: ixor
        // 132: istore 21
        // 134: iload 21
        // 136: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 139: ldc_w 211228517
        // 13c: if_icmpeq 14c
        // 13f: aconst_null
        // 140: athrow
        // 141: nop
        // 142: nop
        // 143: nop
        // 144: nop
        // 145: nop
        // 146: nop
        // 147: nop
        // 148: nop
        // 149: nop
        // 14a: nop
        // 14b: athrow
        // 14c: new java/io/IOException
        // 14f: dup
        // 150: invokespecial java/io/IOException.<init> ()V
        // 153: athrow
        // 154: nop
        // 155: nop
        // 156: nop
        // 157: nop
        // 158: nop
        // 159: nop
        // 15a: nop
        // 15b: nop
        // 15c: nop
        // 15d: nop
        // 15e: athrow
        // 15f: iload 21
        // 161: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 164: lookupswitch 72 2 15046210 28 179532915 39
        // 180: ldc_w 17946133
        // 183: iload 21
        // 185: ixor
        // 186: istore 21
        // 188: goto 193
        // 18b: ldc_w 542837331
        // 18e: iload 21
        // 190: ixor
        // 191: istore 21
        // 193: pop
        // 194: iload 21
        // 196: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 199: ldc_w 141240042
        // 19c: if_icmpne 3bf
        // 19f: iload 21
        // 1a1: ldc_w 1864789836
        // 1a4: invokestatic a/RawMouseUtil.m1201 (II)I
        // 1a7: istore 21
        // 1a9: goto 040
        // 1ac: new java/lang/RuntimeException
        // 1af: dup
        // 1b0: ldc "Error in hash"
        // 1b2: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1b5: athrow
        // 1b6: iload 21
        // 1b8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1bb: ldc_w 1056681481
        // 1be: if_icmpne 1b6
        // 1c1: iload 21
        // 1c3: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1c6: ldc_w 818638073
        // 1c9: iload 21
        // 1cb: ixor
        // 1cc: if_icmpne 1b6
        // 1cf: ldc_w 388337106
        // 1d2: iload 21
        // 1d4: ixor
        // 1d5: pop
        // 1d6: new java/lang/RuntimeException
        // 1d9: dup
        // 1da: ldc "double"
        // 1dc: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 1df: athrow
        // 1e0: iload 21
        // 1e2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1e5: lookupswitch 70 6 -1926227959 59 -1558877719 117 -902112903 106 -832904725 130 1056681481 93 1901616265 80
        // 220: ldc_w 1439450443
        // 223: iload 21
        // 225: ixor
        // 226: istore 21
        // 228: goto 45e
        // 22b: new java/lang/IllegalAccessException
        // 22e: dup
        // 22f: ldc "Error in hash"
        // 231: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 234: athrow
        // 235: iload 21
        // 237: ldc_w 1245793755
        // 23a: invokestatic a/RawMouseUtil.m1201 (II)I
        // 23d: istore 21
        // 23f: goto 45e
        // 242: iload 21
        // 244: ldc_w 1135948683
        // 247: invokestatic a/RawMouseUtil.m1201 (II)I
        // 24a: istore 21
        // 24c: goto 45e
        // 24f: ldc_w 1563237733
        // 252: iload 21
        // 254: ixor
        // 255: istore 21
        // 257: goto 45e
        // 25a: iload 21
        // 25c: ldc_w 1342761847
        // 25f: invokestatic a/RawMouseUtil.m1201 (II)I
        // 262: istore 21
        // 264: goto 45e
        // 267: ldc_w 497097335
        // 26a: iload 21
        // 26c: ixor
        // 26d: istore 21
        // 26f: goto 45e
        // 272: iload 21
        // 274: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 277: ldc_w 1901616265
        // 27a: if_icmpne 272
        // 27d: iload 21
        // 27f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 282: ldc_w 1237392687
        // 285: iload 21
        // 287: ixor
        // 288: if_icmpne 272
        // 28b: ldc_w 950208362
        // 28e: iload 21
        // 290: ixor
        // 291: pop
        // 292: new java/io/IOException
        // 295: dup
        // 296: ldc "double"
        // 298: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 29b: athrow
        // 29c: ldc_w 869225188
        // 29f: iload 21
        // 2a1: ixor
        // 2a2: istore 21
        // 2a4: aload 2
        // 2a5: astore 16
        // 2a7: aload 16
        // 2a9: monitorexit
        // 2aa: iload 21
        // 2ac: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2af: ldc_w -282932312
        // 2b2: if_icmpne 413
        // 2b5: ldc_w 23803483
        // 2b8: iload 21
        // 2ba: ixor
        // 2bb: istore 21
        // 2bd: iload 21
        // 2bf: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 2c2: ldc_w -461670032
        // 2c5: if_icmpne 651
        // 2c8: ldc_w 82673327
        // 2cb: iload 21
        // 2cd: ixor
        // 2ce: istore 21
        // 2d0: iload 21
        // 2d2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 2d5: ldc_w 255728011
        // 2d8: if_icmpeq 2e8
        // 2db: aconst_null
        // 2dc: athrow
        // 2dd: nop
        // 2de: nop
        // 2df: nop
        // 2e0: nop
        // 2e1: nop
        // 2e2: nop
        // 2e3: nop
        // 2e4: nop
        // 2e5: nop
        // 2e6: nop
        // 2e7: athrow
        // 2e8: new java/lang/RuntimeException
        // 2eb: dup
        // 2ec: invokespecial java/lang/RuntimeException.<init> ()V
        // 2ef: athrow
        // 2f0: nop
        // 2f1: nop
        // 2f2: nop
        // 2f3: nop
        // 2f4: nop
        // 2f5: nop
        // 2f6: nop
        // 2f7: nop
        // 2f8: nop
        // 2f9: nop
        // 2fa: athrow
        // 2fb: nop
        // 2fc: nop
        // 2fd: nop
        // 2fe: nop
        // 2ff: nop
        // 300: nop
        // 301: nop
        // 302: nop
        // 303: nop
        // 304: nop
        // 305: athrow
        // 306: nop
        // 307: nop
        // 308: nop
        // 309: nop
        // 30a: nop
        // 30b: nop
        // 30c: nop
        // 30d: nop
        // 30e: nop
        // 30f: nop
        // 310: nop
        // 311: nop
        // 312: nop
        // 313: athrow
        // 314: nop
        // 315: nop
        // 316: nop
        // 317: nop
        // 318: nop
        // 319: nop
        // 31a: nop
        // 31b: nop
        // 31c: nop
        // 31d: nop
        // 31e: nop
        // 31f: nop
        // 320: nop
        // 321: nop
        // 322: nop
        // 323: nop
        // 324: athrow
        // 325: iload 21
        // 327: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 32a: lookupswitch 26 2 -1022325752 49 -787261749 36
        // 344: new java/lang/IllegalAccessException
        // 347: dup
        // 348: ldc "Error in hash"
        // 34a: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 34d: athrow
        // 34e: iload 21
        // 350: ldc_w 527755404
        // 353: invokestatic a/RawMouseUtil.m1201 (II)I
        // 356: istore 21
        // 358: goto 363
        // 35b: ldc_w 2100597716
        // 35e: iload 21
        // 360: ixor
        // 361: istore 21
        // 363: pop
        // 364: iload 21
        // 366: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 369: ldc_w 716444331
        // 36c: if_icmpne 3e9
        // 36f: iload 21
        // 371: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 374: lookupswitch 75 4 72874450 44 250030638 52 548586704 75 829872371 -5
        // 3a0: ldc_w 762013828
        // 3a3: iload 21
        // 3a5: ixor
        // 3a6: istore 21
        // 3a8: ldc_w 1212017360
        // 3ab: iload 21
        // 3ad: ixor
        // 3ae: i2b
        // 3af: istore 17
        // 3b1: iload 17
        // 3b3: ireturn
        // 3b4: nop
        // 3b5: nop
        // 3b6: nop
        // 3b7: nop
        // 3b8: nop
        // 3b9: nop
        // 3ba: nop
        // 3bb: nop
        // 3bc: nop
        // 3bd: nop
        // 3be: athrow
        // 3bf: iload 21
        // 3c1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3c4: ldc_w 141240042
        // 3c7: if_icmpne 3bf
        // 3ca: iload 21
        // 3cc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3cf: ldc_w 794381685
        // 3d2: iload 21
        // 3d4: ixor
        // 3d5: if_icmpne 3bf
        // 3d8: ldc_w 1212159691
        // 3db: iload 21
        // 3dd: ixor
        // 3de: pop
        // 3df: new java/lang/RuntimeException
        // 3e2: dup
        // 3e3: ldc "double"
        // 3e5: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 3e8: athrow
        // 3e9: iload 21
        // 3eb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3ee: ldc_w 716444331
        // 3f1: if_icmpne 3e9
        // 3f4: iload 21
        // 3f6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3f9: ldc_w 1751821563
        // 3fc: iload 21
        // 3fe: ixor
        // 3ff: if_icmpne 3e9
        // 402: ldc_w 1264081791
        // 405: iload 21
        // 407: ixor
        // 408: pop
        // 409: new java/io/IOException
        // 40c: dup
        // 40d: ldc "double"
        // 40f: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 412: athrow
        // 413: iload 21
        // 415: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 418: ldc_w -282932312
        // 41b: if_icmpne 413
        // 41e: iload 21
        // 420: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 423: ldc_w 38121351
        // 426: iload 21
        // 428: ixor
        // 429: if_icmpne 413
        // 42c: ldc_w 1422422734
        // 42f: iload 21
        // 431: ixor
        // 432: pop
        // 433: new java/lang/IllegalAccessException
        // 436: dup
        // 437: ldc "double"
        // 439: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 43c: athrow
        // 43d: iload 21
        // 43f: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 442: tableswitch 239 -282932312 -282932312 18
        // 454: iload 21
        // 456: ldc_w 2039357247
        // 459: invokestatic a/RawMouseUtil.m1201 (II)I
        // 45c: istore 21
        // 45e: astore 13
        // 460: aload 13
        // 462: astore 4
        // 464: aload 2
        // 465: astore 14
        // 467: aload 14
        // 469: monitorexit
        // 46a: iload 21
        // 46c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 46f: ldc_w 592589395
        // 472: if_icmpne 507
        // 475: ldc_w 346504934
        // 478: iload 21
        // 47a: ixor
        // 47b: istore 21
        // 47d: aload 4
        // 47f: astore 15
        // 481: aload 15
        // 483: athrow
        // 484: nop
        // 485: nop
        // 486: nop
        // 487: nop
        // 488: nop
        // 489: nop
        // 48a: nop
        // 48b: nop
        // 48c: nop
        // 48d: nop
        // 48e: athrow
        // 48f: iload 21
        // 491: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 494: tableswitch 105 592589395 592589395 20
        // 4a8: iload 21
        // 4aa: bipush 0
        // 4ab: invokestatic a/RawMouseUtil.m1201 (II)I
        // 4ae: istore 21
        // 4b0: goto 45e
        // 4b3: iload 21
        // 4b5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 4b8: ldc_w -2039757469
        // 4bb: if_icmpne 4b3
        // 4be: iload 21
        // 4c0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 4c3: ldc_w 1812044678
        // 4c6: iload 21
        // 4c8: ixor
        // 4c9: if_icmpne 4b3
        // 4cc: ldc_w 1126991836
        // 4cf: iload 21
        // 4d1: ixor
        // 4d2: pop
        // 4d3: iload 21
        // 4d5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 4d8: ldc_w -832904725
        // 4db: if_icmpne 4b3
        // 4de: iload 21
        // 4e0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 4e3: ldc_w 1437767453
        // 4e6: iload 21
        // 4e8: ixor
        // 4e9: if_icmpne 4b3
        // 4ec: ldc_w 422235049
        // 4ef: iload 21
        // 4f1: ixor
        // 4f2: pop
        // 4f3: new java/lang/IllegalAccessException
        // 4f6: dup
        // 4f7: ldc "double"
        // 4f9: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 4fc: athrow
        // 4fd: new java/io/IOException
        // 500: dup
        // 501: ldc "Error in hash"
        // 503: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 506: athrow
        // 507: iload 21
        // 509: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 50c: ldc_w 592589395
        // 50f: if_icmpne 507
        // 512: iload 21
        // 514: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 517: ldc_w 1250877808
        // 51a: iload 21
        // 51c: ixor
        // 51d: if_icmpne 507
        // 520: ldc_w 1317666345
        // 523: iload 21
        // 525: ixor
        // 526: pop
        // 527: new java/lang/RuntimeException
        // 52a: dup
        // 52b: ldc "double"
        // 52d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 530: athrow
        // 531: new java/lang/RuntimeException
        // 534: dup
        // 535: ldc "Error in hash"
        // 537: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 53a: athrow
        // 53b: iload 21
        // 53d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 540: ldc_w -1558877719
        // 543: if_icmpne 53b
        // 546: iload 21
        // 548: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 54b: ldc_w 879339971
        // 54e: iload 21
        // 550: ixor
        // 551: if_icmpne 53b
        // 554: ldc_w 259034395
        // 557: iload 21
        // 559: ixor
        // 55a: pop
        // 55b: iload 21
        // 55d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 560: ldc_w 1106204298
        // 563: if_icmpne 53b
        // 566: iload 21
        // 568: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 56b: ldc_w 1400192264
        // 56e: iload 21
        // 570: ixor
        // 571: if_icmpne 53b
        // 574: ldc_w 784527310
        // 577: iload 21
        // 579: ixor
        // 57a: pop
        // 57b: new java/lang/RuntimeException
        // 57e: dup
        // 57f: ldc "double"
        // 581: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 584: athrow
        // 585: nop
        // 586: nop
        // 587: nop
        // 588: nop
        // 589: nop
        // 58a: nop
        // 58b: nop
        // 58c: nop
        // 58d: nop
        // 58e: nop
        // 58f: athrow
        // 590: nop
        // 591: nop
        // 592: nop
        // 593: nop
        // 594: nop
        // 595: nop
        // 596: nop
        // 597: nop
        // 598: nop
        // 599: nop
        // 59a: nop
        // 59b: nop
        // 59c: nop
        // 59d: athrow
        // 59e: nop
        // 59f: nop
        // 5a0: nop
        // 5a1: nop
        // 5a2: nop
        // 5a3: nop
        // 5a4: nop
        // 5a5: nop
        // 5a6: nop
        // 5a7: nop
        // 5a8: nop
        // 5a9: nop
        // 5aa: nop
        // 5ab: nop
        // 5ac: nop
        // 5ad: nop
        // 5ae: athrow
        // 5af: iload 21
        // 5b1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5b4: ldc_w 68768018
        // 5b7: if_icmpne 5af
        // 5ba: iload 21
        // 5bc: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5bf: ldc_w 1094005802
        // 5c2: iload 21
        // 5c4: ixor
        // 5c5: if_icmpne 5af
        // 5c8: ldc_w 1773137422
        // 5cb: iload 21
        // 5cd: ixor
        // 5ce: pop
        // 5cf: new java/lang/RuntimeException
        // 5d2: dup
        // 5d3: ldc "double"
        // 5d5: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 5d8: athrow
        // 5d9: iload 21
        // 5db: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5de: ldc_w 15046210
        // 5e1: if_icmpne 5d9
        // 5e4: iload 21
        // 5e6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5e9: ldc_w 165879948
        // 5ec: iload 21
        // 5ee: ixor
        // 5ef: if_icmpne 5d9
        // 5f2: ldc_w 2041561801
        // 5f5: iload 21
        // 5f7: ixor
        // 5f8: pop
        // 5f9: iload 21
        // 5fb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5fe: ldc_w -1926227959
        // 601: if_icmpne 5d9
        // 604: iload 21
        // 606: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 609: ldc_w 409752611
        // 60c: iload 21
        // 60e: ixor
        // 60f: if_icmpne 5d9
        // 612: ldc_w 1260752824
        // 615: iload 21
        // 617: ixor
        // 618: pop
        // 619: new java/lang/IllegalAccessException
        // 61c: dup
        // 61d: ldc "double"
        // 61f: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 622: athrow
        // 623: iload 21
        // 625: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 628: tableswitch 20 -1558877719 -1558877719 30
        // 63c: new java/lang/IllegalAccessException
        // 63f: dup
        // 640: ldc "Error in hash"
        // 642: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 645: athrow
        // 646: ldc_w 1302982912
        // 649: iload 21
        // 64b: ixor
        // 64c: istore 21
        // 64e: goto 098
        // 651: iload 21
        // 653: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 656: ldc_w -461670032
        // 659: if_icmpne 651
        // 65c: iload 21
        // 65e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 661: ldc_w 1138739208
        // 664: iload 21
        // 666: ixor
        // 667: if_icmpne 651
        // 66a: ldc_w 1953787088
        // 66d: iload 21
        // 66f: ixor
        // 670: pop
        // 671: iload 21
        // 673: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 676: ldc_w -185869238
        // 679: if_icmpne 651
        // 67c: iload 21
        // 67e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 681: ldc_w 759355579
        // 684: iload 21
        // 686: ixor
        // 687: if_icmpne 651
        // 68a: ldc_w 241632058
        // 68d: iload 21
        // 68f: ixor
        // 690: pop
        // 691: new java/io/IOException
        // 694: dup
        // 695: ldc "double"
        // 697: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 69a: athrow
        // 69b: iload 21
        // 69d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6a0: ldc_w 179532915
        // 6a3: if_icmpne 69b
        // 6a6: iload 21
        // 6a8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6ab: ldc_w 1438619021
        // 6ae: iload 21
        // 6b0: ixor
        // 6b1: if_icmpne 69b
        // 6b4: ldc_w 1286147485
        // 6b7: iload 21
        // 6b9: ixor
        // 6ba: pop
        // 6bb: iload 21
        // 6bd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6c0: ldc_w -902112903
        // 6c3: if_icmpne 69b
        // 6c6: iload 21
        // 6c8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6cb: ldc_w 2061486744
        // 6ce: iload 21
        // 6d0: ixor
        // 6d1: if_icmpne 69b
        // 6d4: ldc_w 1871209120
        // 6d7: iload 21
        // 6d9: ixor
        // 6da: pop
        // 6db: iload 21
        // 6dd: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6e0: ldc_w -787261749
        // 6e3: if_icmpne 69b
        // 6e6: iload 21
        // 6e8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6eb: ldc_w 510466712
        // 6ee: iload 21
        // 6f0: ixor
        // 6f1: if_icmpne 69b
        // 6f4: ldc_w 926831838
        // 6f7: iload 21
        // 6f9: ixor
        // 6fa: pop
        // 6fb: new java/lang/RuntimeException
        // 6fe: dup
        // 6ff: invokespecial java/lang/RuntimeException.<init> ()V
        // 702: athrow
        // try (49 -> 64): 700 java/lang/InterruptedException
        // try (31 -> 109): 207 java/lang/Throwable
        // try (268 -> 280): 466 java/lang/Throwable
        // try (473 -> 488): 503 java/lang/Throwable
        // try (129 -> 135): 161 java/io/IOException
        // try (146 -> 150): 161 java/io/IOException
        // try (288 -> 294): 362 java/lang/RuntimeException
        // try (305 -> 309): 362 java/lang/RuntimeException
    }

    private void m1175(long par0) {
        // $VF: Couldn't be decompiled
        // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
        // java.tenacity.lang.RuntimeException: parsing failure!
        //   at org.jetbrains.java.tenacity.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
        //   at org.jetbrains.java.tenacity.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
        //
        // Bytecode:
        // 000: ldc_w 898944040
        // 003: ldc_w 1600748187
        // 006: ldc 1290872830
        // 008: ixor
        // 009: ixor
        // 00a: istore 23
        // 00c: iload 23
        // 00e: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 011: ldc_w 811895401
        // 014: if_icmpne 6ab
        // 017: ldc_w 157627949
        // 01a: iload 23
        // 01c: ixor
        // 01d: istore 23
        // 01f: aload 0
        // 020: astore 3
        // 021: aload 3
        // 022: getfield a/RawMouseUtil.f1400 Ljava/lang/Object;
        // 025: astore 7
        // 027: aload 7
        // 029: astore 4
        // 02b: aload 7
        // 02d: monitorenter
        // 02e: iload 23
        // 030: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 033: ldc_w 2068658945
        // 036: if_icmpne 31f
        // 039: ldc_w 1874691004
        // 03c: iload 23
        // 03e: ixor
        // 03f: istore 23
        // 041: aload 0
        // 042: astore 8
        // 044: aload 8
        // 046: getfield a/RawMouseUtil.f1405 Z
        // 049: istore 9
        // 04b: iload 9
        // 04d: ldc_w 1087644892
        // 050: iload 23
        // 052: ixor
        // 053: if_icmpeq 671
        // 056: iload 23
        // 058: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 05b: ldc_w 111224546
        // 05e: if_icmpne 589
        // 061: ldc_w 2074762474
        // 064: iload 23
        // 066: ixor
        // 067: istore 23
        // 069: aload 0
        // 06a: astore 10
        // 06c: aload 10
        // 06e: getfield a/RawMouseUtil.f1407 Z
        // 071: istore 11
        // 073: iload 11
        // 075: ldc_w 998144054
        // 078: iload 23
        // 07a: ixor
        // 07b: if_icmpne 429
        // 07e: iload 23
        // 080: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 083: ldc_w -604782159
        // 086: if_icmpne 589
        // 089: ldc_w 1088523220
        // 08c: iload 23
        // 08e: ixor
        // 08f: istore 23
        // 091: aload 0
        // 092: astore 12
        // 094: aload 12
        // 096: getfield a/RawMouseUtil.f1400 Ljava/lang/Object;
        // 099: astore 13
        // 09b: lload 1
        // 09c: lstore 20
        // 09e: aload 13
        // 0a0: lload 20
        // 0a2: invokevirtual java/lang/Object.wait (J)V
        // 0a5: iload 23
        // 0a7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0aa: ldc_w -587227373
        // 0ad: if_icmpne 14e
        // 0b0: ldc_w 239219745
        // 0b3: iload 23
        // 0b5: ixor
        // 0b6: istore 23
        // 0b8: iload 23
        // 0ba: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0bd: ldc_w -1360118245
        // 0c0: if_icmpne 6d5
        // 0c3: goto 178
        // 0c6: astore 14
        // 0c8: aload 14
        // 0ca: astore 5
        // 0cc: iload 23
        // 0ce: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0d1: ldc_w 271601563
        // 0d4: if_icmpne 124
        // 0d7: ldc_w 1955350055
        // 0da: iload 23
        // 0dc: ixor
        // 0dd: istore 23
        // 0df: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
        // 0e2: astore 15
        // 0e4: aload 15
        // 0e6: invokevirtual java/lang/Thread.interrupt ()V
        // 0e9: iload 23
        // 0eb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 0ee: ldc_w -1269662048
        // 0f1: if_icmpne 369
        // 0f4: ldc_w 463325034
        // 0f7: iload 23
        // 0f9: ixor
        // 0fa: istore 23
        // 0fc: aload 4
        // 0fe: astore 16
        // 100: aload 16
        // 102: monitorexit
        // 103: iload 23
        // 105: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 108: ldc_w 1757169136
        // 10b: if_icmpne 589
        // 10e: ldc_w 1729089347
        // 111: iload 23
        // 113: ixor
        // 114: istore 23
        // 116: iload 23
        // 118: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 11b: ldc_w 1354907627
        // 11e: if_icmpne 3d3
        // 121: goto 25b
        // 124: iload 23
        // 126: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 129: ldc_w 271601563
        // 12c: if_icmpne 124
        // 12f: iload 23
        // 131: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 134: ldc_w 1336887008
        // 137: iload 23
        // 139: ixor
        // 13a: if_icmpne 124
        // 13d: ldc_w 1506454250
        // 140: iload 23
        // 142: ixor
        // 143: pop
        // 144: new java/lang/IllegalAccessException
        // 147: dup
        // 148: ldc "double"
        // 14a: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 14d: athrow
        // 14e: iload 23
        // 150: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 153: ldc_w -587227373
        // 156: if_icmpne 14e
        // 159: iload 23
        // 15b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 15e: ldc_w 1423639640
        // 161: iload 23
        // 163: ixor
        // 164: if_icmpne 14e
        // 167: ldc_w 409382146
        // 16a: iload 23
        // 16c: ixor
        // 16d: pop
        // 16e: new java/lang/IllegalAccessException
        // 171: dup
        // 172: ldc "double"
        // 174: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 177: athrow
        // 178: iload 23
        // 17a: ldc_w 1272165906
        // 17d: invokestatic a/RawMouseUtil.m1201 (II)I
        // 180: istore 23
        // 182: iload 23
        // 184: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 187: ldc_w 138134154
        // 18a: if_icmpeq 19a
        // 18d: aconst_null
        // 18e: athrow
        // 18f: nop
        // 190: nop
        // 191: nop
        // 192: nop
        // 193: nop
        // 194: nop
        // 195: nop
        // 196: nop
        // 197: nop
        // 198: nop
        // 199: athrow
        // 19a: new java/io/IOException
        // 19d: dup
        // 19e: invokespecial java/io/IOException.<init> ()V
        // 1a1: athrow
        // 1a2: nop
        // 1a3: nop
        // 1a4: nop
        // 1a5: nop
        // 1a6: nop
        // 1a7: nop
        // 1a8: nop
        // 1a9: nop
        // 1aa: nop
        // 1ab: nop
        // 1ac: athrow
        // 1ad: iload 23
        // 1af: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 1b2: lookupswitch 159 2 -260862327 26 1258501305 39
        // 1cc: iload 23
        // 1ce: ldc_w 1624311431
        // 1d1: invokestatic a/RawMouseUtil.m1201 (II)I
        // 1d4: istore 23
        // 1d6: goto 1e1
        // 1d9: ldc_w 2009010625
        // 1dc: iload 23
        // 1de: ixor
        // 1df: istore 23
        // 1e1: pop
        // 1e2: iload 23
        // 1e4: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 1e7: ldc_w -151274830
        // 1ea: if_icmpne 589
        // 1ed: iload 23
        // 1ef: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 1f2: lookupswitch 53 4 40434472 -246 131115497 42 945306339 53 2027650417 -5
        // 21c: ldc_w 1405681640
        // 21f: iload 23
        // 221: ixor
        // 222: istore 23
        // 224: goto 0fc
        // 227: iload 23
        // 229: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 22c: ldc_w 1258501305
        // 22f: if_icmpne 227
        // 232: iload 23
        // 234: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 237: ldc_w 818320654
        // 23a: iload 23
        // 23c: ixor
        // 23d: if_icmpne 227
        // 240: ldc_w 861970218
        // 243: iload 23
        // 245: ixor
        // 246: pop
        // 247: new java/lang/RuntimeException
        // 24a: dup
        // 24b: ldc "double"
        // 24d: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 250: athrow
        // 251: new java/io/IOException
        // 254: dup
        // 255: ldc "Error in hash"
        // 257: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 25a: athrow
        // 25b: iload 23
        // 25d: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 260: lookupswitch 265 4 227500386 44 778471697 -5 1910137924 265 2141329595 52
        // 28c: ldc_w 2049947069
        // 28f: iload 23
        // 291: ixor
        // 292: istore 23
        // 294: iload 23
        // 296: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 299: ldc_w 258766187
        // 29c: if_icmpeq 2ac
        // 29f: aconst_null
        // 2a0: athrow
        // 2a1: nop
        // 2a2: nop
        // 2a3: nop
        // 2a4: nop
        // 2a5: nop
        // 2a6: nop
        // 2a7: nop
        // 2a8: nop
        // 2a9: nop
        // 2aa: nop
        // 2ab: athrow
        // 2ac: new java/io/IOException
        // 2af: dup
        // 2b0: invokespecial java/io/IOException.<init> ()V
        // 2b3: athrow
        // 2b4: nop
        // 2b5: nop
        // 2b6: nop
        // 2b7: nop
        // 2b8: nop
        // 2b9: nop
        // 2ba: nop
        // 2bb: nop
        // 2bc: nop
        // 2bd: nop
        // 2be: athrow
        // 2bf: iload 23
        // 2c1: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 2c4: lookupswitch 39 2 -2118151680 49 888585289 28
        // 2e0: ldc_w 383033110
        // 2e3: iload 23
        // 2e5: ixor
        // 2e6: istore 23
        // 2e8: goto 2fd
        // 2eb: new java/io/IOException
        // 2ee: dup
        // 2ef: ldc "Error in hash"
        // 2f1: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 2f4: athrow
        // 2f5: ldc_w 545110751
        // 2f8: iload 23
        // 2fa: ixor
        // 2fb: istore 23
        // 2fd: pop
        // 2fe: iload 23
        // 300: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 303: ldc_w -2108537607
        // 306: if_icmpne 369
        // 309: iload 23
        // 30b: ldc_w 1711858935
        // 30e: invokestatic a/RawMouseUtil.m1201 (II)I
        // 311: istore 23
        // 313: return
        // 314: nop
        // 315: nop
        // 316: nop
        // 317: nop
        // 318: nop
        // 319: nop
        // 31a: nop
        // 31b: nop
        // 31c: nop
        // 31d: nop
        // 31e: athrow
        // 31f: iload 23
        // 321: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 324: ldc_w 888585289
        // 327: if_icmpne 31f
        // 32a: iload 23
        // 32c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 32f: ldc_w 944012817
        // 332: iload 23
        // 334: ixor
        // 335: if_icmpne 31f
        // 338: ldc_w 891639179
        // 33b: iload 23
        // 33d: ixor
        // 33e: pop
        // 33f: iload 23
        // 341: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 344: ldc_w 2068658945
        // 347: if_icmpne 31f
        // 34a: iload 23
        // 34c: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 34f: ldc_w 1276912446
        // 352: iload 23
        // 354: ixor
        // 355: if_icmpne 31f
        // 358: ldc_w 1532534096
        // 35b: iload 23
        // 35d: ixor
        // 35e: pop
        // 35f: new java/lang/RuntimeException
        // 362: dup
        // 363: ldc "double"
        // 365: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 368: athrow
        // 369: iload 23
        // 36b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 36e: ldc_w -2108537607
        // 371: if_icmpne 369
        // 374: iload 23
        // 376: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 379: ldc_w 1080613432
        // 37c: iload 23
        // 37e: ixor
        // 37f: if_icmpne 369
        // 382: ldc_w 1164944363
        // 385: iload 23
        // 387: ixor
        // 388: pop
        // 389: iload 23
        // 38b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 38e: ldc_w -1269662048
        // 391: if_icmpne 369
        // 394: iload 23
        // 396: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 399: ldc_w 441764612
        // 39c: iload 23
        // 39e: ixor
        // 39f: if_icmpne 369
        // 3a2: ldc_w 286405848
        // 3a5: iload 23
        // 3a7: ixor
        // 3a8: pop
        // 3a9: iload 23
        // 3ab: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3ae: ldc_w -2118151680
        // 3b1: if_icmpne 369
        // 3b4: iload 23
        // 3b6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3b9: ldc_w 410711629
        // 3bc: iload 23
        // 3be: ixor
        // 3bf: if_icmpne 369
        // 3c2: ldc_w 1872056561
        // 3c5: iload 23
        // 3c7: ixor
        // 3c8: pop
        // 3c9: new java/lang/IllegalAccessException
        // 3cc: dup
        // 3cd: ldc "double"
        // 3cf: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 3d2: athrow
        // 3d3: iload 23
        // 3d5: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3d8: ldc_w 1354907627
        // 3db: if_icmpne 3d3
        // 3de: iload 23
        // 3e0: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 3e3: ldc_w 384401651
        // 3e6: iload 23
        // 3e8: ixor
        // 3e9: if_icmpne 3d3
        // 3ec: ldc_w 572663124
        // 3ef: iload 23
        // 3f1: ixor
        // 3f2: pop
        // 3f3: new java/io/IOException
        // 3f6: dup
        // 3f7: ldc "double"
        // 3f9: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 3fc: athrow
        // 3fd: iload 23
        // 3ff: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 402: tableswitch 18 -587227373 -587227373 28
        // 414: new java/lang/IllegalAccessException
        // 417: dup
        // 418: ldc "Error in hash"
        // 41a: invokespecial java/lang/IllegalAccessException.<init> (Ljava/lang/String;)V
        // 41d: athrow
        // 41e: ldc_w 429521425
        // 421: iload 23
        // 423: ixor
        // 424: istore 23
        // 426: goto 0c6
        // 429: iload 23
        // 42b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 42e: lookupswitch 637 4 54866838 42 616548581 -818 719837810 -5 1333421533 637
        // 458: ldc_w 912912520
        // 45b: iload 23
        // 45d: ixor
        // 45e: istore 23
        // 460: goto 0fc
        // 463: iload 23
        // 465: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 468: lookupswitch 103 7 -1360118245 79 -1269662048 92 -604782159 135 -587227373 68 111224546 148 271601563 124 1757169136 113
        // 4ac: ldc_w 304659019
        // 4af: iload 23
        // 4b1: ixor
        // 4b2: istore 23
        // 4b4: goto 504
        // 4b7: iload 23
        // 4b9: ldc_w 476745322
        // 4bc: invokestatic a/RawMouseUtil.m1201 (II)I
        // 4bf: istore 23
        // 4c1: goto 504
        // 4c4: ldc_w 2134705789
        // 4c7: iload 23
        // 4c9: ixor
        // 4ca: istore 23
        // 4cc: goto 504
        // 4cf: new java/lang/RuntimeException
        // 4d2: dup
        // 4d3: ldc "Error in hash"
        // 4d5: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 4d8: athrow
        // 4d9: ldc_w 1688256791
        // 4dc: iload 23
        // 4de: ixor
        // 4df: istore 23
        // 4e1: goto 504
        // 4e4: ldc_w 196165722
        // 4e7: iload 23
        // 4e9: ixor
        // 4ea: istore 23
        // 4ec: goto 504
        // 4ef: iload 23
        // 4f1: ldc_w 1388917151
        // 4f4: invokestatic a/RawMouseUtil.m1201 (II)I
        // 4f7: istore 23
        // 4f9: goto 504
        // 4fc: ldc_w 694381941
        // 4ff: iload 23
        // 501: ixor
        // 502: istore 23
        // 504: astore 17
        // 506: aload 17
        // 508: astore 6
        // 50a: aload 4
        // 50c: astore 18
        // 50e: aload 18
        // 510: monitorexit
        // 511: iload 23
        // 513: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 516: ldc_w 1304055115
        // 519: if_icmpne 555
        // 51c: ldc_w 883883017
        // 51f: iload 23
        // 521: ixor
        // 522: istore 23
        // 524: aload 6
        // 526: astore 19
        // 528: aload 19
        // 52a: athrow
        // 52b: nop
        // 52c: nop
        // 52d: nop
        // 52e: nop
        // 52f: nop
        // 530: nop
        // 531: nop
        // 532: nop
        // 533: nop
        // 534: nop
        // 535: athrow
        // 536: iload 23
        // 538: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.duwydbkooqcxqanh (I)I
        // 53b: tableswitch 68 1304055115 1304055115 17
        // 54c: bipush 0
        // 54d: iload 23
        // 54f: ixor
        // 550: istore 23
        // 552: goto 504
        // 555: iload 23
        // 557: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 55a: ldc_w 1304055115
        // 55d: if_icmpne 555
        // 560: iload 23
        // 562: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 565: ldc_w 1793237848
        // 568: iload 23
        // 56a: ixor
        // 56b: if_icmpne 555
        // 56e: ldc_w 2076811313
        // 571: iload 23
        // 573: ixor
        // 574: pop
        // 575: new java/lang/RuntimeException
        // 578: dup
        // 579: ldc "double"
        // 57b: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
        // 57e: athrow
        // 57f: new java/io/IOException
        // 582: dup
        // 583: ldc "Error in hash"
        // 585: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 588: athrow
        // 589: iload 23
        // 58b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 58e: ldc_w -1307221182
        // 591: if_icmpne 589
        // 594: iload 23
        // 596: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 599: ldc_w 607798553
        // 59c: iload 23
        // 59e: ixor
        // 59f: if_icmpne 589
        // 5a2: ldc_w 311885729
        // 5a5: iload 23
        // 5a7: ixor
        // 5a8: pop
        // 5a9: iload 23
        // 5ab: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5ae: ldc_w 1757169136
        // 5b1: if_icmpne 589
        // 5b4: iload 23
        // 5b6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5b9: ldc_w 529143719
        // 5bc: iload 23
        // 5be: ixor
        // 5bf: if_icmpne 589
        // 5c2: ldc_w 54515271
        // 5c5: iload 23
        // 5c7: ixor
        // 5c8: pop
        // 5c9: iload 23
        // 5cb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5ce: ldc_w 111224546
        // 5d1: if_icmpne 589
        // 5d4: iload 23
        // 5d6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5d9: ldc_w 683086752
        // 5dc: iload 23
        // 5de: ixor
        // 5df: if_icmpne 589
        // 5e2: ldc_w 2105380724
        // 5e5: iload 23
        // 5e7: ixor
        // 5e8: pop
        // 5e9: iload 23
        // 5eb: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5ee: ldc_w -389174014
        // 5f1: if_icmpne 589
        // 5f4: iload 23
        // 5f6: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 5f9: ldc_w 615066398
        // 5fc: iload 23
        // 5fe: ixor
        // 5ff: if_icmpne 589
        // 602: ldc_w 951274280
        // 605: iload 23
        // 607: ixor
        // 608: pop
        // 609: iload 23
        // 60b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 60e: ldc_w -260862327
        // 611: if_icmpne 589
        // 614: iload 23
        // 616: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 619: ldc_w 535324627
        // 61c: iload 23
        // 61e: ixor
        // 61f: if_icmpne 589
        // 622: ldc_w 1032992536
        // 625: iload 23
        // 627: ixor
        // 628: pop
        // 629: iload 23
        // 62b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 62e: ldc_w -151274830
        // 631: if_icmpne 589
        // 634: iload 23
        // 636: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 639: ldc_w 1530635187
        // 63c: iload 23
        // 63e: ixor
        // 63f: if_icmpne 589
        // 642: ldc_w 709106628
        // 645: iload 23
        // 647: ixor
        // 648: pop
        // 649: iload 23
        // 64b: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 64e: ldc_w -604782159
        // 651: if_icmpne 589
        // 654: iload 23
        // 656: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 659: ldc_w 1951460051
        // 65c: iload 23
        // 65e: ixor
        // 65f: if_icmpne 589
        // 662: ldc_w 1023338300
        // 665: iload 23
        // 667: ixor
        // 668: pop
        // 669: new java/lang/IllegalAccessException
        // 66c: dup
        // 66d: invokespecial java/lang/IllegalAccessException.<init> ()V
        // 670: athrow
        // 671: iload 23
        // 673: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.yepwdmrfzvverunt (I)I
        // 676: lookupswitch 95 4 228280254 42 252078744 -1402 820095563 95 1786529512 -5
        // 6a0: ldc_w 1304669282
        // 6a3: iload 23
        // 6a5: ixor
        // 6a6: istore 23
        // 6a8: goto 0fc
        // 6ab: iload 23
        // 6ad: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6b0: ldc_w 811895401
        // 6b3: if_icmpne 6ab
        // 6b6: iload 23
        // 6b8: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6bb: ldc_w 1249046313
        // 6be: iload 23
        // 6c0: ixor
        // 6c1: if_icmpne 6ab
        // 6c4: ldc_w 693722133
        // 6c7: iload 23
        // 6c9: ixor
        // 6ca: pop
        // 6cb: new java/io/IOException
        // 6ce: dup
        // 6cf: ldc "double"
        // 6d1: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 6d4: athrow
        // 6d5: iload 23
        // 6d7: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6da: ldc_w -1360118245
        // 6dd: if_icmpne 6d5
        // 6e0: iload 23
        // 6e2: invokestatic thpirxhcgbnlbfjy/xrwijzytesdfpioq.ziwgrbydnjojekxy (I)I
        // 6e5: ldc_w 699772377
        // 6e8: iload 23
        // 6ea: ixor
        // 6eb: if_icmpne 6d5
        // 6ee: ldc_w 594976407
        // 6f1: iload 23
        // 6f3: ixor
        // 6f4: pop
        // 6f5: new java/io/IOException
        // 6f8: dup
        // 6f9: ldc "double"
        // 6fb: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
        // 6fe: athrow
        // try (67 -> 85): 429 java/lang/InterruptedException
        // try (31 -> 125): 450 java/lang/Throwable
        // try (492 -> 507): 522 java/lang/Throwable
        // try (172 -> 178): 204 java/io/IOException
        // try (189 -> 193): 204 java/io/IOException
        // try (260 -> 266): 292 java/io/IOException
        // try (277 -> 281): 292 java/io/IOException
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    private void m1176() {
        int var75 = 491178240 ^ 344310618 ^ 1290872830;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 697396514) {
            label856: {
                label857: {
                    label858: {
                        label859: {
                            label796: {
                                label795: {
                                    label860: {
                                        label793: {
                                            label792: {
                                                label791: {
                                                    label790: {
                                                        label861: {
                                                            label788: {
                                                                label832: {
                                                                    var75 = 257228708 ^ var75;
                                                                    RawMouseUtil var1 = this;
                                                                    byte var2 = (byte)(1248252416 ^ var75);
                                                                    var1.f1407 = (var2 != 0);
                                                                    label547:
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == 1396084738) {
                                                                        var75 = 1053166688 ^ var75;
                                                                        RawMouseUtil var11 = this;
                                                                        var11.clearDeltas();
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            != -1526271229) {
                                                                            break label832;
                                                                        }

                                                                        var75 = 34260274 ^ var75;

                                                                        Throwable var100;
                                                                        label814: {
                                                                            ControllerEnvironment var5;
                                                                            try {
                                                                                ControllerEnvironment var12 = m1181();
                                                                                var5 = var12;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var75
                                                                                    )
                                                                                    != -1252992365) {
                                                                                    break label788;
                                                                                }

                                                                                var75 ^= 1229903139;
                                                                                ControllerEnvironment var13 = var5;
                                                                                byte var14 = (byte)((var13.isSupported()) ? 1 : 0);
                                                                                if (var14 == (1071959665 ^ var75)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var75
                                                                                        )
                                                                                        != -14257271) {
                                                                                        break label856;
                                                                                    }

                                                                                    var75 ^= 195086006;
                                                                                    RawMouseUtil var15 = this;
                                                                                    Mouse[] var42 = f1398;
                                                                                    var15.f1404 = var42;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var75
                                                                                        )
                                                                                        != -1574943175) {
                                                                                        break label791;
                                                                                    }

                                                                                    var75 ^= 257143481;
                                                                                    RawMouseUtil var16 = this;
                                                                                    String var43 = blzyfndobm(
                                                                                        m1196(), var75
                                                                                    );
                                                                                    var16.m1182(var43);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var75
                                                                                        )
                                                                                        == -658648079) {
                                                                                        var75 ^= 261051629;
                                                                                        return;
                                                                                    }
                                                                                    break label547;
                                                                                }
                                                                            } catch (Throwable var91) {
                                                                                var100 = var91;
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var75
                                                                                )) {
                                                                                    case -1574943175:
                                                                                        var75 ^= 560877501;
                                                                                        break label814;
                                                                                    case -1252992365:
                                                                                        var75 ^= 1669356584;
                                                                                        break label814;
                                                                                    case -658648079:
                                                                                        var75 = m1201(var75, 775814404);
                                                                                        break label814;
                                                                                    case -14257271:
                                                                                        var75 ^= 718178571;
                                                                                        break label814;
                                                                                    default:
                                                                                        throw new RuntimeException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            var75 ^= 207958672;

                                                                            label775: {
                                                                                label774: {
                                                                                    label773: {
                                                                                        label772: {
                                                                                            label771: {
                                                                                                label770: {
                                                                                                    label769: {
                                                                                                        label768: {
                                                                                                            label767: {
                                                                                                                label766: {
                                                                                                                    label765: {
                                                                                                                        label764: {
                                                                                                                            label763: {
                                                                                                                                label762: {
                                                                                                                                    label816: {
                                                                                                                                        ArrayList var6;
                                                                                                                                        Controller[] var7;
                                                                                                                                        int var8;
                                                                                                                                        int var9;
                                                                                                                                        try {
                                                                                                                                            ArrayList var21 = new ArrayList();
                                                                                                                                            var6 = var21;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var75
                                                                                                                                                )
                                                                                                                                                != -1676679415
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label547;
                                                                                                                                            }

                                                                                                                                            var75 ^= 712494520;
                                                                                                                                            ControllerEnvironment var22 = var5;
                                                                                                                                            Controller[] var23 = var22.getControllers();
                                                                                                                                            var7 = var23;
                                                                                                                                            Controller[] var24 = var7;
                                                                                                                                            int var25 = var24.length;
                                                                                                                                            var8 = var25;
                                                                                                                                            byte var26 = (byte)(
                                                                                                                                                435564889
                                                                                                                                                    ^ var75
                                                                                                                                            );
                                                                                                                                            var9 = var26;
                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var75
                                                                                                                                                )
                                                                                                                                                != -810448184
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label861;
                                                                                                                                            }

                                                                                                                                            var75 ^= 608626953;
                                                                                                                                        } catch (Throwable var87) {
                                                                                                                                            var100 = var87;
                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                var75
                                                                                                                                            )) {
                                                                                                                                                case -1686381800:
                                                                                                                                                    break label769;
                                                                                                                                                case -1676679415:
                                                                                                                                                    break label762;
                                                                                                                                                case -1328784967:
                                                                                                                                                    break label816;
                                                                                                                                                case -1246279304:
                                                                                                                                                    break label765;
                                                                                                                                                case -1186341632:
                                                                                                                                                    break label772;
                                                                                                                                                case -1061366317:
                                                                                                                                                    break label775;
                                                                                                                                                case -949640743:
                                                                                                                                                    break label763;
                                                                                                                                                case -904438693:
                                                                                                                                                    break label771;
                                                                                                                                                case -810448184:
                                                                                                                                                    break label764;
                                                                                                                                                case -678858917:
                                                                                                                                                    break label773;
                                                                                                                                                case -558003342:
                                                                                                                                                    break label768;
                                                                                                                                                case -309935487:
                                                                                                                                                    break label770;
                                                                                                                                                case 873780242:
                                                                                                                                                    break label774;
                                                                                                                                                case 1430707425:
                                                                                                                                                    break label767;
                                                                                                                                                case 1864126129:
                                                                                                                                                    break label766;
                                                                                                                                                default:
                                                                                                                                                    throw new IOException(
                                                                                                                                                        "Error in hash"
                                                                                                                                                    );
                                                                                                                                            }
                                                                                                                                        }

                                                                                                                                        while (true) {
                                                                                                                                            label757: {
                                                                                                                                                label756: {
                                                                                                                                                    try {
                                                                                                                                                        int var27 = var9;
                                                                                                                                                        int var47 = var8;
                                                                                                                                                        if (var27
                                                                                                                                                            >= var47
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break;
                                                                                                                                                        }

                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var75
                                                                                                                                                            )
                                                                                                                                                            != -309935487
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label793;
                                                                                                                                                        }

                                                                                                                                                        var75 ^= 1718053182;
                                                                                                                                                        Controller[] var28 = var7;
                                                                                                                                                        int var48 = var9;
                                                                                                                                                        Controller var29 = var28[var48];
                                                                                                                                                        Controller var10 = var29;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var75
                                                                                                                                                            )
                                                                                                                                                            != -558003342
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label791;
                                                                                                                                                        }

                                                                                                                                                        var75 ^= 1904175858;
                                                                                                                                                        Controller var30 = var10;
                                                                                                                                                        Type var31 = var30.getType();
                                                                                                                                                        Type var49 = Type.MOUSE;
                                                                                                                                                        if (var31
                                                                                                                                                            == var49
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != 1430707425
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label861;
                                                                                                                                                            }

                                                                                                                                                            var75 ^= 481382571;
                                                                                                                                                            Controller var32 = var10;
                                                                                                                                                            byte var33 = (byte)((var32 instanceof Mouse) ? 1 : 0);
                                                                                                                                                            if (var33
                                                                                                                                                                == (
                                                                                                                                                                    907643703
                                                                                                                                                                        ^ var75
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label756;
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != -1328784967
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label858;
                                                                                                                                                            }

                                                                                                                                                            var75 ^= 556839063;
                                                                                                                                                            ArrayList var34 = var6;
                                                                                                                                                            Controller var50 = var10;
                                                                                                                                                            Mouse var51 = (Mouse)var50;
                                                                                                                                                            boolean var35 = var34.add(
                                                                                                                                                                var51
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != -1186341632
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label857;
                                                                                                                                                            }

                                                                                                                                                            var75 ^= 986362486;
                                                                                                                                                            break label757;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable var90) {
                                                                                                                                                        var100 = var90;
                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                            var75
                                                                                                                                                        )) {
                                                                                                                                                            case -1686381800:
                                                                                                                                                                break label769;
                                                                                                                                                            case -1676679415:
                                                                                                                                                                break label762;
                                                                                                                                                            case -1328784967:
                                                                                                                                                                break label816;
                                                                                                                                                            case -1246279304:
                                                                                                                                                                break label765;
                                                                                                                                                            case -1186341632:
                                                                                                                                                                break label772;
                                                                                                                                                            case -1061366317:
                                                                                                                                                                break label775;
                                                                                                                                                            case -949640743:
                                                                                                                                                                break label763;
                                                                                                                                                            case -904438693:
                                                                                                                                                                break label771;
                                                                                                                                                            case -810448184:
                                                                                                                                                                break label764;
                                                                                                                                                            case -678858917:
                                                                                                                                                                break label773;
                                                                                                                                                            case -558003342:
                                                                                                                                                                break label768;
                                                                                                                                                            case -309935487:
                                                                                                                                                                break label770;
                                                                                                                                                            case 873780242:
                                                                                                                                                                break label774;
                                                                                                                                                            case 1430707425:
                                                                                                                                                                break label767;
                                                                                                                                                            case 1864126129:
                                                                                                                                                                break label766;
                                                                                                                                                            default:
                                                                                                                                                                throw new IOException(
                                                                                                                                                                    "Error in hash"
                                                                                                                                                                );
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var75 = m1201(
                                                                                                                                                        var75,
                                                                                                                                                        122376778
                                                                                                                                                    );
                                                                                                                                                    break label757;
                                                                                                                                                }

                                                                                                                                                var75 = m1201(
                                                                                                                                                    var75,
                                                                                                                                                    469369569
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            try {
                                                                                                                                                var9 += 769886679
                                                                                                                                                    ^ var75;
                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                        var75
                                                                                                                                                    )
                                                                                                                                                    != 1864126129
                                                                                                                                                    )
                                                                                                                                                 {
                                                                                                                                                    break label792;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable var86) {
                                                                                                                                                var100 = var86;
                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                    var75
                                                                                                                                                )) {
                                                                                                                                                    case -1686381800:
                                                                                                                                                        break label769;
                                                                                                                                                    case -1676679415:
                                                                                                                                                        break label762;
                                                                                                                                                    case -1328784967:
                                                                                                                                                        break label816;
                                                                                                                                                    case -1246279304:
                                                                                                                                                        break label765;
                                                                                                                                                    case -1186341632:
                                                                                                                                                        break label772;
                                                                                                                                                    case -1061366317:
                                                                                                                                                        break label775;
                                                                                                                                                    case -949640743:
                                                                                                                                                        break label763;
                                                                                                                                                    case -904438693:
                                                                                                                                                        break label771;
                                                                                                                                                    case -810448184:
                                                                                                                                                        break label764;
                                                                                                                                                    case -678858917:
                                                                                                                                                        break label773;
                                                                                                                                                    case -558003342:
                                                                                                                                                        break label768;
                                                                                                                                                    case -309935487:
                                                                                                                                                        break label770;
                                                                                                                                                    case 873780242:
                                                                                                                                                        break label774;
                                                                                                                                                    case 1430707425:
                                                                                                                                                        break label767;
                                                                                                                                                    case 1864126129:
                                                                                                                                                        break label766;
                                                                                                                                                    default:
                                                                                                                                                        throw new IOException(
                                                                                                                                                            "Error in hash"
                                                                                                                                                        );
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var75 = m1201(
                                                                                                                                                var75,
                                                                                                                                                722496443
                                                                                                                                            );

                                                                                                                                            label740: {
                                                                                                                                                label739: {
                                                                                                                                                    label738: {
                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != 109355701
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                        } catch (RuntimeException var89) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case 933172072:
                                                                                                                                                                    break label738;
                                                                                                                                                                case 2082917195:
                                                                                                                                                                    break label739;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        try {
                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        } catch (RuntimeException var88) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case 933172072:
                                                                                                                                                                    break;
                                                                                                                                                                case 2082917195:
                                                                                                                                                                    break label739;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var75 = m1201(
                                                                                                                                                        var75,
                                                                                                                                                        1092238687
                                                                                                                                                    );
                                                                                                                                                    break label740;
                                                                                                                                                }

                                                                                                                                                var75 = 678233691
                                                                                                                                                    ^ var75;
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var75
                                                                                                                                                )
                                                                                                                                                != 1062140306
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label547;
                                                                                                                                            }

                                                                                                                                            var75 ^= 2052654946;
                                                                                                                                        }

                                                                                                                                        var75 = m1201(
                                                                                                                                            var75,
                                                                                                                                            1168589546
                                                                                                                                        );

                                                                                                                                        label820: {
                                                                                                                                            label821: {
                                                                                                                                                try {
                                                                                                                                                    RawMouseUtil var36 = this;
                                                                                                                                                    ArrayList var52 = var6;
                                                                                                                                                    ArrayList var61 = var6;
                                                                                                                                                    int var62 = var61.size();
                                                                                                                                                    Mouse[] var63 = new Mouse[var62];
                                                                                                                                                    Object[] var53 = var52.toArray(
                                                                                                                                                        var63
                                                                                                                                                    );
                                                                                                                                                    Mouse[] var54 = (Mouse[])var53;
                                                                                                                                                    var36.f1404 = var54;
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var75
                                                                                                                                                        )
                                                                                                                                                        != -1061366317
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label790;
                                                                                                                                                    }

                                                                                                                                                    var75 ^= 1803084249;
                                                                                                                                                    RawMouseUtil var37 = this;
                                                                                                                                                    Mouse[] var38 = var37.f1404;
                                                                                                                                                    int var39 = var38.length;
                                                                                                                                                    if (var39
                                                                                                                                                        == (
                                                                                                                                                            326073187
                                                                                                                                                                ^ var75
                                                                                                                                                        )
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var75
                                                                                                                                                            )
                                                                                                                                                            != -1686381800
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label796;
                                                                                                                                                        }

                                                                                                                                                        var75 ^= 1781371112;
                                                                                                                                                        RawMouseUtil var40 = this;
                                                                                                                                                        String var55 = blzyfndobm(
                                                                                                                                                            m1192(),
                                                                                                                                                            var75
                                                                                                                                                        );
                                                                                                                                                        var40.m1182(
                                                                                                                                                            var55
                                                                                                                                                        );
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var75
                                                                                                                                                            )
                                                                                                                                                            != -904438693
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label795;
                                                                                                                                                        }
                                                                                                                                                        break label821;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable var85) {
                                                                                                                                                    var100 = var85;
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var75
                                                                                                                                                    )) {
                                                                                                                                                        case -1686381800:
                                                                                                                                                            break label769;
                                                                                                                                                        case -1676679415:
                                                                                                                                                            break label762;
                                                                                                                                                        case -1328784967:
                                                                                                                                                            break label816;
                                                                                                                                                        case -1246279304:
                                                                                                                                                            break label765;
                                                                                                                                                        case -1186341632:
                                                                                                                                                            break label772;
                                                                                                                                                        case -1061366317:
                                                                                                                                                            break label775;
                                                                                                                                                        case -949640743:
                                                                                                                                                            break label763;
                                                                                                                                                        case -904438693:
                                                                                                                                                            break label771;
                                                                                                                                                        case -810448184:
                                                                                                                                                            break label764;
                                                                                                                                                        case -678858917:
                                                                                                                                                            break label773;
                                                                                                                                                        case -558003342:
                                                                                                                                                            break label768;
                                                                                                                                                        case -309935487:
                                                                                                                                                            break label770;
                                                                                                                                                        case 873780242:
                                                                                                                                                            break label774;
                                                                                                                                                        case 1430707425:
                                                                                                                                                            break label767;
                                                                                                                                                        case 1864126129:
                                                                                                                                                            break label766;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }

                                                                                                                                                var75 = m1201(
                                                                                                                                                    var75,
                                                                                                                                                    730058584
                                                                                                                                                );

                                                                                                                                                RawMouseUtil var41;
                                                                                                                                                StringBuilder var58;
                                                                                                                                                String var71;
                                                                                                                                                label823: {
                                                                                                                                                    label824: {
                                                                                                                                                        try {
                                                                                                                                                            var41 = this;
                                                                                                                                                            StringBuilder var56 = new StringBuilder();
                                                                                                                                                            String var64 = blzyfndobm(
                                                                                                                                                                m1191(),
                                                                                                                                                                var75
                                                                                                                                                            );
                                                                                                                                                            StringBuilder var57 = var56.append(
                                                                                                                                                                var64
                                                                                                                                                            );
                                                                                                                                                            RawMouseUtil var65 = this;
                                                                                                                                                            Mouse[] var66 = var65.f1404;
                                                                                                                                                            int var67 = var66.length;
                                                                                                                                                            var58 = var57.append(
                                                                                                                                                                var67
                                                                                                                                                            );
                                                                                                                                                            RawMouseUtil var68 = this;
                                                                                                                                                            Mouse[] var69 = var68.f1404;
                                                                                                                                                            int var70 = var69.length;
                                                                                                                                                            byte var4 = (byte)(
                                                                                                                                                                955036730
                                                                                                                                                                    ^ var75
                                                                                                                                                            );
                                                                                                                                                            if (var70
                                                                                                                                                                == var4
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var75
                                                                                                                                                                    )
                                                                                                                                                                    != -949640743
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label860;
                                                                                                                                                                }

                                                                                                                                                                var75 ^= 2121150137;
                                                                                                                                                                var71 = blzyfndobm(
                                                                                                                                                                    m1197(),
                                                                                                                                                                    var75
                                                                                                                                                                );
                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                        var75
                                                                                                                                                                    )
                                                                                                                                                                    != 873780242
                                                                                                                                                                    )
                                                                                                                                                                 {
                                                                                                                                                                    break label795;
                                                                                                                                                                }
                                                                                                                                                                break label824;
                                                                                                                                                            }
                                                                                                                                                        } catch (Throwable var84) {
                                                                                                                                                            var100 = var84;
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case -1686381800:
                                                                                                                                                                    break label769;
                                                                                                                                                                case -1676679415:
                                                                                                                                                                    break label762;
                                                                                                                                                                case -1328784967:
                                                                                                                                                                    break label816;
                                                                                                                                                                case -1246279304:
                                                                                                                                                                    break label765;
                                                                                                                                                                case -1186341632:
                                                                                                                                                                    break label772;
                                                                                                                                                                case -1061366317:
                                                                                                                                                                    break label775;
                                                                                                                                                                case -949640743:
                                                                                                                                                                    break label763;
                                                                                                                                                                case -904438693:
                                                                                                                                                                    break label771;
                                                                                                                                                                case -810448184:
                                                                                                                                                                    break label764;
                                                                                                                                                                case -678858917:
                                                                                                                                                                    break label773;
                                                                                                                                                                case -558003342:
                                                                                                                                                                    break label768;
                                                                                                                                                                case -309935487:
                                                                                                                                                                    break label770;
                                                                                                                                                                case 873780242:
                                                                                                                                                                    break label774;
                                                                                                                                                                case 1430707425:
                                                                                                                                                                    break label767;
                                                                                                                                                                case 1864126129:
                                                                                                                                                                    break label766;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        var75 ^= 777674004;

                                                                                                                                                        try {
                                                                                                                                                            var71 = blzyfndobm(
                                                                                                                                                                m1195(),
                                                                                                                                                                var75
                                                                                                                                                            );
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != -1246279304
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label790;
                                                                                                                                                            }

                                                                                                                                                            var75 ^= 1816642756;
                                                                                                                                                            break label823;
                                                                                                                                                        } catch (Throwable var83) {
                                                                                                                                                            var100 = var83;
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case -1686381800:
                                                                                                                                                                    break label769;
                                                                                                                                                                case -1676679415:
                                                                                                                                                                    break label762;
                                                                                                                                                                case -1328784967:
                                                                                                                                                                    break label816;
                                                                                                                                                                case -1246279304:
                                                                                                                                                                    break label765;
                                                                                                                                                                case -1186341632:
                                                                                                                                                                    break label772;
                                                                                                                                                                case -1061366317:
                                                                                                                                                                    break label775;
                                                                                                                                                                case -949640743:
                                                                                                                                                                    break label763;
                                                                                                                                                                case -904438693:
                                                                                                                                                                    break label771;
                                                                                                                                                                case -810448184:
                                                                                                                                                                    break label764;
                                                                                                                                                                case -678858917:
                                                                                                                                                                    break label773;
                                                                                                                                                                case -558003342:
                                                                                                                                                                    break label768;
                                                                                                                                                                case -309935487:
                                                                                                                                                                    break label770;
                                                                                                                                                                case 873780242:
                                                                                                                                                                    break label774;
                                                                                                                                                                case 1430707425:
                                                                                                                                                                    break label767;
                                                                                                                                                                case 1864126129:
                                                                                                                                                                    break label766;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var75 = m1201(
                                                                                                                                                        var75,
                                                                                                                                                        580518665
                                                                                                                                                    );

                                                                                                                                                    label463: {
                                                                                                                                                        label462: {
                                                                                                                                                            label897: {
                                                                                                                                                                try {
                                                                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                            var75
                                                                                                                                                                        )
                                                                                                                                                                        != 32492901
                                                                                                                                                                        )
                                                                                                                                                                     {
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                } catch (IllegalAccessException var81) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                        var75
                                                                                                                                                                    )) {
                                                                                                                                                                        case 549768283:
                                                                                                                                                                            break label462;
                                                                                                                                                                        case 1430481960:
                                                                                                                                                                            break label897;
                                                                                                                                                                        default:
                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                "Error in hash"
                                                                                                                                                                            );
                                                                                                                                                                    }
                                                                                                                                                                }

                                                                                                                                                                try {
                                                                                                                                                                    throw new IllegalAccessException();
                                                                                                                                                                } catch (IllegalAccessException var80) {
                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                        var75
                                                                                                                                                                    )) {
                                                                                                                                                                        case 549768283:
                                                                                                                                                                            break label462;
                                                                                                                                                                        case 1430481960:
                                                                                                                                                                            break;
                                                                                                                                                                        default:
                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                "Error in hash"
                                                                                                                                                                            );
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }

                                                                                                                                                            var75 = 1498648138
                                                                                                                                                                ^ var75;
                                                                                                                                                            break label463;
                                                                                                                                                        }

                                                                                                                                                        var75 = m1201(
                                                                                                                                                            var75,
                                                                                                                                                            937654852
                                                                                                                                                        );
                                                                                                                                                    }

                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var75
                                                                                                                                                        )
                                                                                                                                                        != -1612767622
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label547;
                                                                                                                                                    }

                                                                                                                                                    var75 ^= 688573988;
                                                                                                                                                }

                                                                                                                                                try {
                                                                                                                                                    StringBuilder var59 = var58.append(
                                                                                                                                                        var71
                                                                                                                                                    );
                                                                                                                                                    String var60 = var59.toString();
                                                                                                                                                    var41.m1182(
                                                                                                                                                        var60
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var75
                                                                                                                                                        )
                                                                                                                                                        != -678858917
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        break label791;
                                                                                                                                                    }

                                                                                                                                                    var75 ^= 521680001;
                                                                                                                                                    break label820;
                                                                                                                                                } catch (Throwable var82) {
                                                                                                                                                    var100 = var82;
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var75
                                                                                                                                                    )) {
                                                                                                                                                        case -1686381800:
                                                                                                                                                            break label769;
                                                                                                                                                        case -1676679415:
                                                                                                                                                            break label762;
                                                                                                                                                        case -1328784967:
                                                                                                                                                            break label816;
                                                                                                                                                        case -1246279304:
                                                                                                                                                            break label765;
                                                                                                                                                        case -1186341632:
                                                                                                                                                            break label772;
                                                                                                                                                        case -1061366317:
                                                                                                                                                            break label775;
                                                                                                                                                        case -949640743:
                                                                                                                                                            break label763;
                                                                                                                                                        case -904438693:
                                                                                                                                                            break label771;
                                                                                                                                                        case -810448184:
                                                                                                                                                            break label764;
                                                                                                                                                        case -678858917:
                                                                                                                                                            break label773;
                                                                                                                                                        case -558003342:
                                                                                                                                                            break label768;
                                                                                                                                                        case -309935487:
                                                                                                                                                            break label770;
                                                                                                                                                        case 873780242:
                                                                                                                                                            break label774;
                                                                                                                                                        case 1430707425:
                                                                                                                                                            break label767;
                                                                                                                                                        case 1864126129:
                                                                                                                                                            break label766;
                                                                                                                                                        default:
                                                                                                                                                            throw new IOException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            label557:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var75
                                                                                                                                                )) {
                                                                                                                                                    case 183619871:
                                                                                                                                                        var75 ^= 1145948408;
                                                                                                                                                        break label557;
                                                                                                                                                    case 482814317:
                                                                                                                                                        break;
                                                                                                                                                    case 974004861:
                                                                                                                                                        break label557;
                                                                                                                                                    case 1804713569:
                                                                                                                                                    default:
                                                                                                                                                        break label859;
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            label441: {
                                                                                                                                                label440: {
                                                                                                                                                    label898: {
                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != 105736609
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                        } catch (RuntimeException var79) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case -1487126117:
                                                                                                                                                                    break label898;
                                                                                                                                                                case -394716263:
                                                                                                                                                                    break label440;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        try {
                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                        } catch (RuntimeException var78) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case -1487126117:
                                                                                                                                                                    break;
                                                                                                                                                                case -394716263:
                                                                                                                                                                    break label440;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var75 ^= 1873504332;
                                                                                                                                                    break label441;
                                                                                                                                                }

                                                                                                                                                var75 = m1201(
                                                                                                                                                    var75,
                                                                                                                                                    642761484
                                                                                                                                                );
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var75
                                                                                                                                                )
                                                                                                                                                != -637074440
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                break label791;
                                                                                                                                            }

                                                                                                                                            var75 = m1201(
                                                                                                                                                var75,
                                                                                                                                                2125068565
                                                                                                                                            );
                                                                                                                                        }

                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                var75
                                                                                                                                            )
                                                                                                                                            == 793299795
                                                                                                                                            )
                                                                                                                                         {
                                                                                                                                            label512:
                                                                                                                                            while (true) {
                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                    var75
                                                                                                                                                )) {
                                                                                                                                                    case 91473108:
                                                                                                                                                        var75 ^= 608911396;
                                                                                                                                                        break label512;
                                                                                                                                                    case 328099562:
                                                                                                                                                    default:
                                                                                                                                                        break label793;
                                                                                                                                                    case 398288934:
                                                                                                                                                        break label512;
                                                                                                                                                    case 1644179328:
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            label418: {
                                                                                                                                                label417: {
                                                                                                                                                    label416: {
                                                                                                                                                        try {
                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                    var75
                                                                                                                                                                )
                                                                                                                                                                != 254463141
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                        } catch (IOException var77) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case 219335282:
                                                                                                                                                                    break label416;
                                                                                                                                                                case 1446382112:
                                                                                                                                                                    break label417;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }

                                                                                                                                                        try {
                                                                                                                                                            throw new IOException();
                                                                                                                                                        } catch (IOException var76) {
                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                var75
                                                                                                                                                            )) {
                                                                                                                                                                case 219335282:
                                                                                                                                                                    break;
                                                                                                                                                                case 1446382112:
                                                                                                                                                                    break label417;
                                                                                                                                                                default:
                                                                                                                                                                    throw new IOException(
                                                                                                                                                                        "Error in hash"
                                                                                                                                                                    );
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var75 = m1201(
                                                                                                                                                        var75,
                                                                                                                                                        1811352052
                                                                                                                                                    );
                                                                                                                                                    break label418;
                                                                                                                                                }

                                                                                                                                                var75 ^= 546542078;
                                                                                                                                            }

                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                    var75
                                                                                                                                                )
                                                                                                                                                == 1386907089
                                                                                                                                                )
                                                                                                                                             {
                                                                                                                                                while (true) {
                                                                                                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                        var75
                                                                                                                                                    )) {
                                                                                                                                                        case 33908285:
                                                                                                                                                            var75 = 1046648776
                                                                                                                                                                ^ var75;
                                                                                                                                                            return;
                                                                                                                                                        case 540253083:
                                                                                                                                                        default:
                                                                                                                                                            break label857;
                                                                                                                                                        case 1854716003:
                                                                                                                                                            break;
                                                                                                                                                        case 2144733685:
                                                                                                                                                            return;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            break label795;
                                                                                                                                        }
                                                                                                                                        break label792;
                                                                                                                                    }

                                                                                                                                    var75 = m1201(
                                                                                                                                        var75,
                                                                                                                                        590597197
                                                                                                                                    );
                                                                                                                                    break label814;
                                                                                                                                }

                                                                                                                                var75 ^= 648788891;
                                                                                                                                break label814;
                                                                                                                            }

                                                                                                                            var75 ^= 768013121;
                                                                                                                            break label814;
                                                                                                                        }

                                                                                                                        var75 = m1201(
                                                                                                                            var75,
                                                                                                                            215774755
                                                                                                                        );
                                                                                                                        break label814;
                                                                                                                    }

                                                                                                                    var75 ^= 60599893;
                                                                                                                    break label814;
                                                                                                                }

                                                                                                                var75 ^= 952749740;
                                                                                                                break label814;
                                                                                                            }

                                                                                                            var75 = m1201(
                                                                                                                var75,
                                                                                                                1065524454
                                                                                                            );
                                                                                                            break label814;
                                                                                                        }

                                                                                                        var75 ^= 1325266452;
                                                                                                        break label814;
                                                                                                    }

                                                                                                    var75 = m1201(
                                                                                                        var75,
                                                                                                        105200665
                                                                                                    );
                                                                                                    break label814;
                                                                                                }

                                                                                                var75 = m1201(
                                                                                                    var75, 681221930
                                                                                                );
                                                                                                break label814;
                                                                                            }

                                                                                            var75 = m1201(
                                                                                                var75, 1818799345
                                                                                            );
                                                                                            break label814;
                                                                                        }

                                                                                        var75 = m1201(var75, 33783002);
                                                                                        break label814;
                                                                                    }

                                                                                    var75 = m1201(var75, 1876650641);
                                                                                    break label814;
                                                                                }

                                                                                var75 ^= 1403575800;
                                                                                break label814;
                                                                            }

                                                                            var75 ^= 1832771008;
                                                                        }

                                                                        Throwable var17 = var100;
                                                                        Throwable var72 = var17;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            != -1454228528) {
                                                                            break label860;
                                                                        }

                                                                        var75 = 1688174340 ^ var75;
                                                                        RawMouseUtil var18 = this;
                                                                        Mouse[] var44 = f1398;
                                                                        var18.f1404 = var44;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            == -1918254093) {
                                                                            var75 = 873800121 ^ var75;
                                                                            Logger var19 = Client.LOGGER;
                                                                            String var45 = blzyfndobm(m1193(), var75);
                                                                            Throwable var3 = var72;
                                                                            var19.error(var45, var3);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                                == 755027514) {
                                                                                var75 = 206704617 ^ var75;
                                                                                RawMouseUtil var20 = this;
                                                                                String var46 = blzyfndobm(
                                                                                    m1194(), var75
                                                                                );
                                                                                var20.m1182(var46);
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var75
                                                                                    )
                                                                                    != 1334882674) {
                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var75
                                                                                                )
                                                                                                != 219335282
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var75
                                                                                            )
                                                                                            == (1968217936 ^ var75)) {
                                                                                            int var102 = 1822735756
                                                                                                ^ var75;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var75
                                                                                                    )
                                                                                                    == 1334882674
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var75
                                                                                                    )
                                                                                                    == (
                                                                                                        549010848
                                                                                                            ^ var75
                                                                                                    )) {
                                                                                                int var103 = 117989546
                                                                                                    ^ var75;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var75 = 1573245276 ^ var75;
                                                                                return;
                                                                            }
                                                                            break label859;
                                                                        }
                                                                        break label832;
                                                                    }

                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                                != -1612767622
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            == (2032431289 ^ var75)) {
                                                                            int var121 = 1299310450 ^ var75;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                                    == -658648079
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var75
                                                                                    )
                                                                                    == (1655771446 ^ var75)) {
                                                                                var121 = 195412718 ^ var75;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var75
                                                                                        )
                                                                                        == 1396084738
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var75
                                                                                        )
                                                                                        == (2093346120 ^ var75)) {
                                                                                    var121 = 1058292673 ^ var75;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var75
                                                                                            )
                                                                                            == 1062140306
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var75
                                                                                            )
                                                                                            == (35104373 ^ var75)) {
                                                                                        var121 = 1840470915 ^ var75;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var75
                                                                                                )
                                                                                                == -1676679415
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var75
                                                                                                )
                                                                                                == (1056825541 ^ var75)
                                                                                            )
                                                                                         {
                                                                                            var121 = 2023460778 ^ var75;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            != -1526271229
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == (391499446 ^ var75)) {
                                                                        int var135 = 896300208 ^ var75;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                                == -1918254093
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                                == (1761012907 ^ var75)) {
                                                                            var135 = 458818246 ^ var75;
                                                                            throw new IllegalAccessException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        != -1252992365
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                    != (1595732354 ^ var75)
                                                            );

                                                            int var134 = 939604202 ^ var75;
                                                            throw new IOException("double");
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -810448184
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                == (315590542 ^ var75)) {
                                                                int var119 = 1454682220 ^ var75;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == 1430707425
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == (1881296227 ^ var75)) {
                                                                    var119 = 1715743913 ^ var75;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 933172072) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                            == (1680109312 ^ var75)) {
                                                            int var116 = 1876951005 ^ var75;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1246279304
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                    == (1255389988 ^ var75)) {
                                                                var116 = 285914927 ^ var75;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == -1061366317
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == (1557235460 ^ var75)) {
                                                                    var116 = 347676319 ^ var75;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 2082917195) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                        == (2023960432 ^ var75)) {
                                                        int var126 = 1103726451 ^ var75;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1574943175
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                == (550628133 ^ var75)) {
                                                            var126 = 471556402 ^ var75;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -678858917
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                    == (1593570170 ^ var75)) {
                                                                var126 = 999893064 ^ var75;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == -637074440
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                        == (1738258531 ^ var75)) {
                                                                    var126 = 367218312 ^ var75;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            == -558003342
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                                            == (690463412 ^ var75)) {
                                                                        var126 = 1381933521 ^ var75;
                                                                        throw new IOException();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1864126129) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (610594643 ^ var75)) {
                                                    int var108 = 1908703501 ^ var75;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 793299795
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75)
                                                            == (1450387279 ^ var75)) {
                                                        var108 = 332966447 ^ var75;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -309935487) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (1686939369 ^ var75));

                                        int var110 = 87723902 ^ var75;
                                        throw new IllegalAccessException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1530432359) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (548095962 ^ var75)) {
                                            int var104 = 1625385432 ^ var75;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1454228528
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1868630252 ^ var75)) {
                                                var104 = 2000572290 ^ var75;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -949640743
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (194162567 ^ var75)) {
                                                    var104 = 544429849 ^ var75;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 1386907089) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (44932053 ^ var75)) {
                                        int var112 = 990410900 ^ var75;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 873780242
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1516235962 ^ var75)) {
                                            var112 = 680785443 ^ var75;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -904438693
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1056633192 ^ var75)) {
                                                var112 = 1902181927 ^ var75;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1686381800) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (1726332416 ^ var75));

                            int var115 = 645445200 ^ var75;
                            throw new IOException("double");
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != 755027514) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (1326015268 ^ var75));

                        int var107 = 213181879 ^ var75;
                        throw new IllegalAccessException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1328784967) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (391872376 ^ var75));

                    int var101 = 1446268247 ^ var75;
                    throw new IOException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -1186341632) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != (1154094549 ^ var75));

                int var111 = 1573814549 ^ var75;
                throw new RuntimeException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -14257271) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1771906328 ^ var75)) {
                    int var131 = 1943615733 ^ var75;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == -1487126117
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (405120841 ^ var75)) {
                        var131 = 767892526 ^ var75;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 549768283
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1785926646 ^ var75)) {
                            var131 = 2022609277 ^ var75;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) != -394716263) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (1616302322 ^ var75)) {
                    int var10000 = 1763268739 ^ var75;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == 697396514
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var75) == (270341202 ^ var75)) {
                        var10000 = 1745055497 ^ var75;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    private void m1177(Mouse[] par0) {
        int var67;
        label459: {
            label458: {
                label457: {
                    label502: {
                        label455: {
                            label454: {
                                label453: {
                                    label503: {
                                        label451: {
                                            label483: {
                                                var67 = 2135907774 ^ 832011503 ^ 1290872830;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 289944952) {
                                                    var67 ^= 1938263454;
                                                    Object var2 = null;
                                                    ArrayList var5 = (ArrayList)var2;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1921754741) {
                                                        break label483;
                                                    }

                                                    var67 ^= 271377768;
                                                    byte var10 = (byte)(1635937881 ^ var67);
                                                    int var6 = var10;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 202601163) {
                                                        var67 = 514325874 ^ var67;

                                                        label448:
                                                        while (true) {
                                                            int var11 = var6;
                                                            Mouse[] var3 = par0;
                                                            int var40 = var3.length;
                                                            if (var11 >= var40) {
                                                                var67 = 1961045070 ^ var67;
                                                                ArrayList var36 = var5;
                                                                if (var36 == null) {
                                                                    var67 = 1655839811 ^ var67;
                                                                    return;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == 1580596008) {
                                                                    var67 = 2082728182 ^ var67;
                                                                    RawMouseUtil var37 = this;
                                                                    ArrayList var47 = var5;
                                                                    ArrayList var54 = var5;
                                                                    int var55 = var54.size();
                                                                    Mouse[] var56 = new Mouse[var55];
                                                                    Object[] var48 = var47.toArray(var56);
                                                                    Mouse[] var49 = (Mouse[])var48;
                                                                    var37.f1404 = var49;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == -1087718245) {
                                                                        var67 = 2001553037 ^ var67;
                                                                        RawMouseUtil var38 = this;
                                                                        var38.clearDeltas();
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            == 88115440) {
                                                                            var67 = 2077357021 ^ var67;
                                                                            RawMouseUtil var39 = this;
                                                                            String var50 = blzyfndobm(m1198(), var67);
                                                                            var39.m1182(var50);
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                == -607185381) {
                                                                                var67 = 302858725 ^ var67;
                                                                                return;
                                                                            }
                                                                            break label454;
                                                                        }
                                                                        break label453;
                                                                    }
                                                                    break label503;
                                                                }
                                                                break label451;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -114517669) {
                                                                break label503;
                                                            }

                                                            var67 = 539058607 ^ var67;
                                                            Mouse[] var12 = par0;
                                                            int var41 = var6;
                                                            Mouse var13 = var12[var41];
                                                            Mouse var7 = var13;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -131623902) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != -131623902
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != (596815504 ^ var67)
                                                                );

                                                                int var92 = 1190907030 ^ var67;
                                                                throw new RuntimeException("double");
                                                            }

                                                            var67 = 865494450 ^ var67;
                                                            Mouse var14 = var7;
                                                            byte var15 = (byte)((var14.poll()) ? 1 : 0);
                                                            label431:
                                                            if (var15 != (1821546294 ^ var67)) {
                                                                var67 ^= 450737552;
                                                                ArrayList var16 = var5;
                                                                if (var16 != null) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != -1300687565) {
                                                                        break label457;
                                                                    }

                                                                    var67 ^= 840415257;
                                                                    ArrayList var17 = var5;
                                                                    Mouse var42 = var7;
                                                                    boolean var18 = var17.add(var42);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != 583325178) {
                                                                        break;
                                                                    }

                                                                    var67 ^= 422730449;
                                                                } else {
                                                                    label416:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                            case 87631214:
                                                                                var67 ^= 723903176;
                                                                                break label416;
                                                                            case 1541164873:
                                                                                break;
                                                                            case 1926360380:
                                                                            default:
                                                                                break label455;
                                                                            case 2076240919:
                                                                                break label416;
                                                                        }
                                                                    }
                                                                }

                                                                Mouse var19 = var7;
                                                                Component var20 = var19.getX();
                                                                float var21 = m1180(var20);
                                                                int var22 = (int)var21;
                                                                int var8 = var22;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    != -346684558) {
                                                                    break label502;
                                                                }

                                                                var67 ^= 1293160517;
                                                                Mouse var23 = var7;
                                                                Component var24 = var23.getY();
                                                                float var25 = m1180(var24);
                                                                int var26 = (int)var25;
                                                                int var9 = var26;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    != -2080997032) {
                                                                    break label457;
                                                                }

                                                                var67 ^= 1881637098;
                                                                int var27 = var8;
                                                                if (var27 == (1616466113 ^ var67)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != 46827019) {
                                                                        break label502;
                                                                    }

                                                                    var67 = 392733211 ^ var67;
                                                                    int var28 = var9;
                                                                    if (var28 == (1999762138 ^ var67)) {
                                                                        var67 = 944913600 ^ var67;
                                                                        break label431;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != -1181772077) {
                                                                        break label458;
                                                                    }

                                                                    var67 = 133876453 ^ var67;
                                                                } else {
                                                                    label404:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                            case 179137580:
                                                                                var67 ^= 278030590;
                                                                                break label404;
                                                                            case 404457758:
                                                                            default:
                                                                                break label451;
                                                                            case 766380592:
                                                                                break label404;
                                                                            case 1744225172:
                                                                        }
                                                                    }
                                                                }

                                                                RawMouseUtil var29 = this;
                                                                int var43 = var8;
                                                                int var4 = var9;
                                                                var29.m1178(var43, var4);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    != -2040937989) {
                                                                    break;
                                                                }

                                                                var67 ^= 1068037669;
                                                            } else {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    != 1687468467) {
                                                                    break label455;
                                                                }

                                                                var67 ^= 1233959513;
                                                                ArrayList var30 = var5;
                                                                if (var30 != null) {
                                                                    label425:
                                                                    while (true) {
                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                            case 132799769:
                                                                                var67 ^= 1786635125;
                                                                                break label425;
                                                                            case 275935410:
                                                                            default:
                                                                                break label448;
                                                                            case 380992566:
                                                                                break;
                                                                            case 1832221834:
                                                                                break label425;
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != 686910329) {
                                                                        break label457;
                                                                    }

                                                                    var67 = 177223740 ^ var67;
                                                                    Mouse[] var51 = par0;
                                                                    int var52 = var51.length;
                                                                    ArrayList var31 = new ArrayList(var52);
                                                                    var5 = var31;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != 2087758489) {
                                                                        break label458;
                                                                    }

                                                                    var67 = 205086340 ^ var67;
                                                                    byte var32 = (byte)(599215063 ^ var67);
                                                                    int var57 = var32;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        != 498753209) {
                                                                        break label459;
                                                                    }

                                                                    var67 ^= 823086815;

                                                                    while (true) {
                                                                        int var33 = var57;
                                                                        int var44 = var6;
                                                                        if (var33 >= var44) {
                                                                            var67 = 1621594400 ^ var67;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != -1862491837) {
                                                                                break label453;
                                                                            }

                                                                            var67 = m1201(var67, 2131766545);

                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var67
                                                                                    )
                                                                                    != 156138449) {
                                                                                    throw null;
                                                                                }

                                                                                throw new IOException();
                                                                            } catch (IOException var61) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var67
                                                                                )) {
                                                                                    case -925228198:
                                                                                        var67 = m1201(var67, 443852095);
                                                                                        break;
                                                                                    case 1753074120:
                                                                                        var67 = m1201(var67, 1314936941);
                                                                                        break;
                                                                                    default:
                                                                                        throw new IOException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != 461310626) {
                                                                                break label459;
                                                                            }

                                                                            var67 = 202125134 ^ var67;
                                                                            break;
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != -1782568896) {
                                                                            break label459;
                                                                        }

                                                                        var67 ^= 779252102;
                                                                        ArrayList var34 = var5;
                                                                        Mouse[] var45 = par0;
                                                                        int var53 = var57;
                                                                        Mouse var46 = var45[var53];
                                                                        boolean var35 = var34.add(var46);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != -430726031) {
                                                                            break label459;
                                                                        }

                                                                        var67 = 728827926 ^ var67;
                                                                        var57 += 398163097 ^ var67;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                            != -1109662528) {
                                                                            break label457;
                                                                        }

                                                                        label354:
                                                                        while (true) {
                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                var67
                                                                            )) {
                                                                                case 234575581:
                                                                                    var67 ^= 1905828174;
                                                                                case 751789227:
                                                                                    break label354;
                                                                                case 1112081093:
                                                                                    break;
                                                                                case 1993494924:
                                                                                default:
                                                                                    break label454;
                                                                            }
                                                                        }

                                                                        try {
                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)
                                                                                != 98900973) {
                                                                                throw null;
                                                                            }

                                                                            throw new RuntimeException();
                                                                        } catch (RuntimeException var63) {
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var67
                                                                            )) {
                                                                                case 824110771:
                                                                                    var67 = m1201(var67, 377494294);
                                                                                    break;
                                                                                case 1437943147:
                                                                                    var67 = m1201(var67, 437612141);
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                                != -2061617661) {
                                                                                break label503;
                                                                            }

                                                                            var67 = m1201(var67, 1645986760);
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var6 += 1331940891 ^ var67;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 2065592530) {
                                                                break label454;
                                                            }

                                                            label375:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)) {
                                                                    case 164696113:
                                                                        var67 ^= 365957905;
                                                                        break label375;
                                                                    case 459007429:
                                                                        break;
                                                                    case 544458122:
                                                                    default:
                                                                        break label483;
                                                                    case 976628737:
                                                                        break label375;
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var67)
                                                                    != 263988982) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var62) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var67)) {
                                                                    case -711006118:
                                                                        var67 = 1390636273 ^ var67;
                                                                        break;
                                                                    case 15764089:
                                                                        var67 = m1201(var67, 676241589);
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    != 1116049360) {
                                                                    break label459;
                                                                }

                                                                var67 = m1201(var67, 2004165329);
                                                            }
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -2040937989) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                        == (1369911197 ^ var67)) {
                                                        int var83 = 915432974 ^ var67;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 202601163
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                == (454696462 ^ var67)) {
                                                            var83 = 373736980 ^ var67;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 289944952
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                    == (1358441510 ^ var67)) {
                                                                var83 = 656186429 ^ var67;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == 583325178
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                                        == (1685941080 ^ var67)) {
                                                                    var83 = 1013627976 ^ var67;
                                                                    throw new RuntimeException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1269111091) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1852804449 ^ var67)) {
                                                    int var103 = 1594438407 ^ var67;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1921754741
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                            == (821951583 ^ var67)) {
                                                        var103 = 1627529054 ^ var67;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1580596008) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != (1195306189 ^ var67));

                                        int var93 = 1599073621 ^ var67;
                                        throw new IOException("double");
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -2061617661) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (748122588 ^ var67)) {
                                            int var94 = 688536329 ^ var67;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1087718245
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1000221697 ^ var67)) {
                                                var94 = 740729170 ^ var67;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -114517669
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1604586090 ^ var67)
                                                    )
                                                 {
                                                    var94 = 367863682 ^ var67;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1753074120
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67)
                                                            == (1071801478 ^ var67)) {
                                                        var94 = 1106931838 ^ var67;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1862491837) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (864935290 ^ var67)) {
                                        int var98 = 2129734357 ^ var67;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 88115440
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1617139153 ^ var67)) {
                                            var98 = 2037683884 ^ var67;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1437943147
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1833826023 ^ var67)) {
                                                var98 = 1108170912 ^ var67;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -607185381) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1931467690 ^ var67)) {
                                    int var101 = 1896630339 ^ var67;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 2065592530
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (82425268 ^ var67)) {
                                        var101 = 1306747642 ^ var67;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 1687468467) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != (1696987927 ^ var67));

                        int var10000 = 121865464 ^ var67;
                        throw new RuntimeException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -346684558) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1999598448 ^ var67)) {
                            int var81 = 452567771 ^ var67;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 46827019
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (270495283 ^ var67)) {
                                var81 = 724600187 ^ var67;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1300687565) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1535654241 ^ var67)) {
                        int var87 = 870880897 ^ var67;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1109662528
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (576935176 ^ var67)) {
                            var87 = 651850617 ^ var67;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 686910329
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1661662931 ^ var67)) {
                                var87 = 1930204126 ^ var67;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -2080997032
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (996809906 ^ var67)) {
                                    var87 = 1480438346 ^ var67;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -711006118
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1741153225 ^ var67)) {
                                        var87 = 865377133 ^ var67;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != -1181772077) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (2095747786 ^ var67)) {
                    int var72 = 870847177 ^ var67;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 2087758489
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (464295202 ^ var67)) {
                        var72 = 2092809704 ^ var67;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) != 498753209) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1172489680 ^ var67)) {
                int var74 = 527116369 ^ var67;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -925228198
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1388300651 ^ var67)) {
                    var74 = 520375795 ^ var67;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -430726031
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1604223799 ^ var67)) {
                        var74 = 1472590320 ^ var67;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 1116049360
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (2145212678 ^ var67)) {
                            var74 = 937662371 ^ var67;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == -1782568896
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (2045555118 ^ var67)) {
                                var74 = 1106841957 ^ var67;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 824110771
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1415822936 ^ var67)) {
                                    var74 = 374433202 ^ var67;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == 461310626
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var67) == (1256480905 ^ var67)) {
                                        var74 = 418026543 ^ var67;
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

    private void m1178(int par0, int par1) {
        int var31 = 389740674 ^ 1715554830 ^ 1290872830;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -329995375) {
            var31 ^= 2098883510;

            while (true) {
                RawMouseUtil var3 = this;
                AtomicLong var12 = var3.f1401;
                long var13 = var12.get();
                long var8 = var13;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 76019234) {
                    break;
                }

                var31 = 1229626515 ^ var31;
                long var15 = var8;
                int var17 = unpackX(var15);
                int var4 = par0;
                int var18 = var17 + var4;
                long var24 = var8;
                int var26 = unpackY(var24);
                int var5 = par1;
                int var27 = var26 + var5;
                long var19 = m1179(var18, var27);
                long var10 = var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1322455736) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1322455736) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1057769056 ^ var31));

                    int var35 = 2142091771 ^ var31;
                    throw new IllegalAccessException("double");
                }

                var31 = 1899942928 ^ var31;
                RawMouseUtil var21 = this;
                AtomicLong var22 = var21.f1401;
                long var28 = var8;
                long var6 = var10;
                byte var23 = (byte)((var22.compareAndSet(var28, var6)) ? 1 : 0);
                if (var23 != (2028254791 ^ var31)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -953830853) {
                        var31 = 643460714 ^ var31;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -953830853) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1556584597 ^ var31));

                    int var10000 = 720786493 ^ var31;
                    throw new IOException("double");
                }

                var31 = m1201(var31, 947144835);
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -329995375) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1906409303 ^ var31)) {
                int var36 = 849564380 ^ var31;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 76019234
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1873457287 ^ var31)) {
                    var36 = 873525365 ^ var31;
                    throw new RuntimeException();
                }
            }
        }
    }

    private static long m1179(int par0, int par1) {
        int var18 = 1107745486 ^ 46249471 ^ 601264164;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 412088491) {
            var18 = 708527096 ^ var18;
            int var2 = par0;
            long var6 = var2;
            byte var3 = (byte)(1227537613 ^ var18);
            long var8 = var6 << var3;
            int var12 = par1;
            long var13 = var12;
            long var4 = 4294967295L;
            long var15 = var13 & var4;
            return var8 | var15;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1230366570) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (864009111 ^ var18)) {
                int var10000 = 1243456700 ^ var18;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 412088491
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1649204369 ^ var18)) {
                    var10000 = 2057775076 ^ var18;
                    throw new RuntimeException();
                }
            }
        }
    }

    private static float m1180(Component par0) {
        int var8;
        label119: {
            label131: {
                var8 = 340633361 ^ 2000350094 ^ 601264164;
                label108:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 84862426) {
                    var8 = 787201398 ^ var8;
                    Component var1 = par0;
                    if (var1 != null) {
                        var8 ^= 1319866003;
                        Component var2 = par0;
                        float var18 = var2.getPollData();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 118455025) {
                            var8 = 1241447724 ^ var8;
                            return var18;
                        }
                        break label131;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1918045803) {
                        break label119;
                    }

                    var8 = 1581802966 ^ var8;
                    float var3 = 0.0F;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -2146426663) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -2146426663) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1932277208 ^ var8));

                        int var11 = 1804040570 ^ var8;
                        throw new RuntimeException("double");
                    }

                    label115:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                            case 218355702:
                                var8 ^= 642975696;
                                break label115;
                            case 577871285:
                            default:
                                break label108;
                            case 1396244741:
                                break label115;
                            case 1429783658:
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var8) != 188539144) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var7) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var8)) {
                            case -1299702184:
                                var8 = 1473582021 ^ var8;
                                break;
                            case 691350010:
                                var8 = 77772081 ^ var8;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 203456626) {
                        break label119;
                    }

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var8)) {
                            case 250584735:
                                var8 = 681247356 ^ var8;
                                return var3;
                            case 358641884:
                                return var3;
                            case 826700582:
                            default:
                                break label131;
                            case 1780114166:
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 84862426) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (731859997 ^ var8));

                int var10000 = 625375133 ^ var8;
                throw new IllegalAccessException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1299702184) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1809362641 ^ var8)) {
                    int var14 = 851522612 ^ var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 118455025
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (170225751 ^ var8)) {
                        var14 = 1704276781 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 691350010
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1155872565 ^ var8)) {
                            var14 = 1056135883 ^ var8;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 1224250259
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (779474331 ^ var8)) {
                                var14 = 1389925137 ^ var8;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1918045803) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (615631991 ^ var8)) {
                int var12 = 2040179364 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 203456626
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (648083844 ^ var8)) {
                    var12 = 2107779420 ^ var8;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    private static ControllerEnvironment m1181() throws ReflectiveOperationException {
        Throwable var9;
        label623: {
            int var62;
            label578: {
                label577: {
                    label576: {
                        label624: {
                            label638: {
                                label572: {
                                    label571: {
                                        label570: {
                                            label569: {
                                                label626: {
                                                    label589: {
                                                        int var52 = 1585942900 ^ 618517186 ^ 601264164;
                                                        var62 = 407782992 ^ var52;
                                                        String var0 = blzyfndobm(m1184(), var62);
                                                        String var1 = blzyfndobm(m1185(), var62);
                                                        String var11 = System.getProperty(var0, var1);
                                                        String var40 = blzyfndobm(m1186(), var62);
                                                        byte var12 = (byte)((var11.startsWith(var40)) ? 1 : 0);
                                                        String var39;
                                                        if (var12 != (1103271362 ^ var62)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 236236306) {
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                            != 236236306
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != (1428122903 ^ var62)
                                                                );

                                                                int var78 = 1331916506 ^ var62;
                                                                throw new IllegalAccessException("double");
                                                            }

                                                            var62 ^= 141914055;
                                                            var39 = blzyfndobm(m1188(), var62);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1304416298) {
                                                                break label624;
                                                            }

                                                            label563:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)) {
                                                                    case 248790494:
                                                                        var62 ^= 1845089322;
                                                                        break label563;
                                                                    case 457183016:
                                                                    default:
                                                                        break label638;
                                                                    case 627711495:
                                                                        break label563;
                                                                    case 1507265523:
                                                                }
                                                            }

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)
                                                                    != 106388789) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var56) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                    case -626379813:
                                                                        var62 = m1201(var62, 235646761);
                                                                        break;
                                                                    case 577859961:
                                                                        var62 = m1201(var62, 1360054141);
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1426634093
                                                                )
                                                             {
                                                                break label624;
                                                            }

                                                            label556:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)) {
                                                                    case 2568360:
                                                                        break;
                                                                    case 57119056:
                                                                        var62 ^= 1882726040;
                                                                        break label556;
                                                                    case 292438518:
                                                                    default:
                                                                        break label578;
                                                                    case 1469360203:
                                                                        break label556;
                                                                }
                                                            }
                                                        } else {
                                                            label549:
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)) {
                                                                    case 258556901:
                                                                        var62 ^= 1892010306;
                                                                        break label549;
                                                                    case 753041238:
                                                                        break;
                                                                    case 1539537438:
                                                                    default:
                                                                        break label589;
                                                                    case 1628920663:
                                                                        break label549;
                                                                }
                                                            }

                                                            var39 = blzyfndobm(m1187(), var62);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -2009406463
                                                                )
                                                             {
                                                                break label626;
                                                            }

                                                            var62 ^= 878816074;
                                                        }

                                                        String var2 = var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 725073488) {
                                                            break label569;
                                                        }

                                                        var62 = 1015498829 ^ var62;
                                                        String var13 = var2;
                                                        Class var14 = Class.forName(var13);
                                                        byte var41 = (byte)(971095943 ^ var62);
                                                        Class[] var42 = new Class[var41];
                                                        Constructor var15 = var14.getDeclaredConstructor(var42);
                                                        Constructor var3 = var15;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -821167047) {
                                                            break label570;
                                                        }

                                                        var62 = 1982426551 ^ var62;
                                                        Constructor var16 = var3;
                                                        byte var43 = (byte)(1338561073 ^ var62);
                                                        var16.setAccessible((var43 != 0));
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 2118553986) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != 2118553986
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != (373571999 ^ var62)
                                                            );

                                                            int var102 = 858626882 ^ var62;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var62 = 823578379 ^ var62;
                                                        Class<ControllerEnvironment> var17 = ControllerEnvironment.class;
                                                        String var18 = var17.getName();
                                                        java.util.logging.Logger var19 = java.util.logging.Logger.getLogger(
                                                            var18
                                                        );
                                                        java.util.logging.Logger var4 = var19;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -151983653) {
                                                            break label570;
                                                        }

                                                        var62 = 1324170957 ^ var62;
                                                        Object var20 = null;
                                                        Level var5 = (Level)var20;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -2120671311) {
                                                            break label571;
                                                        }

                                                        var62 = 515853436 ^ var62;
                                                        byte var21 = (byte)(780955530 ^ var62);
                                                        byte var6 = var21;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1952676945) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != 1952676945
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != (709989835 ^ var62)
                                                            );

                                                            int var97 = 916608014 ^ var62;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var62 = 1020993372 ^ var62;

                                                        label592: {
                                                            try {
                                                                java.util.logging.Logger var22 = var4;
                                                                Level var23 = var22.getLevel();
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != -1833204048) {
                                                                    break label569;
                                                                }

                                                                var62 ^= 406987664;
                                                                var5 = var23;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != 1353357872) {
                                                                    break label626;
                                                                }

                                                                var62 ^= 1611031606;
                                                                java.util.logging.Logger var24 = var4;
                                                                Level var44 = Level.WARNING;
                                                                var24.setLevel(var44);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != 1352252291) {
                                                                    break label589;
                                                                }

                                                                var62 ^= 1920337902;
                                                                byte var25 = (byte)(409284767 ^ var62);
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != -1020689168) {
                                                                    break label572;
                                                                }

                                                                var62 ^= 667698261;
                                                                var6 = var25;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != -45373863) {
                                                                    break label571;
                                                                }

                                                                var62 ^= 957017910;
                                                            } catch (SecurityException var61) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                    case -1833204048:
                                                                        var62 = m1201(var62, 419237508);
                                                                        break;
                                                                    case -1020689168:
                                                                        var62 = m1201(var62, 315576012);
                                                                        break;
                                                                    case -45373863:
                                                                        var62 = m1201(var62, 889391769);
                                                                        break;
                                                                    case 1352252291:
                                                                        var62 = 1622755618 ^ var62;
                                                                        break;
                                                                    case 1353357872:
                                                                        var62 = 12528916 ^ var62;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != 1431564944) {
                                                                    break label576;
                                                                }

                                                                var62 ^= 537249930;
                                                                break label592;
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 891084776) {
                                                                break label638;
                                                            }

                                                            var62 = 1462135926 ^ var62;

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)
                                                                    != 234085912) {
                                                                    throw null;
                                                                }

                                                                throw new IOException();
                                                            } catch (IOException var55) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                    case -1943028646:
                                                                        var62 = 1524710580 ^ var62;
                                                                        break;
                                                                    case -1887860621:
                                                                        var62 = 2055993905 ^ var62;
                                                                        break;
                                                                    default:
                                                                        throw new IOException("Error in hash");
                                                                }
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1529240056) {
                                                                break label572;
                                                            }

                                                            var62 = 566984167 ^ var62;
                                                        }

                                                        ControllerEnvironment var7;
                                                        try {
                                                            Constructor var26 = var3;
                                                            byte var45 = (byte)(716158680 ^ var62);
                                                            Object[] var46 = new Object[var45];
                                                            Object var27 = var26.newInstance(var46);
                                                            ControllerEnvironment var28 = (ControllerEnvironment)var27;
                                                            var7 = var28;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1434302145) {
                                                                break label576;
                                                            }

                                                            var62 ^= 1475310429;
                                                        } catch (Throwable var60) {
                                                            Throwable var79 = var60;
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                case 1434302145:
                                                                    var62 = 749138081 ^ var62;

                                                                    while (true) {
                                                                        try {
                                                                            Throwable var33 = var79;
                                                                            var9 = var33;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                != 810169288) {
                                                                                break label572;
                                                                            }

                                                                            var62 ^= 1395510764;
                                                                            break;
                                                                        } catch (Throwable var59) {
                                                                            var79 = var59;
                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                var62
                                                                            )) {
                                                                                case 810169288:
                                                                                    var62 ^= 0;
                                                                                    break;
                                                                                default:
                                                                                    throw new RuntimeException(
                                                                                        "Error in hash"
                                                                                    );
                                                                            }
                                                                        }
                                                                    }

                                                                    byte var34 = var6;
                                                                    if (var34 == (1428458389 ^ var62)) {
                                                                        var62 = m1201(var62, 912900113);
                                                                        break label623;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != -1457234774) {
                                                                        while (true) {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                    != -1943028646
                                                                            ) {
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                == (1394218275 ^ var62)) {
                                                                                int var81 = 891466792 ^ var62;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var62
                                                                                        )
                                                                                        == -1369583800
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var62
                                                                                        )
                                                                                        == (700891297 ^ var62)) {
                                                                                    int var82 = 1648225195 ^ var62;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var62
                                                                                            )
                                                                                            == -1457234774
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var62
                                                                                            )
                                                                                            == (347507140 ^ var62)) {
                                                                                        int var83 = 2106560969 ^ var62;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }

                                                                    var62 ^= 573295521;

                                                                    try {
                                                                        java.util.logging.Logger var35 = var4;
                                                                        Level var48 = var5;
                                                                        var35.setLevel(var48);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                            != -1199963741) {
                                                                            break label577;
                                                                        }

                                                                        var62 ^= 376920643;
                                                                    } catch (SecurityException var58) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                            case -1199963741:
                                                                                var62 ^= 1706515172;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var62
                                                                                    )
                                                                                    == -1782524288) {
                                                                                    var62 = 1911902548 ^ var62;
                                                                                    break label623;
                                                                                }
                                                                                break label569;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != 197186491) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                    != 197186491
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                != (128548830 ^ var62)
                                                                        );

                                                                        int var80 = 526064878 ^ var62;
                                                                        throw new RuntimeException("double");
                                                                    }

                                                                    var62 = 2132645363 ^ var62;

                                                                    try {
                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)
                                                                            != 182769770) {
                                                                            throw null;
                                                                        }

                                                                        throw new IllegalAccessException();
                                                                    } catch (IllegalAccessException var54) {
                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                            case -1449577806:
                                                                                var62 = 2016156024 ^ var62;
                                                                                break;
                                                                            case -215188448:
                                                                                var62 = m1201(var62, 863678634);
                                                                                break;
                                                                            default:
                                                                                throw new IOException("Error in hash");
                                                                        }
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        == 1761212785) {
                                                                        var62 = 1314026666 ^ var62;
                                                                        break label623;
                                                                    }
                                                                    break label569;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }

                                                        byte var29 = var6;
                                                        if (var29 == (2101396869 ^ var62)) {
                                                            var62 = 587924760 ^ var62;
                                                            return var7;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -368694229) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != -368694229
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    != (1480871781 ^ var62)
                                                            );

                                                            int var89 = 267657783 ^ var62;
                                                            throw new IOException("double");
                                                        }

                                                        var62 = 1142900655 ^ var62;

                                                        try {
                                                            java.util.logging.Logger var30 = var4;
                                                            Level var47 = var5;
                                                            var30.setLevel(var47);
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -889450159) {
                                                                break label577;
                                                            }

                                                            var62 ^= 1298112939;
                                                        } catch (SecurityException var57) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                case -889450159:
                                                                    var62 = 95577913 ^ var62;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        != -412145511) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                    != -412145511
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                                != (73109501 ^ var62)
                                                                        );

                                                                        int var84 = 2045729580 ^ var62;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var62 = 1655055758 ^ var62;
                                                                    return var7;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1610540021) {
                                                            break label578;
                                                        }

                                                        var62 = m1201(var62, 1640733288);

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var62) != 171617784) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var53) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var62)) {
                                                                case -1369583800:
                                                                    var62 = m1201(var62, 2129206050);
                                                                    break;
                                                                case -86318238:
                                                                    var62 = m1201(var62, 880410279);
                                                                    break;
                                                                default:
                                                                    throw new IOException("Error in hash");
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1494554203) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var62)) {
                                                                    case 261320779:
                                                                        var62 = 896098902 ^ var62;
                                                                        return var7;
                                                                    case 596583545:
                                                                    default:
                                                                        break label571;
                                                                    case 698669594:
                                                                        break;
                                                                    case 1471623910:
                                                                        return var7;
                                                                }
                                                            }
                                                        }
                                                        break label571;
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1352252291) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                            != (1101636360 ^ var62)
                                                    );

                                                    int var96 = 1532167333 ^ var62;
                                                    throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -2009406463) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (716548681 ^ var62)
                                                        )
                                                     {
                                                        int var113 = 2089917771 ^ var62;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1353357872
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                == (1076458830 ^ var62)) {
                                                            var113 = 1733780963 ^ var62;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -215188448) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1520962169 ^ var62)) {
                                                    int var107 = 658142128 ^ var62;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -1833204048
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                            == (1410159148 ^ var62)) {
                                                        var107 = 108982479 ^ var62;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -1782524288
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                == (727397741 ^ var62)) {
                                                            var107 = 308333017 ^ var62;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -86318238
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                    == (1871798204 ^ var62)) {
                                                                var107 = 1039797629 ^ var62;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        == 1761212785
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                        == (1253369568 ^ var62)) {
                                                                    var107 = 1760260406 ^ var62;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                            == 725073488
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                            == (1320771049 ^ var62)) {
                                                                        var107 = 104273860 ^ var62;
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
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 443178019) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (851464605 ^ var62)) {
                                                int var103 = 1173859089 ^ var62;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -151983653
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1084865921 ^ var62)
                                                    )
                                                 {
                                                    var103 = 13634964 ^ var62;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -821167047
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                            == (527260861 ^ var62)) {
                                                        var103 = 142185377 ^ var62;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -228719382
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                                == (483552558 ^ var62)) {
                                                            var103 = 450486190 ^ var62;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1494554203) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (157891751 ^ var62)) {
                                            int var98 = 311469874 ^ var62;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -1449577806
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (18146160 ^ var62)) {
                                                var98 = 262008488 ^ var62;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -2120671311
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (464355510 ^ var62)) {
                                                    var98 = 1053437194 ^ var62;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -45373863
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62)
                                                            == (1028155874 ^ var62)) {
                                                        var98 = 137931358 ^ var62;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1020689168) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1983532876 ^ var62)) {
                                        int var93 = 1623216217 ^ var62;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1529240056
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (886795044 ^ var62)) {
                                            var93 = 474305226 ^ var62;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 810169288
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1850867979 ^ var62)) {
                                                var93 = 1625679348 ^ var62;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 891084776) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != (1612811330 ^ var62));

                            int var92 = 1943551266 ^ var62;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1426634093) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (480078774 ^ var62)) {
                                int var10000 = 932377331 ^ var62;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1304416298
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (981363785 ^ var62)) {
                                    var10000 = 1516247978 ^ var62;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != 1434302145) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (403844241 ^ var62)) {
                            int var90 = 513173191 ^ var62;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 1431564944
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1584375541 ^ var62)) {
                                var90 = 598275721 ^ var62;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -889450159) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (715093913 ^ var62)) {
                        int var86 = 385887439 ^ var62;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == 577859961
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1529449249 ^ var62)) {
                            var86 = 351677249 ^ var62;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == -1199963741
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) == (1110922090 ^ var62)) {
                                var86 = 1178813151 ^ var62;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != -1610540021) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var62) != (2090517666 ^ var62));

            int var85 = 1123096011 ^ var62;
            throw new IOException("double");
        }

        Throwable var36 = var9;
        throw var36;
    }

    private void m1182(String par0) {
        int var14 = 1974864623 ^ 2117014153 ^ 1290872830;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 994180290) {
            var14 = 1430207932 ^ var14;
            RawMouseUtil var2 = this;
            Consumer var6 = var2.f1402;
            if (var6 == null) {
                var14 = 351766151 ^ var14;
            } else {
                label120: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -1833430752) {
                        var14 = 478929455 ^ var14;

                        try {
                            RawMouseUtil var7 = this;
                            Consumer var8 = var7.f1402;
                            String var3 = par0;
                            var8.accept(var3);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1994850392) {
                                break label120;
                            }

                            var14 ^= 1350814576;
                        } catch (Throwable var16) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                case 1994850392:
                                    var14 = 1198304389 ^ var14;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1300391026) {
                                        var14 ^= 651972458;
                                        Logger var10 = Client.LOGGER;
                                        String var11 = blzyfndobm(m1199(), var14);
                                        var10.error(var11, var16);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2069896995) {
                                            var14 = 1775011655 ^ var14;
                                            return;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 1300391026) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1789418623 ^ var14)) {
                                            int var26 = 1600204555 ^ var14;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2069896995
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1356751031 ^ var14)) {
                                                var26 = 98297513 ^ var14;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -218539046) {
                            break label120;
                        }

                        var14 = 1401574154 ^ var14;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var14) != 181245071) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var15) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var14)) {
                                case -343615694:
                                    var14 = 1391023203 ^ var14;
                                    break;
                                case 1856750472:
                                    var14 = m1201(var14, 38582004);
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2093904936) {
                            var14 = 154749478 ^ var14;
                            return;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -1833430752) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (287171192 ^ var14)) {
                            int var28 = 2058215381 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 2093904936
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1679189800 ^ var14)) {
                                var28 = 1601044435 ^ var14;
                                throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != -218539046) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1244545839 ^ var14)) {
                        int var30 = 1987957207 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1994850392
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (164824065 ^ var14)) {
                            var30 = 1438187895 ^ var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == -343615694
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (802096400 ^ var14)) {
                                var30 = 1795615090 ^ var14;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) != 889464088) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1021302999 ^ var14)) {
                    int var10000 = 1353728580 ^ var14;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 1856750472
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (766722305 ^ var14)) {
                        var10000 = 1486703410 ^ var14;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == 994180290
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var14) == (1288338912 ^ var14)) {
                            var10000 = 613518239 ^ var14;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }
    }

    private static void m1183(long par0) {
        int var9;
        label116: {
            var9 = 780423672 ^ 553566793 ^ 601264164;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1835015337) {
                var9 ^= 384756934;

                try {
                    long var2 = par0;
                    Thread.sleep(var2);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -635995495) {
                        break label116;
                    }

                    var9 ^= 1090021449;
                } catch (InterruptedException var11) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                        case -635995495:
                            var9 = 472022001 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 990160145) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 990160145) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (221707002 ^ var9));

                                int var18 = 254508090 ^ var9;
                                throw new RuntimeException("double");
                            }

                            var9 = 1377083008 ^ var9;
                            Thread var6 = Thread.currentThread();
                            var6.interrupt();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1415556845) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1415556845) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1072653591 ^ var9));

                                int var10000 = 232777168 ^ var9;
                                throw new RuntimeException("double");
                            }

                            var9 = 1654925586 ^ var9;
                            return;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -573294381) {
                    var9 = 522484891 ^ var9;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 49570775) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var10) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                            case -1164553424:
                                var9 = 804238667 ^ var9;
                                break;
                            case 620223499:
                                var9 = m1201(var9, 1545831596);
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -974390935) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -974390935) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (71489856 ^ var9));

                            int var22 = 1708195776 ^ var9;
                            throw new IOException("double");
                        }

                        var9 = m1201(var9, 795696157);
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -573294381) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (559999487 ^ var9)) {
                    int var19 = 83999555 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1164553424
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1527552649 ^ var9)) {
                        var19 = 1664800038 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1835015337
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1064115509 ^ var9)) {
                            var19 = 478588897 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -635995495) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1870873818 ^ var9));

        int var23 = 983335769 ^ var9;
        throw new IllegalAccessException("double");
    }

    static {
        f1411[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1411[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1411[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1411[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1411[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1411[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1411[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1411[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1411[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1411[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1411[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1411[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1411[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var7 = 1285668203 ^ 1451883624 ^ Integer.parseInt("1245271640");
        int var4 = new Random(-6192444806383459415L).nextInt();
        f1408 = 364243739 ^ var4;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -2138522918) {
            var7 = 178386528 ^ var7;
            byte var0 = (byte)(1521541435 ^ var7);
            Mouse[] var1 = new Mouse[var0];
            f1398 = var1;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -2138522918) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1250073945 ^ var7)) {
                    int var10000 = 1142842282 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -712570406
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (420232781 ^ var7)) {
                        var10000 = 629360932 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String blzyfndobm(byte[] par0, int par1) {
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
        String var29 = f1410;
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
                byte[] var88 = var11;
                Charset var91 = StandardCharsets.UTF_16BE;
                return new String(var88, var91);
            }

            byte[] var34 = var11;
            int var67 = var12;
            byte var85 = var34[var67];
            byte[] var89 = var8;
            int var6 = var12;
            byte[] var7 = var8;
            int var93 = var7.length;
            int var92 = var6 % var93;
            byte var90 = var89[var92];
            int var86 = var85 ^ var90;
            byte var87 = (byte)var86;
            var34[var67] = var87;
            var12++;
        }
    }

    private static byte[] m1184() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 0};
    }

    private static byte[] m1185() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 7};
    }

    private static byte[] m1186() {
        return new byte[]{0, 0, 0, 7, 0, 0, 0, 7};
    }

    private static byte[] m1187() {
        return new byte[]{0, 0, 0, 49, 0, 0, 0, 14};
    }

    private static byte[] m1188() {
        return new byte[]{0, 0, 0, 55, 0, 0, 0, 63};
    }

    private static byte[] m1189() {
        return new byte[]{0, 0, 0, 38, 0, 0, 0, 118};
    }

    private static byte[] m1190() {
        return new byte[]{0, 0, 0, 30, 0, 0, 0, -100};
    }

    private static byte[] m1191() {
        return new byte[]{0, 0, 0, 6, 0, 0, 0, -70};
    }

    private static byte[] m1192() {
        return new byte[]{0, 0, 0, 39, 0, 0, 0, -64};
    }

    private static byte[] m1193() {
        return new byte[]{0, 0, 0, 36, 0, 0, 0, -25};
    }

    private static byte[] m1194() {
        return new byte[]{0, 0, 0, 37, 0, 0, 1, 11};
    }

    private static byte[] m1195() {
        return new byte[]{0, 0, 0, 5, 0, 0, 1, 48};
    }

    private static byte[] m1196() {
        return new byte[]{0, 0, 0, 47, 0, 0, 1, 53};
    }

    private static byte[] m1197() {
        return new byte[]{0, 0, 0, 6, 0, 0, 1, 100};
    }

    private static byte[] m1198() {
        return new byte[]{0, 0, 0, 59, 0, 0, 1, 106};
    }

    private static byte[] m1199() {
        return new byte[]{0, 0, 0, 40, 0, 0, 1, -91};
    }

    private static byte[] m1200() {
        return new byte[]{
            49,
            94,
            48,
            64,
            50,
            25,
            49,
            93,
            54,
            83,
            49,
            92,
            48,
            86,
            49,
            102,
            48,
            90,
            50,
            89,
            49,
            87,
            54,
            93,
            49,
            70,
            48,
            64,
            56,
            92,
            50,
            80,
            54,
            66,
            48,
            31,
            54,
            82,
            50,
            83,
            53,
            64,
            54,
            81,
            49,
            24,
            56,
            85,
            50,
            84,
            54,
            91,
            48,
            84,
            54,
            75,
            50,
            28,
            53,
            95,
            54,
            94,
            49,
            70,
            56,
            71,
            50,
            65,
            54,
            24,
            48,
            117,
            54,
            93,
            50,
            84,
            53,
            87,
            54,
            69,
            49,
            90,
            56,
            70,
            50,
            118,
            54,
            89,
            48,
            95,
            54,
            76,
            50,
            64,
            53,
            89,
            54,
            92,
            49,
            90,
            56,
            87,
            50,
            71,
            54,
            115,
            48,
            95,
            54,
            78,
            50,
            91,
            53,
            68,
            54,
            95,
            49,
            88,
            56,
            95,
            50,
            80,
            54,
            88,
            48,
            69,
            49,
            92,
            51,
            83,
            55,
            77,
            51,
            22,
            54,
            91,
            49,
            83,
            51,
            64,
            55,
            88,
            51,
            22,
            54,
            86,
            49,
            83,
            51,
            91,
            55,
            92,
            51,
            75,
            54,
            31,
            49,
            91,
            51,
            88,
            55,
            73,
            51,
            77,
            54,
            69,
            49,
            28,
            51,
            114,
            55,
            80,
            51,
            74,
            54,
            84,
            49,
            81,
            51,
            66,
            55,
            120,
            51,
            86,
            54,
            85,
            49,
            96,
            51,
            87,
            55,
            78,
            51,
            113,
            54,
            95,
            49,
            66,
            51,
            67,
            55,
            77,
            51,
            125,
            54,
            95,
            49,
            68,
            51,
            95,
            55,
            75,
            51,
            87,
            54,
            95,
            49,
            95,
            51,
            83,
            55,
            87,
            51,
            76,
            54,
            97,
            49,
            94,
            51,
            67,
            55,
            94,
            51,
            81,
            54,
            95,
            49,
            67,
            55,
            80,
            56,
            78,
            55,
            19,
            55,
            92,
            49,
            95,
            55,
            65,
            56,
            76,
            55,
            71,
            55,
            21,
            49,
            66,
            55,
            69,
            56,
            86,
            55,
            67,
            55,
            69,
            49,
            84,
            55,
            85,
            56,
            2,
            55,
            19,
            55,
            64,
            49,
            66,
            55,
            88,
            56,
            87,
            55,
            84,
            55,
            21,
            49,
            71,
            55,
            80,
            56,
            87,
            55,
            90,
            55,
            89,
            49,
            93,
            55,
            80,
            56,
            25,
            55,
            90,
            55,
            91,
            49,
            65,
            55,
            68,
            56,
            77,
            49,
            101,
            54,
            84,
            57,
            64,
            50,
            24,
            48,
            89,
            49,
            88,
            54,
            64,
            57,
            68,
            50,
            93,
            48,
            20,
            49,
            94,
            54,
            91,
            57,
            71,
            50,
            77,
            48,
            64,
            49,
            23,
            54,
            69,
            57,
            88,
            50,
            84,
            48,
            88,
            49,
            94,
            54,
            91,
            57,
            80,
            50,
            24,
            48,
            82,
            49,
            86,
            54,
            92,
            57,
            91,
            50,
            93,
            48,
            80,
            57,
            83,
            53,
            95,
            51,
            67,
            55,
            93,
            49,
            93,
            53,
            21,
            50,
            86,
            51,
            91,
            52,
            71,
            56,
            86,
            49,
            85,
            50,
            16,
            51,
            90,
            52,
            93,
            56,
            24,
            49,
            67,
            50,
            81,
            51,
            67,
            52,
            18,
            56,
            85,
            49,
            94,
            50,
            69,
            51,
            71,
            52,
            87,
            56,
            3,
            49,
            17,
            50,
            69,
            51,
            71,
            52,
            91,
            56,
            86,
            49,
            86,
            50,
            16,
            51,
            66,
            52,
            83,
            56,
            86,
            49,
            88,
            50,
            92,
            51,
            88,
            52,
            83,
            56,
            24,
            49,
            88,
            50,
            94,
            51,
            68,
            52,
            71,
            56,
            76,
            49,
            119,
            54,
            89,
            49,
            91,
            48,
            94,
            54,
            86,
            49,
            85,
            54,
            24,
            49,
            70,
            48,
            93,
            54,
            19,
            49,
            88,
            54,
            86,
            49,
            91,
            48,
            70,
            54,
            90,
            49,
            80,
            54,
            84,
            49,
            91,
            48,
            72,
            54,
            86,
            49,
            17,
            54,
            74,
            49,
            83,
            48,
            69,
            54,
            19,
            49,
            92,
            54,
            87,
            49,
            71,
            48,
            65,
            54,
            86,
            49,
            17,
            54,
            81,
            49,
            92,
            48,
            66,
            54,
            70,
            49,
            69,
            49,
            64,
            52,
            81,
            54,
            71,
            50,
            17,
            53,
            81,
            49,
            92,
            52,
            64,
            54,
            69,
            50,
            69,
            53,
            24,
            49,
            84,
            52,
            81,
            54,
            89,
            50,
            93,
            53,
            93,
            49,
            86,
            52,
            11,
            54,
            16,
            50,
            68,
            53,
            75,
            49,
            91,
            52,
            94,
            54,
            87,
            50,
            17,
            53,
            78,
            49,
            83,
            52,
            94,
            54,
            89,
            50,
            93,
            53,
            84,
            49,
            83,
            52,
            16,
            54,
            89,
            50,
            95,
            53,
            72,
            49,
            71,
            52,
            68,
            51,
            24,
            49,
            93,
            56,
            92,
            57,
            90,
            57,
            86,
            57,
            75,
            49,
            85,
            49,
            71,
            56,
            17,
            52,
            80,
            57,
            95,
            52,
            65,
            48,
            77,
            49,
            64,
            57,
            25,
            49,
            93,
            49,
            67,
            56,
            17,
            52,
            87,
            57,
            94,
            52,
            69,
            48,
            24,
            49,
            71,
            57,
            76,
            49,
            68,
            49,
            64,
            56,
            94,
            52,
            75,
            57,
            69,
            52,
            84,
            48,
            92,
            49,
            15,
            57,
            25,
            49,
            65,
            49,
            67,
            56,
            88,
            52,
            87,
            57,
            86,
            52,
            17,
            48,
            78,
            49,
            85,
            57,
            87,
            49,
            93,
            49,
            92,
            56,
            93,
            52,
            88,
            57,
            17,
            52,
            88,
            48,
            86,
            49,
            68,
            57,
            76,
            49,
            64,
            49,
            17,
            56,
            95,
            57,
            89,
            52,
            70,
            53,
            71,
            49,
            84,
            50,
            93,
            55,
            94,
            53,
            77,
            53,
            71,
            55,
            80,
            50,
            16,
            55,
            85,
            53,
            81,
            53,
            71,
            55,
            86,
            50,
            95,
            55,
            95,
            53,
            86,
            53,
            81,
            55,
            86,
            50,
            68,
            55,
            84,
            53,
            92,
            53,
            15,
            55,
            21,
            50,
            69,
            55,
            66,
            53,
            93,
            53,
            20,
            55,
            27,
            50,
            66,
            55,
            80,
            53,
            79,
            53,
            93,
            55,
            91,
            50,
            64,
            55,
            68,
            53,
            76,
            53,
            20,
            55,
            71,
            50,
            85,
            55,
            66,
            53,
            91,
            53,
            85,
            55,
            91,
            50,
            16,
            55,
            80,
            53,
            94,
            53,
            64,
            55,
            80,
            50,
            66,
            55,
            17,
            53,
            74,
            53,
            81,
            55,
            86,
            50,
            95,
            55,
            95,
            53,
            86,
            53,
            81,
            55,
            86,
            50,
            68,
            55,
            88,
            53,
            86,
            53,
            83,
            49,
            126,
            54,
            88,
            51,
            93,
            57,
            84,
            54,
            85,
            49,
            92,
            54,
            25,
            51,
            64,
            57,
            87,
            54,
            16,
            49,
            72,
            54,
            76,
            51,
            86,
            57,
            84,
            54,
            89,
            49,
            75,
            54,
            81,
            51,
            20,
            57,
            74,
            54,
            81,
            49,
            79,
            54,
            25,
            51,
            89,
            57,
            87,
            54,
            69,
            49,
            75,
            54,
            92,
            51,
            20,
            57,
            81,
            54,
            94,
            49,
            72,
            54,
            76,
            51,
            64,
            57,
            24,
            54,
            67,
            49,
            76,
            54,
            88,
            51,
            64,
            57,
            77,
            54,
            67
        };
    }

    private static int m1201(int par0, int par1) {
        return par1 ^ par0;
    }
}
