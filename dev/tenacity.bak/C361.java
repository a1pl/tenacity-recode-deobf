package dev.tenacity;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C361 implements C389 {
    public static final C361 INSTANCE;
    public static final String NAME = "Tenacity";
    public static final String VERSION = "5.12.6";
    public static final C472 RELEASE;
    public static final Logger LOGGER;
    public static final File DIRECTORY;
    private final C385 f2250;
    private final C25 f2251;
    private final ExecutorService f2252;
    private final C165 f2253;
    private final C4 f2254;
    private final C273 f2255;
    private C344 f2256;
    private C255 f2257;
    private C384 f2258;
    private C433 f2259;
    private C50 f2260;
    private C473 f2261;
    private C159 f2262;
    private C145 f2263;
    private C66 f2264;
    public static boolean updateGuiScale;
    public static int prevGuiScale;
    private static int f2265;
    private transient int f2266;
    private static String[] f2267 = new String[13];

    public C361() {
        super();
        int var16 = 40602908 ^ 1966921288;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                case 121190309:
                    var16 = 854838049 ^ var16;
                case 384488194:
                    var16 = 1024269641 ^ 736577784 ^ Integer.parseInt("1397671364");
                    this.f2266 = 1106497372 ^ f2265;
                    var16 = 1801006269 ^ var16;
                    var16 = 279236195 ^ var16;
                    C361 var3 = this;
                    C385 var2 = new C385();
                    var3.f2250 = var2;
                    var16 = 433368019 ^ var16;
                    C361 var4 = this;
                    C25 var9 = new C25();
                    var4.f2251 = var9;
                    var16 = 1825645649 ^ var16;
                    C361 var5 = this;
                    ExecutorService var10 = Executors.newSingleThreadExecutor();
                    var5.f2252 = var10;
                    var16 = 1883061062 ^ var16;
                    C361 var6 = this;
                    C165 var11 = new C165();
                    var6.f2253 = var11;
                    var16 = 1272486517 ^ var16;
                    C361 var7 = this;
                    C4 var12 = new C4();
                    var7.f2254 = var12;
                    var16 = 2028307096 ^ var16;
                    C361 var8 = this;
                    C273 var13 = new C273();
                    var8.f2255 = var13;
                    return;
                case 888475227:
                    break;
                case 1232403612:
                default:
                    throw new IllegalAccessException();
            }
        }
    }

    public String getVersion() {
        StringBuilder var3;
        String var12;
        label99: {
            int var19 = 237011802 ^ 2102638641 ^ 812992687;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 406036002) {
                var19 = 942690937 ^ var19;
                StringBuilder var1 = new StringBuilder();
                String var6 = nzmnjcxlvc(m2263(), m2257(), var19);
                var3 = var1.append(var6);
                C472 var7 = RELEASE;
                C472 var2 = C472.PUBLIC;
                if (var7 == var2) {
                    var19 = m2264(var19, 1491865974);
                    var12 = nzmnjcxlvc(m2260(), m2257(), var19);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 517047897) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 517047897) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (19552422 ^ var19)) {
                                int var32 = 1568179486 ^ var19;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -1545952094
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (226050625 ^ var19)) {
                                    var32 = 2041757225 ^ var19;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var19 = 1873336487 ^ var19;
                    break label99;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -642707989) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -642707989) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1946472450 ^ var19));

                    int var31 = 1524745513 ^ var19;
                    throw new IOException("double");
                }

                var19 = 1066318194 ^ var19;
                StringBuilder var8 = new StringBuilder();
                String var13 = nzmnjcxlvc(m2261(), m2257(), var19);
                StringBuilder var9 = var8.append(var13);
                C472 var14 = RELEASE;
                String var15 = var14.getName();
                StringBuilder var10 = var9.append(var15);
                String var16 = nzmnjcxlvc(m2262(), m2257(), var19);
                StringBuilder var11 = var10.append(var16);
                var12 = var11.toString();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 633652858) {
                    var19 = 281267291 ^ var19;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var19) != 61777829) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var20) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var19)) {
                            case -1545952094:
                                var19 = m2264(var19, 1867299816);
                                break;
                            case -1243097646:
                                var19 = 1837831622 ^ var19;
                                break;
                            default:
                                throw new IOException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -641762335) {
                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != -1243097646) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1342724081 ^ var19)) {
                                    int var28 = 63720553 ^ var19;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -641762335
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1038442053 ^ var19)) {
                                        var28 = 1620937074 ^ var19;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1670857570
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1117323722 ^ var19)) {
                                            var28 = 1125586127 ^ var19;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }

                        var19 = 2001012496 ^ var19;
                        break label99;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 633652858) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1681038703 ^ var19)) {
                    int var10000 = 1151713906 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 406036002
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (775473891 ^ var19)) {
                        var10000 = 1093068658 ^ var19;
                        throw new IOException("double");
                    }
                }
            }
        }

        StringBuilder var4 = var3.append(var12);
        return var4.toString();
    }

    public final Color getClientColor() {
        int var7 = 134817772 ^ 452733040 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 335690137) {
            var7 = 1033034675 ^ var7;
            short var2 = (short)(521313388 ^ var7);
            short var3 = (short)(521313285 ^ var7);
            short var4 = (short)(521313361 ^ var7);
            return new Color(var2, var3, var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 335690137) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1708950776 ^ var7)) {
                int var10000 = 1115165712 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -124460032
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1678983086 ^ var7)) {
                    var10000 = 1402713211 ^ var7;
                    throw new RuntimeException();
                }
            }
        }
    }

    public final Color getAlternateClientColor() {
        int var7 = 1525500732 ^ 562017473 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1597880978) {
            var7 = 1058226411 ^ var7;
            byte var2 = (byte)(1962211237 ^ var7);
            short var3 = (short)(1962211102 ^ var7);
            short var4 = (short)(1962211175 ^ var7);
            return new Color(var2, var3, var4);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1482179125) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1785076092 ^ var7)) {
                int var10000 = 1206644919 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1597880978
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1438813304 ^ var7)) {
                    var10000 = 1456648524 ^ var7;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isEnabled(Class<? extends C73> par0) {
        int var13 = 1978324535 ^ 877644299 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1904040805) {
            var13 = 1070057553 ^ var13;
            C361 var2 = INSTANCE;
            C344 var5 = var2.f2256;
            Class var3 = par0;
            C73 var6 = var5.get(var3);
            C73 var4 = var6;
            label115:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1891427858) {
                var13 = 1718700791 ^ var13;
                C73 var7 = var4;
                if (var7 != null) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1127657897) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1127657897) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (1243391095 ^ var13));

                        int var25 = 1357897571 ^ var13;
                        throw new IOException("double");
                    }

                    var13 = 90585916 ^ var13;
                    C73 var8 = var4;
                    byte var9 = var8.isEnabled();
                    if (var9 != (755035401 ^ var13)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1745315913) {
                            var13 = 731920634 ^ var13;
                            byte var10 = (byte)(111203826 ^ var13);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 889630616) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 889630616) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (729094854 ^ var13));

                                int var24 = 1923304473 ^ var13;
                                throw new IllegalAccessException("double");
                            }

                            var13 = m2264(var13, 310033083);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var13) != 140976961) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var14) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var13)) {
                                    case -1496090048:
                                        var13 = 2089888616 ^ var13;
                                        break;
                                    case -1298771759:
                                        var13 = m2264(var13, 1578733114);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1113202947) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1113202947) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (763081011 ^ var13));

                                    int var23 = 1274141319 ^ var13;
                                    throw new IOException("double");
                                }

                                var13 = m2264(var13, 1020561103);
                                return (boolean)var10;
                            }
                        }
                        break label115;
                    }

                    var13 ^= 1421363023;
                } else {
                    var13 = 1373535347 ^ var13;
                }

                byte var30 = (byte)(2042145350 ^ var13);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -842706381) {
                    var13 = 757557417 ^ var13;
                    return (boolean)var30;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1526851718) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1946500217 ^ var13)) {
                    int var26 = 1491899616 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1745315913
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (705097355 ^ var13)) {
                        var26 = 1068681581 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -842706381
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1390024485 ^ var13)) {
                            var26 = 1908752552 ^ var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1891427858
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (830615859 ^ var13)) {
                                var26 = 627730335 ^ var13;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -1904040805) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (2015029351 ^ var13)) {
                    int var10000 = 482967635 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -1496090048
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1303459846 ^ var13)) {
                        var10000 = 329983663 ^ var13;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public C338 createDrag(C73 par0, String par1, float par2, float par3) {
        int var19 = 200803858 ^ 2100751173 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 903688130) {
            var19 ^= 1654543980;
            HashMap var5 = C323.draggables;
            String var6 = par1;
            C73 var8 = par0;
            String var9 = par1;
            float var10 = par2;
            float var11 = par3;
            C338 var7 = new C338(var8, var9, var10, var11);
            Object var12 = var5.put(var6, var7);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 556768417) {
                var19 = 1700120806 ^ var19;
                HashMap var13 = C323.draggables;
                String var16 = par1;
                Object var14 = var13.get(var16);
                return (C338)var14;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 903688130) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (76272145 ^ var19)) {
                int var10000 = 867086406 ^ var19;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 556768417
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1202701875 ^ var19)) {
                    var10000 = 1586971797 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 193059730
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1831572454 ^ var19)) {
                        var10000 = 14482967 ^ var19;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public C385 getEventProtocol() {
        int var5 = 1028731310 ^ 1959336529 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -815064445) {
            var5 = 1980371074 ^ var5;
            C361 var1 = this;
            return var1.f2250;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -815064445) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1370979361 ^ var5)) {
                int var10000 = 2106632253 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2134613648
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1379674841 ^ var5)) {
                    var10000 = 1881160648 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C25 getCloudDataManager() {
        int var5 = 1441131775 ^ 57669600 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 939171203) {
            var5 = 1104855289 ^ var5;
            C361 var1 = this;
            return var1.f2251;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 939171203) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (895877294 ^ var5)) {
                int var10000 = 216826201 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 959224393
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (308676282 ^ var5)) {
                    var10000 = 831809485 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ExecutorService getExecutorService() {
        int var5 = 1227883119 ^ 518983014 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1028799795) {
            var5 = 2053110169 ^ var5;
            C361 var1 = this;
            return var1.f2252;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -273813000) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1187162270 ^ var5)) {
                int var10000 = 1553019258 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1028799795
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (401739240 ^ var5)) {
                    var10000 = 618094815 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C165 getSideGui() {
        int var5 = 1623865311 ^ 1719985935 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1310931975) {
            var5 = 967650576 ^ var5;
            C361 var1 = this;
            return var1.f2253;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2092280696) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1371212552 ^ var5)) {
                int var10000 = 1936294808 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1310931975
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1087243221 ^ var5)) {
                    var10000 = 577759113 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C4 getSearchBar() {
        int var5 = 1664385778 ^ 627704645 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1319221053) {
            var5 = 915356503 ^ var5;
            C361 var1 = this;
            return var1.f2254;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 86479482) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1951660906 ^ var5)) {
                int var10000 = 1909087206 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1319221053
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (617093353 ^ var5)) {
                    var10000 = 1143788204 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C273 getPlayerStateManager() {
        int var5 = 282508450 ^ 631347878 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 672363864) {
            var5 = 1006847526 ^ var5;
            C361 var1 = this;
            return var1.f2255;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 672363864) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1930216029 ^ var5)) {
                int var10000 = 1240852823 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -938916759
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1577393420 ^ var5)) {
                    var10000 = 1732526852 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C344 getModuleCollection() {
        int var5 = 585641433 ^ 5822626 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1775374688) {
            var5 = 1652335146 ^ var5;
            C361 var1 = this;
            return var1.f2256;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2050424845) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (160304708 ^ var5)) {
                int var10000 = 43551403 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1775374688
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1964214317 ^ var5)) {
                    var10000 = 51993137 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C255 getScriptManager() {
        int var5 = 298278867 ^ 40921880 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 504619809) {
            var5 = 1032800166 ^ var5;
            C361 var1 = this;
            return var1.f2257;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 504619809) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (986481097 ^ var5)) {
                int var10000 = 1921818937 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -227942896
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2145350445 ^ var5)) {
                    var10000 = 2011726895 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public C384 getIntentAccount() {
        int var5 = 541592164 ^ 2016687452 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1078705339) {
            var5 = 2099227084 ^ var5;
            C361 var1 = this;
            return var1.f2258;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1464405288) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1785536452 ^ var5)) {
                int var10000 = 855115231 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1078705339
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (917310831 ^ var5)) {
                    var10000 = 532693004 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C433 getConfigManager() {
        int var5 = 1932977390 ^ 898264683 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1236397741) {
            var5 = 2121042297 ^ var5;
            C361 var1 = this;
            return var1.f2259;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1236397741) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1151912510 ^ var5)) {
                int var10000 = 1451199209 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1160403608
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1517135272 ^ var5)) {
                    var10000 = 1839219882 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C50 getAltManager() {
        int var5 = 879361849 ^ 1875599881 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1589554427) {
            var5 = 103302293 ^ var5;
            C361 var1 = this;
            return var1.f2260;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1589554427) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (723057344 ^ var5)) {
                int var10000 = 276725989 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1878820947
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1272011686 ^ var5)) {
                    var10000 = 1009981345 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C473 getCommandHandler() {
        int var5 = 1558113056 ^ 467065371 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1142174557) {
            var5 = 85329056 ^ var5;
            C361 var1 = this;
            return var1.f2261;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1142174557) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (453184913 ^ var5)) {
                int var10000 = 456024853 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1822692957
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (130837700 ^ var5)) {
                    var10000 = 1296393667 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public C159 getPingerUtils() {
        int var5 = 1729222128 ^ 1110934888 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1432829512) {
            var5 = 400082514 ^ var5;
            C361 var1 = this;
            return var1.f2262;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 341766952) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (768958659 ^ var5)) {
                int var10000 = 1784307560 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1432829512
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (880370462 ^ var5)) {
                    var10000 = 1461397542 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C145 getDiscordRPC() {
        int var5 = 1622866390 ^ 1136001972 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1681025432) {
            var5 = 1574425388 ^ var5;
            C361 var1 = this;
            return var1.f2263;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1970474762) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (913365394 ^ var5)) {
                int var10000 = 6012693 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1681025432
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (974723347 ^ var5)) {
                    var10000 = 760286170 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public C66 getDiscordAccount() {
        int var5 = 521929175 ^ 1761638060 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 860487330) {
            var5 = 1259903142 ^ var5;
            C361 var1 = this;
            return var1.f2264;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 860487330) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1039376606 ^ var5)) {
                int var10000 = 2146635952 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1804417936
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1199673263 ^ var5)) {
                    var10000 = 179201487 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setModuleCollection(C344 par0) {
        int var6 = 62437432 ^ 154052129 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -686115407) {
            var6 = 183054131 ^ var6;
            C361 var2 = this;
            C344 var3 = par0;
            var2.f2256 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -686115407) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1331025911 ^ var6)) {
                    int var10000 = 277358210 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -2141991895
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1031675263 ^ var6)) {
                        var10000 = 220562741 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setScriptManager(C255 par0) {
        int var6 = 792762222 ^ 853599467 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1856624977) {
            var6 = 1214233677 ^ var6;
            C361 var2 = this;
            C255 var3 = par0;
            var2.f2257 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 743717691) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1414755174 ^ var6)) {
                    int var10000 = 200847766 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1856624977
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (890915890 ^ var6)) {
                        var10000 = 1989995231 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void setIntentAccount(C384 par0) {
        int var6 = 319363226 ^ 629821144 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 934344552) {
            var6 = 139002286 ^ var6;
            C361 var2 = this;
            C384 var3 = par0;
            var2.f2258 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 934344552) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1566665021 ^ var6)) {
                    int var10000 = 689037324 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1979251224
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1810258682 ^ var6)) {
                        var10000 = 789369939 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setConfigManager(C433 par0) {
        int var6 = 1218020142 ^ 1308823091 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1216467567) {
            var6 = 1538578266 ^ var6;
            C361 var2 = this;
            C433 var3 = par0;
            var2.f2259 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1792579395) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1716692079 ^ var6)) {
                    int var10000 = 474065630 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1216467567
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1353008767 ^ var6)) {
                        var10000 = 1497153497 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void setAltManager(C50 par0) {
        int var6 = 1054694790 ^ 1956328469 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -778499613) {
            var6 = 1891808922 ^ var6;
            C361 var2 = this;
            C50 var3 = par0;
            var2.f2260 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1468841264) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (861995335 ^ var6)) {
                    int var10000 = 1098570520 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -778499613
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1136209904 ^ var6)) {
                        var10000 = 1060650489 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setCommandHandler(C473 par0) {
        int var6 = 1283609792 ^ 1001889237 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 973344210) {
            var6 = 2030364191 ^ var6;
            C361 var2 = this;
            C473 var3 = par0;
            var2.f2261 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -232571607) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1690119483 ^ var6)) {
                    int var10000 = 1627504418 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 973344210
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (736456451 ^ var6)) {
                        var10000 = 1789226070 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void setPingerUtils(C159 par0) {
        int var6 = 319962967 ^ 578449314 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 149471952) {
            var6 = 2112945033 ^ var6;
            C361 var2 = this;
            C159 var3 = par0;
            var2.f2262 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -412148069) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1770862349 ^ var6)) {
                    int var10000 = 698099503 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 149471952
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1909573734 ^ var6)) {
                        var10000 = 1440366349 ^ var6;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void setDiscordRPC(C145 par0) {
        int var6 = 248583708 ^ 1702209150 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -561002902) {
            var6 = 403126595 ^ var6;
            C361 var2 = this;
            C145 var3 = par0;
            var2.f2263 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 515247218) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1966413268 ^ var6)) {
                    int var10000 = 612925228 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -561002902
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1704324570 ^ var6)) {
                        var10000 = 782505433 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setDiscordAccount(C66 par0) {
        int var6 = 415566704 ^ 533788429 ^ 812992687;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1157257583) {
            var6 = 1144320381 ^ var6;
            C361 var2 = this;
            C66 var3 = par0;
            var2.f2264 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1700647557) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (843218499 ^ var6)) {
                    int var10000 = 29980142 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1157257583
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (805778622 ^ var6)) {
                        var10000 = 516809078 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f2267[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2267[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f2267[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f2267[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f2267[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f2267[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f2267[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f2267[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f2267[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f2267[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f2267[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f2267[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f2267[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var13 = 320444642 ^ 730209177 ^ Integer.parseInt("1397671364");
        int var10 = new Random(-1045916880212601056L).nextInt();
        f2265 = -124480248 ^ var10;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == 1586116091) {
            var13 = 1475824111 ^ var13;
            C361 var0 = new C361();
            INSTANCE = var0;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -516916607) {
                var13 ^= 1651559280;
                C472 var3 = C472.PUBLIC;
                RELEASE = var3;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -222945022) {
                    var13 ^= 250097317;
                    String var4 = nzmnjcxlvc(m2258(), m2257(), var13);
                    Logger var5 = LogManager.getLogger(var4);
                    LOGGER = var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -2047388630) {
                        var13 = 452995516 ^ var13;
                        Minecraft var1 = mc;
                        File var7 = var1.mcDataDir;
                        String var2 = nzmnjcxlvc(m2259(), m2257(), var13);
                        File var6 = new File(var7, var2);
                        DIRECTORY = var6;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != -516916607) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1138528785 ^ var13)) {
                    int var16 = 215543162 ^ var13;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -2047388630
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1591020204 ^ var13)) {
                        var16 = 1571587240 ^ var13;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == -222945022
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) == (1704448535 ^ var13)) {
                            var16 = 1858965006 ^ var13;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != 1586116091) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var13) != (2064832631 ^ var13));

            int var10000 = 1482966438 ^ var13;
            throw new IOException("double");
        }
    }

    public static String nzmnjcxlvc(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2257() {
        return new byte[]{13, 47, 69, 7, 79, 3, 43, 50, 67, 70, 29, 44, 42, 52, 111, 83, 79, 83, 8, 14, 20};
    }

    private static byte[] m2258() {
        return new byte[]{-62, -29, 112, 103, 121, 94, 18, 109, 118, 16, 44, 124, 31, 105, 89, 31, 118, 27};
    }

    private static byte[] m2259() {
        return new byte[]{-62, -30, 114, 99, 120, 95, 24, 108, 114, 16, 44, 125, 29, 109, 88, 30, 124, 26};
    }

    private static byte[] m2260() {
        return new byte[0];
    }

    private static byte[] m2261() {
        return new byte[]{-62, -31, 112, 21, 118, 31};
    }

    private static byte[] m2262() {
        return new byte[]{-62, -31, 112, 28};
    }

    private static byte[] m2263() {
        return new byte[]{-63, -32, 115, 5, 126, 25, 30, 50, 119, 77, 47, 50, 28, 53};
    }

    private static int m2264(int par0, int par1) {
        return par0 ^ par1;
    }
}
