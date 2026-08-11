package dev.tenacity.utils.client.addons.api;


import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Random;
import jdk.nashorn.api.scripting.JSObject;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ScriptModule extends Module {
    private final HashMap<String, JSObject> f934;
    private final File f935;
    private boolean f936;
    private static int f937;
    private transient int f938;
    private static String[] f939 = new String[17];

    public ScriptModule(String par0, String par1, HashMap<String, JSObject> par2, String par3, File par4) {
        int var20 = 415088584 ^ 1264036307;
        ScriptModule var6 = this;
        String var7 = par0;
        C16 var8 = C16.SCRIPTS;
        String var9 = par1;
        var6./* $VF: Unable to resugar constructor */<init>(var7, var8, var9);

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var20)) {
                case 43374910:
                    var20 = 1147841120 ^ var20;
                case 274565236:
                    var20 = 746172135 ^ 48729 ^ Integer.parseInt("1006218437");
                    this.f938 = 1936336971 ^ f937;
                    var20 = m884(var20, 645039588);
                    var20 = 976970420 ^ var20;
                    ScriptModule var10 = this;
                    boolean var14 = true;
                    var10.f936 = var14;
                    var20 = 289277777 ^ var20;
                    ScriptModule var11 = this;
                    HashMap var15 = par2;
                    var11.f934 = var15;
                    var20 = 1650995053 ^ var20;
                    ScriptModule var12 = this;
                    File var16 = par4;
                    var12.f935 = var16;
                    var20 = 1820799683 ^ var20;
                    ScriptModule var13 = this;
                    String var17 = par3;
                    var13.setAuthor(var17);
                    var20 = 1558765296 ^ var20;
                    return;
                case 1831093896:
                    break;
                case 2077625460:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public void onRender2DEvent(C438 par0) {
        int var40;
        var40 = 922623704 ^ 1627582908 ^ 379626981;
        label171:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 182604810) {
            label167: {
                label166: {
                    label175: {
                        var40 = 1392713827 ^ var40;
                        ScriptModule var2 = this;
                        HashMap var8 = var2.f934;
                        String var3 = gpzfptmeyc(m767(), m764(), var40);
                        byte var9 = var8.containsKey(var3);
                        label157:
                        if (var9 != (308243170 ^ var40)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1829021936) {
                                break label175;
                            }

                            var40 ^= 2034476456;

                            try {
                                ScriptModule var10 = this;
                                HashMap var11 = var10.f934;
                                String var22 = gpzfptmeyc(m765(), m764(), var40);
                                Object var12 = var11.get(var22);
                                JSObject var13 = (JSObject)var12;
                                Object var23 = null;
                                byte var4 = (byte)(1797050187 ^ var40);
                                Object[] var31 = new Object[var4];
                                byte var5 = (byte)(1797050186 ^ var40);
                                C438 var6 = par0;
                                var31[var5] = var6;
                                Object var14 = var13.call(var23, var31);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1491499603) {
                                    break label157;
                                }

                                var40 ^= 1013202684;
                            } catch (Exception var42) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                                    case 1491499603:
                                        var40 = m884(var40, 300102109);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -671091525) {
                                            break label167;
                                        }

                                        var40 = 822622686 ^ var40;
                                        ScriptModule var16 = this;
                                        String var24 = gpzfptmeyc(m771(), m764(), var40);
                                        C129.scriptError(var16, var24);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1606302282) {
                                            var40 = 64860689 ^ var40;
                                            var42.printStackTrace();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1096002242) {
                                                break label171;
                                            }

                                            var40 = 530295136 ^ var40;
                                            ScriptModule var18 = this;
                                            HashMap var19 = var18.f934;
                                            String var25 = gpzfptmeyc(m766(), m764(), var40);
                                            Object var20 = var19.remove(var25);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1114709566) {
                                                var40 = 2060932088 ^ var40;
                                                C134 var21 = C134.WARNING;
                                                StringBuilder var26 = new StringBuilder();
                                                String var32 = gpzfptmeyc(m768(), m764(), var40);
                                                StringBuilder var27 = var26.append(var32);
                                                ScriptModule var33 = this;
                                                String var34 = var33.getName();
                                                StringBuilder var28 = var27.append(var34);
                                                String var35 = gpzfptmeyc(m769(), m764(), var40);
                                                StringBuilder var29 = var28.append(var35);
                                                String var30 = var29.toString();
                                                String var36 = gpzfptmeyc(m770(), m764(), var40);
                                                float var37 = 7.0F;
                                                C435.post(var21, var30, var36, var37);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1798602241) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1798602241) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (991979183 ^ var40)
                                                    );

                                                    int var10000 = 635308221 ^ var40;
                                                    throw new RuntimeException("double");
                                                }

                                                var40 = 159035734 ^ var40;
                                                return;
                                            }
                                            break label167;
                                        }
                                        break label166;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1144549966) {
                                break label166;
                            }

                            var40 = 482128192 ^ var40;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var40) != 46954008) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var41) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                                    case 445029984:
                                        var40 = 1444102857 ^ var40;
                                        break;
                                    case 1579288498:
                                        var40 = 512217587 ^ var40;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1440970710) {
                                var40 = m884(var40, 1902096275);
                                return;
                            }
                            break label175;
                        } else {
                            label163:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                                    case 60345674:
                                        var40 = 910382196 ^ var40;
                                        return;
                                    case 1114331773:
                                        return;
                                    case 1328792026:
                                    default:
                                        break label163;
                                    case 1994354312:
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1491499603) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1036599777 ^ var40)) {
                                int var57 = 545652359 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1579288498
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1325574972 ^ var40)) {
                                    var57 = 596459079 ^ var40;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1440970710) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (793275217 ^ var40)) {
                            int var59 = 387681686 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1829021936
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (83888363 ^ var40)) {
                                var59 = 2009222567 ^ var40;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1606302282) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (328895167 ^ var40)) {
                        int var55 = 361304463 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1144549966
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (795849527 ^ var40)) {
                            var55 = 539298358 ^ var40;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1114709566) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (746360451 ^ var40)) {
                    int var53 = 205425716 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -671091525
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1885795700 ^ var40)) {
                        var53 = 1358770117 ^ var40;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 182604810) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (816685089 ^ var40)) {
                int var50 = 702221033 ^ var40;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 551679153
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1503656990 ^ var40)) {
                    var50 = 1624101057 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1096002242
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1477054580 ^ var40)) {
                        var50 = 760589432 ^ var40;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onShaderEvent(C214 par0) {
        int var42 = 364963348 ^ 534080058 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -441889192) {
            var42 = 597738297 ^ var42;
            ScriptModule var2 = this;
            HashMap var8 = var2.f934;
            String var3 = gpzfptmeyc(m778(), m764(), var42);
            byte var9 = var8.containsKey(var3);
            if (var9 == (1058401010 ^ var42)) {
                var42 = m884(var42, 410839433);
                return;
            }

            label195: {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -122726511) {
                    var42 = 1664769586 ^ var42;

                    label176: {
                        try {
                            ScriptModule var10 = this;
                            HashMap var11 = var10.f934;
                            String var22 = gpzfptmeyc(m774(), m764(), var42);
                            Object var12 = var11.get(var22);
                            JSObject var13 = (JSObject)var12;
                            Object var23 = null;
                            byte var4 = (byte)(1546630337 ^ var42);
                            Object[] var33 = new Object[var4];
                            byte var5 = (byte)(1546630336 ^ var42);
                            C214 var6 = par0;
                            var33[var5] = var6;
                            Object var14 = var13.call(var23, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -511859198) {
                                break label176;
                            }

                            var42 ^= 68329997;
                        } catch (Exception var44) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case -511859198:
                                    var42 = m884(var42, 1261873680);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1194789248) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1194789248) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1512901935 ^ var42));

                                        int var61 = 1298168542 ^ var42;
                                        throw new IOException("double");
                                    }

                                    var42 = 898047377 ^ var42;
                                    ScriptModule var16 = this;
                                    String var24 = gpzfptmeyc(m772(), m764(), var42);
                                    C129.scriptError(var16, var24);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 351279625) {
                                        break label195;
                                    }

                                    var42 = 1215575530 ^ var42;
                                    byte var17 = (byte)(1793734315 ^ var42);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1464972635) {
                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1464972635) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (949278059 ^ var42)) {
                                                int var56 = 452016193 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 804927619
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1854143452 ^ var42)
                                                    )
                                                 {
                                                    var56 = 593502157 ^ var42;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }

                                    var42 = 715573480 ^ var42;
                                    ScriptModule var18 = this;
                                    HashMap var19 = var18.f934;
                                    String var27 = gpzfptmeyc(m773(), m764(), var42);
                                    Object var20 = var19.remove(var27);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 40366618) {
                                        break label195;
                                    }

                                    var42 = 748465012 ^ var42;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = gpzfptmeyc(m775(), m764(), var42);
                                    StringBuilder var29 = var28.append(var34);
                                    ScriptModule var35 = this;
                                    String var36 = var35.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = gpzfptmeyc(m776(), m764(), var42);
                                    StringBuilder var31 = var30.append(var37);
                                    String var32 = var31.toString();
                                    String var38 = gpzfptmeyc(m777(), m764(), var42);
                                    float var39 = 7.0F;
                                    C435.post(var21, var32, var38, var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1719839163) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1719839163) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (247061014 ^ var42));

                                        int var55 = 1469048115 ^ var42;
                                        throw new RuntimeException("double");
                                    }

                                    var42 = 1270437452 ^ var42;
                                    return;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1041713558) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1041713558) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1494824588 ^ var42));

                            int var63 = 37275323 ^ var42;
                            throw new IOException("double");
                        }

                        var42 = 1943205206 ^ var42;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 86041363) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var43) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case 804927619:
                                    var42 = m884(var42, 2038526095);
                                    break;
                                case 1602165977:
                                    var42 = m884(var42, 932303876);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -470696712) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -470696712) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1447322638 ^ var42));

                                int var62 = 1860146210 ^ var42;
                                throw new IOException("double");
                            }

                            var42 = 991376612 ^ var42;
                            return;
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -511859198) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1953010138 ^ var42));

                    int var64 = 262142288 ^ var42;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -122726511) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (89349114 ^ var42));

                int var10000 = 1957246556 ^ var42;
                throw new IllegalAccessException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 40366618) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1992359561 ^ var42)) {
                int var58 = 1290164093 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -441889192
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (4645201 ^ var42)) {
                    var58 = 802180293 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 351279625
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (195921617 ^ var42)) {
                        var58 = 1054753466 ^ var42;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    public void onChatReceivedEvent(C239 par0) {
        int var42 = 1126453175 ^ 1856944523 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -648896823) {
            var42 = 150971734 ^ var42;
            ScriptModule var2 = this;
            HashMap var8 = var2.f934;
            String var3 = gpzfptmeyc(m779(), m764(), var42);
            byte var9 = var8.containsKey(var3);
            if (var9 == (869660303 ^ var42)) {
                var42 = m884(var42, 793459619);
            } else {
                label161: {
                    label180: {
                        label158:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1632652167) {
                            var42 ^= 1610421024;

                            try {
                                ScriptModule var10 = this;
                                HashMap var11 = var10.f934;
                                String var22 = gpzfptmeyc(m785(), m764(), var42);
                                Object var12 = var11.get(var22);
                                JSObject var13 = (JSObject)var12;
                                Object var23 = null;
                                byte var4 = (byte)(1814619566 ^ var42);
                                Object[] var33 = new Object[var4];
                                byte var5 = (byte)(1814619567 ^ var42);
                                C239 var6 = par0;
                                var33[var5] = var6;
                                Object var14 = var13.call(var23, var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1632054651) {
                                    break label180;
                                }

                                var42 ^= 1180227926;
                            } catch (Exception var44) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                    case 1632054651:
                                        var42 = 1983758855 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -794215104) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -794215104) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1727517027 ^ var42));

                                            int var53 = 1974137672 ^ var42;
                                            throw new RuntimeException("double");
                                        }

                                        var42 = 1945046309 ^ var42;
                                        ScriptModule var16 = this;
                                        String var24 = gpzfptmeyc(m780(), m764(), var42);
                                        C129.scriptError(var16, var24);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1339118699) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1251707696) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1682708794 ^ var42)) {
                                                    int var51 = 1977127765 ^ var42;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1339118699
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (390750393 ^ var42)) {
                                                        var51 = 955626158 ^ var42;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        var42 = 851158744 ^ var42;
                                        byte var17 = (byte)(1531022421 ^ var42);
                                        String var26 = var44.getMessage();
                                        C129.print((boolean)var17, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -636722518) {
                                            var42 ^= 458236997;
                                            ScriptModule var18 = this;
                                            HashMap var19 = var18.f934;
                                            String var27 = gpzfptmeyc(m784(), m764(), var42);
                                            Object var20 = var19.remove(var27);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 9257090) {
                                                break label161;
                                            }

                                            var42 ^= 1049711515;
                                            C134 var21 = C134.WARNING;
                                            StringBuilder var28 = new StringBuilder();
                                            String var34 = gpzfptmeyc(m781(), m764(), var42);
                                            StringBuilder var29 = var28.append(var34);
                                            ScriptModule var35 = this;
                                            String var36 = var35.getName();
                                            StringBuilder var30 = var29.append(var36);
                                            String var37 = gpzfptmeyc(m782(), m764(), var42);
                                            StringBuilder var31 = var30.append(var37);
                                            String var32 = var31.toString();
                                            String var38 = gpzfptmeyc(m783(), m764(), var42);
                                            float var39 = 7.0F;
                                            C435.post(var21, var32, var38, var39);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -200811429) {
                                                var42 = 1646147239 ^ var42;
                                                return;
                                            }
                                        }
                                        break label158;
                                    default:
                                        throw new IOException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1401022409) {
                                break label161;
                            }

                            label135:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                    case 37313618:
                                        var42 ^= 1994614671;
                                    case 1629572657:
                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 56483239) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var43) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                                case -1251707696:
                                                    var42 ^= 1583200006;
                                                    break;
                                                case -459613262:
                                                    var42 ^= 341992170;
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1200213218) {
                                            var42 = m884(var42, 1416623280);
                                            return;
                                        }
                                        break label135;
                                    case 677741921:
                                        break;
                                    case 1959630641:
                                    default:
                                        break label135;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1200213218) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1738576865 ^ var42)) {
                                int var54 = 155712646 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -459613262
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (244906182 ^ var42)) {
                                    var54 = 770276910 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -200811429
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1098868184 ^ var42)) {
                                        var54 = 1805607881 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1632652167
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (626558063 ^ var42)) {
                                            var54 = 1483553545 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -636722518
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (80377129 ^ var42)) {
                                                var54 = 164207140 ^ var42;
                                                throw new RuntimeException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1632054651) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1181498631 ^ var42)) {
                            int var61 = 600874490 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -453613216
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (325664120 ^ var42)) {
                                var61 = 500090324 ^ var42;
                                throw new IOException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 9257090) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1740609164 ^ var42)) {
                        int var59 = 1888089640 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1401022409
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (702088721 ^ var42)) {
                            var59 = 134770660 ^ var42;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -648896823) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1071250390 ^ var42));

            int var10000 = 1706026755 ^ var42;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void onSafeWalkEvent(C244 par0) {
        int var42 = 596023090 ^ 2026579670 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1869127690) {
            var42 = 875326402 ^ var42;
            ScriptModule var2 = this;
            HashMap var8 = var2.f934;
            String var3 = gpzfptmeyc(m790(), m764(), var42);
            byte var9 = var8.containsKey(var3);
            if (var9 == (2042724291 ^ var42)) {
                var42 = m884(var42, 862481697);
                return;
            }

            label187: {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -838074853) {
                    var42 = 1182317985 ^ var42;

                    label160: {
                        label188: {
                            label158: {
                                try {
                                    ScriptModule var10 = this;
                                    HashMap var11 = var10.f934;
                                    String var22 = gpzfptmeyc(m792(), m764(), var42);
                                    Object var12 = var11.get(var22);
                                    JSObject var13 = (JSObject)var12;
                                    Object var23 = null;
                                    byte var4 = (byte)(1069138531 ^ var42);
                                    Object[] var33 = new Object[var4];
                                    byte var5 = (byte)(1069138530 ^ var42);
                                    C244 var6 = par0;
                                    var33[var5] = var6;
                                    Object var14 = var13.call(var23, var33);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -36826351) {
                                        break label158;
                                    }

                                    var42 ^= 283888557;
                                } catch (Exception var44) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                        case -36826351:
                                            var42 ^= 941752136;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1019341136) {
                                                var42 = 247074561 ^ var42;
                                                ScriptModule var16 = this;
                                                String var24 = gpzfptmeyc(m786(), m764(), var42);
                                                C129.scriptError(var16, var24);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1225888088) {
                                                    var42 = 1083222701 ^ var42;
                                                    byte var17 = (byte)(1236441222 ^ var42);
                                                    String var26 = var44.getMessage();
                                                    C129.print((boolean)var17, var26);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1301595186) {
                                                        break label187;
                                                    }

                                                    var42 = 1685405737 ^ var42;
                                                    ScriptModule var18 = this;
                                                    HashMap var19 = var18.f934;
                                                    String var27 = gpzfptmeyc(m791(), m764(), var42);
                                                    Object var20 = var19.remove(var27);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1849607545) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1849607545
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                != (1850917799 ^ var42)
                                                        );

                                                        int var55 = 607445980 ^ var42;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var42 = 212087817 ^ var42;
                                                    C134 var21 = C134.WARNING;
                                                    StringBuilder var28 = new StringBuilder();
                                                    String var34 = gpzfptmeyc(m787(), m764(), var42);
                                                    StringBuilder var29 = var28.append(var34);
                                                    ScriptModule var35 = this;
                                                    String var36 = var35.getName();
                                                    StringBuilder var30 = var29.append(var36);
                                                    String var37 = gpzfptmeyc(m788(), m764(), var42);
                                                    StringBuilder var31 = var30.append(var37);
                                                    String var32 = var31.toString();
                                                    String var38 = gpzfptmeyc(m789(), m764(), var42);
                                                    float var39 = 7.0F;
                                                    C435.post(var21, var32, var38, var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 186606897) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 186606897
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                != (197788946 ^ var42)
                                                        );

                                                        int var54 = 649896285 ^ var42;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var42 = 1808465476 ^ var42;
                                                    return;
                                                }
                                                break label160;
                                            }
                                            break label188;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2056277625) {
                                    var42 = m884(var42, 428640709);

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 172961485) {
                                            throw null;
                                        }

                                        throw new IllegalAccessException();
                                    } catch (IllegalAccessException var43) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                            case -1225523119:
                                                var42 = 327018049 ^ var42;
                                                break;
                                            case 1301178987:
                                                var42 = 1276291846 ^ var42;
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 756757081) {
                                        var42 = 1862956201 ^ var42;
                                        return;
                                    }
                                    break label160;
                                }
                                break label188;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -36826351) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (737876336 ^ var42));

                            int var63 = 1260440452 ^ var42;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2056277625) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2124667652 ^ var42)) {
                                int var59 = 1992200749 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1019341136
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (774981131 ^ var42)) {
                                    var59 = 1960391983 ^ var42;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 756757081) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2112330605 ^ var42)) {
                            int var61 = 1500344731 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1225888088
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (258839996 ^ var42)) {
                                var61 = 1418568688 ^ var42;
                                throw new RuntimeException();
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -838074853) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (597603746 ^ var42));

                int var10000 = 1788229582 ^ var42;
                throw new IOException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1301595186) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1418984161 ^ var42)) {
                int var56 = 242783851 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1430820626
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (502975474 ^ var42)) {
                    var56 = 740456524 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1869127690
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1487906799 ^ var42)) {
                        var56 = 2024566651 ^ var42;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onPlayerSendMessageEvent(C351 par0) {
        int var42;
        var42 = 980441107 ^ 1360265069 ^ 379626981;
        label156:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -300411685) {
            label161: {
                var42 = 498943655 ^ var42;
                ScriptModule var2 = this;
                HashMap var8 = var2.f934;
                String var3 = gpzfptmeyc(m793(), m764(), var42);
                byte var9 = var8.containsKey(var3);
                if (var9 != (1618887740 ^ var42)) {
                    label142:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 66200035) {
                        var42 ^= 74829894;

                        try {
                            ScriptModule var10 = this;
                            HashMap var11 = var10.f934;
                            String var22 = gpzfptmeyc(m799(), m764(), var42);
                            Object var12 = var11.get(var22);
                            JSObject var13 = (JSObject)var12;
                            Object var23 = null;
                            byte var4 = (byte)(1678480507 ^ var42);
                            Object[] var33 = new Object[var4];
                            byte var5 = (byte)(1678480506 ^ var42);
                            C351 var6 = par0;
                            var33[var5] = var6;
                            Object var14 = var13.call(var23, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 542942163) {
                                break label142;
                            }

                            var42 ^= 1084047927;
                        } catch (Exception var44) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case 542942163:
                                    var42 ^= 1413625728;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -2108874799) {
                                        break label161;
                                    }

                                    var42 = 207900180 ^ var42;
                                    ScriptModule var16 = this;
                                    String var24 = gpzfptmeyc(m798(), m764(), var42);
                                    C129.scriptError(var16, var24);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -512790671) {
                                        break label156;
                                    }

                                    var42 ^= 1797294640;
                                    byte var17 = (byte)(1460496350 ^ var42);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1200931086) {
                                        break label156;
                                    }

                                    var42 ^= 813782448;
                                    ScriptModule var18 = this;
                                    HashMap var19 = var18.f934;
                                    String var27 = gpzfptmeyc(m794(), m764(), var42);
                                    Object var20 = var19.remove(var27);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1013027699) {
                                        break label156;
                                    }

                                    var42 = 1733856966 ^ var42;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = gpzfptmeyc(m795(), m764(), var42);
                                    StringBuilder var29 = var28.append(var34);
                                    ScriptModule var35 = this;
                                    String var36 = var35.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = gpzfptmeyc(m796(), m764(), var42);
                                    StringBuilder var31 = var30.append(var37);
                                    String var32 = var31.toString();
                                    String var38 = gpzfptmeyc(m797(), m764(), var42);
                                    float var39 = 7.0F;
                                    C435.post(var21, var32, var38, var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 111535424) {
                                        var42 = 162281970 ^ var42;
                                        return;
                                    }
                                    break label142;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 615953001) {
                            break label161;
                        }

                        var42 = 1574825561 ^ var42;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 184665581) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var43) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case -900087645:
                                    var42 = 1527370817 ^ var42;
                                    break;
                                case 1441510897:
                                    var42 = 150969067 ^ var42;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 303522473) {
                            var42 = 725248271 ^ var42;
                            return;
                        }
                    }
                } else {
                    label150:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                            case 183813194:
                                var42 = 1762050406 ^ var42;
                                return;
                            case 254086401:
                                break;
                            case 306834249:
                            default:
                                break label150;
                            case 1003412126:
                                return;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 542942163) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (145978997 ^ var42)) {
                        int var56 = 1828598768 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1441510897
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1545881584 ^ var42)) {
                            var56 = 1873419248 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 111535424
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (4562607 ^ var42)) {
                                var56 = 1331303425 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -900087645
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1147402347 ^ var42)) {
                                    var56 = 536770765 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 303522473
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (310463632 ^ var42)) {
                                        var56 = 870457197 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 66200035
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2116031479 ^ var42)) {
                                            var56 = 1491448153 ^ var42;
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
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 615953001) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1157227872 ^ var42)) {
                    int var54 = 1347048847 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -2108874799
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1663683270 ^ var42)) {
                        var54 = 1620675691 ^ var42;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -300411685) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2083298098 ^ var42)) {
                int var10000 = 1811631098 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1200931086
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1010579984 ^ var42)) {
                    var10000 = 963588290 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -512790671
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (538591600 ^ var42)) {
                        var10000 = 1836473909 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1271147216
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2026794512 ^ var42)) {
                            var10000 = 443656567 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1013027699
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1724581888 ^ var42)) {
                                var10000 = 222355744 ^ var42;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        int var44 = 2058951602 ^ 853289810 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -164845526) {
            var44 = 110853613 ^ var44;
            WorldEvent var2 = par0;
            byte var8 = var2 instanceof WorldEvent.Load;
            if (var8 == (1482615016 ^ var44)) {
                var44 = 429727554 ^ var44;
                return;
            }

            label212: {
                label213: {
                    label195: {
                        label176:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1023981758) {
                            var44 = 954996489 ^ var44;
                            ScriptModule var9 = this;
                            HashMap var10 = var9.f934;
                            String var3 = gpzfptmeyc(m806(), m764(), var44);
                            byte var11 = var10.containsKey(var3);
                            if (var11 == (1622343649 ^ var44)) {
                                var44 = m884(var44, 561055819);
                                return;
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 93847307) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 93847307) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (887859649 ^ var44));

                                int var66 = 1188071420 ^ var44;
                                throw new IllegalAccessException("double");
                            }

                            var44 = 993063252 ^ var44;

                            try {
                                ScriptModule var12 = this;
                                HashMap var13 = var12.f934;
                                String var24 = gpzfptmeyc(m805(), m764(), var44);
                                Object var14 = var13.get(var24);
                                JSObject var15 = (JSObject)var14;
                                Object var25 = null;
                                byte var4 = (byte)(1535250100 ^ var44);
                                Object[] var35 = new Object[var4];
                                byte var5 = (byte)(1535250101 ^ var44);
                                WorldEvent var6 = par0;
                                var35[var5] = var6;
                                Object var16 = var15.call(var25, var35);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -602901078) {
                                    break label195;
                                }

                                var44 ^= 821908616;
                            } catch (Exception var46) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var44)) {
                                    case -602901078:
                                        var44 = 86771606 ^ var44;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -177190630) {
                                            break label212;
                                        }

                                        var44 = 2037508814 ^ var44;
                                        ScriptModule var18 = this;
                                        String var26 = gpzfptmeyc(m803(), m764(), var44);
                                        C129.scriptError(var18, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1056907113) {
                                            var44 = 2082870509 ^ var44;
                                            byte var19 = (byte)(1543108352 ^ var44);
                                            String var28 = var46.getMessage();
                                            C129.print((boolean)var19, var28);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -540035070) {
                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -540035070) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (59200773 ^ var44)) {
                                                        int var10000 = 1313121274 ^ var44;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 236961106
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44)
                                                                == (1380396880 ^ var44)) {
                                                            var10000 = 554611251 ^ var44;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            var44 = 364343555 ^ var44;
                                            ScriptModule var20 = this;
                                            HashMap var21 = var20.f934;
                                            String var29 = gpzfptmeyc(m804(), m764(), var44);
                                            Object var22 = var21.remove(var29);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1920217114) {
                                                break label213;
                                            }

                                            var44 ^= 1690725198;
                                            C134 var23 = C134.WARNING;
                                            StringBuilder var30 = new StringBuilder();
                                            String var36 = gpzfptmeyc(m800(), m764(), var44);
                                            StringBuilder var31 = var30.append(var36);
                                            ScriptModule var37 = this;
                                            String var38 = var37.getName();
                                            StringBuilder var32 = var31.append(var38);
                                            String var39 = gpzfptmeyc(m801(), m764(), var44);
                                            StringBuilder var33 = var32.append(var39);
                                            String var34 = var33.toString();
                                            String var40 = gpzfptmeyc(m802(), m764(), var44);
                                            float var41 = 7.0F;
                                            C435.post(var23, var34, var40, var41);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1413966441) {
                                                var44 = 1800084199 ^ var44;
                                                return;
                                            }
                                        }
                                        break label176;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1543164395) {
                                var44 = m884(var44, 761720142);

                                try {
                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var44) != 131175799) {
                                        throw null;
                                    }

                                    throw new IllegalAccessException();
                                } catch (IllegalAccessException var45) {
                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var44)) {
                                        case -1078797814:
                                            var44 = m884(var44, 539546957);
                                            break;
                                        case 818789274:
                                            var44 = m884(var44, 835139967);
                                            break;
                                        default:
                                            throw new RuntimeException("Error in hash");
                                    }
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1091276701) {
                                    while (true) {
                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var44)) {
                                            case 72517705:
                                                break;
                                            case 138364137:
                                                var44 = 907901350 ^ var44;
                                                return;
                                            case 1475673006:
                                            default:
                                                break label213;
                                            case 2116491692:
                                                return;
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1078797814) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (407605872 ^ var44)) {
                                int var58 = 1549488572 ^ var44;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1023981758
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (670381121 ^ var44)) {
                                    var58 = 480367371 ^ var44;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1091276701
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1748618673 ^ var44)) {
                                        var58 = 996608390 ^ var44;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1056907113
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (512362903 ^ var44)) {
                                            var58 = 1206065373 ^ var44;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1543164395
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (279141640 ^ var44)) {
                                                var58 = 2126675913 ^ var44;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1413966441
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (701990988 ^ var44)) {
                                                    var58 = 256109954 ^ var44;
                                                    throw new RuntimeException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -602901078) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1540185643 ^ var44));

                    int var65 = 1087675646 ^ var44;
                    throw new RuntimeException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != 1920217114) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (1689196585 ^ var44));

                int var64 = 1504732639 ^ var44;
                throw new RuntimeException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -177190630) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1911081021 ^ var44)) {
                int var56 = 61792070 ^ var44;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -164845526
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1659970418 ^ var44)) {
                    var56 = 1533781423 ^ var44;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onRender3DEvent(C365 par0) {
        int var45;
        label180: {
            var45 = 1838394853 ^ 1584459174 ^ 379626981;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 706686257) {
                var45 = 1306475919 ^ var45;
                ScriptModule var2 = this;
                HashMap var8 = var2.f934;
                String var3 = gpzfptmeyc(m808(), m764(), var45);
                byte var9 = var8.containsKey(var3);
                if (var9 == (1755109417 ^ var45)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                            case 179276371:
                                var45 = 312788389 ^ var45;
                                return;
                            case 892758681:
                                return;
                            case 1089890217:
                                break;
                            case 1798407941:
                            default:
                                break label180;
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1155973451) {
                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1155973451) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (974393960 ^ var45)) {
                            int var62 = 247600807 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1324877395
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1042092005 ^ var45)) {
                                var62 = 859199337 ^ var45;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                var45 ^= 263081329;

                try {
                    ScriptModule var10 = this;
                    HashMap var11 = var10.f934;
                    String var22 = gpzfptmeyc(m807(), m764(), var45);
                    Object var12 = var11.get(var22);
                    JSObject var13 = (JSObject)var12;
                    Object var23 = null;
                    byte var4 = (byte)(1731368281 ^ var45);
                    Object[] var33 = new Object[var4];
                    byte var5 = (byte)(1731368280 ^ var45);
                    C365 var6 = par0;
                    var33[var5] = var6;
                    Object var14 = var13.call(var23, var33);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 966044355) {
                        break label180;
                    }

                    var45 ^= 1799719878;
                } catch (Exception var44) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                        case 966044355:
                            var45 = m884(var45, 332732146);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1489232557) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1489232557) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (27087784 ^ var45));

                                int var58 = 470230676 ^ var45;
                                throw new IOException("double");
                            }

                            var45 = 156866331 ^ var45;
                            ScriptModule var16 = this;
                            String var24 = gpzfptmeyc(m813(), m764(), var45);
                            C129.scriptError(var16, var24);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -302996085) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -302996085) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (440065642 ^ var45));

                                int var57 = 867655958 ^ var45;
                                throw new IllegalAccessException("double");
                            }

                            var45 = 996195745 ^ var45;
                            byte var17 = (byte)(1188997392 ^ var45);
                            String var26 = var44.getMessage();
                            C129.print((boolean)var17, var26);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 922044546) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 922044546) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (836228059 ^ var45));

                                int var56 = 2124504799 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 1221816358 ^ var45;
                            ScriptModule var18 = this;
                            HashMap var19 = var18.f934;
                            String var27 = gpzfptmeyc(m812(), m764(), var45);
                            Object var20 = var19.remove(var27);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1886308784) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1886308784) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1140701208 ^ var45));

                                int var55 = 1750426500 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 299859966 ^ var45;
                            C134 var21 = C134.WARNING;
                            StringBuilder var28 = new StringBuilder();
                            String var34 = gpzfptmeyc(m809(), m764(), var45);
                            StringBuilder var29 = var28.append(var34);
                            ScriptModule var35 = this;
                            String var36 = var35.getName();
                            StringBuilder var30 = var29.append(var36);
                            String var37 = gpzfptmeyc(m810(), m764(), var45);
                            StringBuilder var31 = var30.append(var37);
                            String var32 = var31.toString();
                            String var38 = gpzfptmeyc(m811(), m764(), var45);
                            float var39 = 7.0F;
                            C435.post(var21, var32, var38, var39);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -23775680) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -23775680) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (421018432 ^ var45));

                                int var10000 = 1079936650 ^ var45;
                                throw new RuntimeException("double");
                            }

                            var45 = 1709882180 ^ var45;
                            return;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1673065712) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1673065712) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1389325099 ^ var45));

                    int var61 = 767108784 ^ var45;
                    throw new RuntimeException("double");
                }

                var45 = 1705516628 ^ var45;

                try {
                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 220231768) {
                        throw null;
                    }

                    throw new RuntimeException();
                } catch (RuntimeException var43) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                        case -1533509936:
                            var45 = 419997756 ^ var45;
                            break;
                        case 1324877395:
                            var45 = 1682220844 ^ var45;
                            break;
                        default:
                            throw new IOException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1826438960) {
                    var45 = 2007218794 ^ var45;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 706686257) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1060126546 ^ var45)) {
                    int var59 = 945003404 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1826438960
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (359044350 ^ var45)) {
                        var59 = 887422333 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1533509936) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (591914749 ^ var45)) {
                int var64 = 2141492312 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 966044355
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2013275995 ^ var45)) {
                    var64 = 909172922 ^ var45;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    @Override
    public void onMotionEvent(C108 par0) {
        int var52;
        label192: {
            label200: {
                var52 = 1464276443 ^ 197186079 ^ 379626981;
                label189:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1362825482) {
                    var52 = 1092621918 ^ var52;
                    ScriptModule var2 = this;
                    ScriptModule var3 = this;
                    String var24 = var3.getAuthor();
                    var2.setSuffix(var24);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1480303608) {
                        break label200;
                    }

                    var52 ^= 1070447143;
                    ScriptModule var8 = this;
                    HashMap var9 = var8.f934;
                    String var25 = gpzfptmeyc(m820(), m764(), var52);
                    byte var10 = var9.containsKey(var25);
                    if (var10 == (885706328 ^ var52)) {
                        var52 = m884(var52, 1932238739);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1504283967) {
                        break label200;
                    }

                    var52 = 90073404 ^ var52;

                    try {
                        ScriptModule var11 = this;
                        HashMap var12 = var11.f934;
                        String var26 = gpzfptmeyc(m814(), m764(), var52);
                        Object var13 = var12.get(var26);
                        JSObject var14 = (JSObject)var13;
                        Object var27 = null;
                        byte var4 = (byte)(831825765 ^ var52);
                        Object[] var39 = new Object[var4];
                        byte var5 = (byte)(831825764 ^ var52);
                        C108 var6 = par0;
                        var39[var5] = var6;
                        Object var15 = var14.call(var27, var39);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1935328479) {
                            break label189;
                        }

                        var52 ^= 1049346106;
                    } catch (Exception var50) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var52)) {
                            case -1935328479:
                                var52 = 1391265865 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 466450795) {
                                    break label192;
                                }

                                var52 = 45112268 ^ var52;
                                ScriptModule var17 = this;
                                String var28 = gpzfptmeyc(m818(), m764(), var52);
                                C129.scriptError(var17, var28);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 240101131) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 240101131) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (44996773 ^ var52));

                                    int var61 = 2063617295 ^ var52;
                                    throw new IOException("double");
                                }

                                var52 = 568181326 ^ var52;
                                byte var18 = (byte)(1075066543 ^ var52);
                                String var30 = var50.getMessage();
                                C129.print((boolean)var18, var30);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 10597754) {
                                    break label192;
                                }

                                var52 = 741989316 ^ var52;
                                PrintStream var19 = System.out;
                                String var32 = var50.getMessage();
                                var19.println(var32);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1634691931) {
                                    var52 = 1747756565 ^ var52;
                                    C134 var20 = C134.WARNING;
                                    StringBuilder var33 = new StringBuilder();
                                    String var40 = gpzfptmeyc(m815(), m764(), var52);
                                    StringBuilder var34 = var33.append(var40);
                                    ScriptModule var41 = this;
                                    String var42 = var41.getName();
                                    StringBuilder var35 = var34.append(var42);
                                    String var43 = gpzfptmeyc(m816(), m764(), var52);
                                    StringBuilder var36 = var35.append(var43);
                                    String var37 = var36.toString();
                                    String var44 = gpzfptmeyc(m817(), m764(), var52);
                                    float var45 = 7.0F;
                                    C435.post(var20, var37, var44, var45);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 537549808) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 537549808) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1262285221 ^ var52));

                                        int var60 = 2070513073 ^ var52;
                                        throw new IOException("double");
                                    }

                                    var52 = 1846917477 ^ var52;
                                    ScriptModule var21 = this;
                                    HashMap var22 = var21.f934;
                                    String var38 = gpzfptmeyc(m819(), m764(), var52);
                                    Object var23 = var22.remove(var38);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1353158875) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 1353158875) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (1956200942 ^ var52));

                                        int var10000 = 1720088521 ^ var52;
                                        throw new RuntimeException("double");
                                    }

                                    var52 = 771072976 ^ var52;
                                    return;
                                }
                                break label189;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 2029730544) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 2029730544) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (957403613 ^ var52)) {
                                int var65 = 1617834351 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 781670931
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1202627534 ^ var52)) {
                                    var65 = 426728138 ^ var52;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var52 = 1791855644 ^ var52;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var52) != 88654365) {
                            throw null;
                        }

                        throw new IOException();
                    } catch (IOException var49) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var52)) {
                            case 183951697:
                                var52 = 1240139338 ^ var52;
                                break;
                            case 781670931:
                                var52 = 224866594 ^ var52;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1169085187) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var52)) {
                                case 26619869:
                                    return;
                                case 182468527:
                                    var52 = 794069931 ^ var52;
                                    return;
                                case 462234797:
                                    break;
                                case 839477288:
                                default:
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 183951697) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != (780284597 ^ var52));

                                    int var64 = 2105025041 ^ var52;
                                    throw new RuntimeException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1935328479) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (2069839172 ^ var52)) {
                        int var67 = 67745633 ^ var52;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1169085187
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1698910241 ^ var52)) {
                            var67 = 775565053 ^ var52;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1057656410
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1166559160 ^ var52)) {
                                var67 = 330817994 ^ var52;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1362825482
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (15395739 ^ var52)) {
                                    var67 = 1079821613 ^ var52;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1634691931
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (145731242 ^ var52)) {
                                        var67 = 1207976711 ^ var52;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != -1504283967) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1824974464 ^ var52)) {
                    int var72 = 615375231 ^ var52;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 1480303608
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1555048583 ^ var52)) {
                        var72 = 981949060 ^ var52;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) != 466450795) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (1921368529 ^ var52)) {
                int var62 = 492134656 ^ var52;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == 10597754
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var52) == (583249533 ^ var52)) {
                    var62 = 1421245597 ^ var52;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onMoveEvent(C195 par0) {
        int var42;
        label186: {
            label177: {
                var42 = 795764560 ^ 148162918 ^ 379626981;
                label158:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1999610215) {
                    var42 ^= 2046749850;
                    ScriptModule var2 = this;
                    HashMap var8 = var2.f934;
                    String var3 = gpzfptmeyc(m821(), m764(), var42);
                    byte var9 = var8.containsKey(var3);
                    if (var9 == (1222960969 ^ var42)) {
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                case 222021881:
                                    var42 = 108742071 ^ var42;
                                    return;
                                case 766010385:
                                    return;
                                case 1303390254:
                                default:
                                    break label177;
                                case 1942013111:
                            }
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1193753162) {
                        break label177;
                    }

                    var42 ^= 1171662232;

                    try {
                        ScriptModule var10 = this;
                        HashMap var11 = var10.f934;
                        String var22 = gpzfptmeyc(m822(), m764(), var42);
                        Object var12 = var11.get(var22);
                        JSObject var13 = (JSObject)var12;
                        Object var23 = null;
                        byte var4 = (byte)(221430480 ^ var42);
                        Object[] var33 = new Object[var4];
                        byte var5 = (byte)(221430481 ^ var42);
                        C195 var6 = par0;
                        var33[var5] = var6;
                        Object var14 = var13.call(var23, var33);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1771443848) {
                            break label158;
                        }

                        var42 ^= 84004097;
                    } catch (Exception var44) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                            case 1771443848:
                                var42 ^= 1381810617;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -76539070) {
                                    var42 ^= 680079836;
                                    ScriptModule var16 = this;
                                    String var24 = gpzfptmeyc(m824(), m764(), var42);
                                    C129.scriptError(var16, var24);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1086745181) {
                                        break label177;
                                    }

                                    var42 ^= 883014136;
                                    byte var17 = (byte)(1128696652 ^ var42);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 439638626) {
                                        break label186;
                                    }

                                    var42 ^= 1236792763;
                                    ScriptModule var18 = this;
                                    HashMap var19 = var18.f934;
                                    String var27 = gpzfptmeyc(m823(), m764(), var42);
                                    Object var20 = var19.remove(var27);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1468790712) {
                                        var42 = 1971883707 ^ var42;
                                        C134 var21 = C134.WARNING;
                                        StringBuilder var28 = new StringBuilder();
                                        String var34 = gpzfptmeyc(m825(), m764(), var42);
                                        StringBuilder var29 = var28.append(var34);
                                        ScriptModule var35 = this;
                                        String var36 = var35.getName();
                                        StringBuilder var30 = var29.append(var36);
                                        String var37 = gpzfptmeyc(m826(), m764(), var42);
                                        StringBuilder var31 = var30.append(var37);
                                        String var32 = var31.toString();
                                        String var38 = gpzfptmeyc(m827(), m764(), var42);
                                        float var39 = 7.0F;
                                        C435.post(var21, var32, var38, var39);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -70286749) {
                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -70286749) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1900641483 ^ var42)) {
                                                    int var10000 = 1782028710 ^ var42;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1962743794
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (623050927 ^ var42)) {
                                                        var10000 = 1362340899 ^ var42;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1543820896
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                == (455706599 ^ var42)) {
                                                            var10000 = 1202234207 ^ var42;
                                                            throw new IOException("double");
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        var42 = 837178034 ^ var42;
                                        return;
                                    }
                                }
                                break label158;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1100512896) {
                        break label177;
                    }

                    var42 = m884(var42, 474770148);

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 129417323) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var43) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                            case -1543820896:
                                var42 = 950596944 ^ var42;
                                break;
                            case -992941632:
                                var42 = 877497692 ^ var42;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1723630369) {
                        break label186;
                    }

                    label166:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                            case 115444502:
                                var42 = 1648898714 ^ var42;
                                return;
                            case 907326858:
                            default:
                                break label166;
                            case 1737985795:
                                return;
                            case 1847993695:
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1468790712) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1590276679 ^ var42)) {
                        int var54 = 988662737 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1999610215
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1811900515 ^ var42)) {
                            var54 = 1275129182 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1771443848
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (816126616 ^ var42)) {
                                var54 = 1287003221 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -76539070
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1386461291 ^ var42)) {
                                    var54 = 1626956631 ^ var42;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1086745181) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (605500014 ^ var42)) {
                    int var58 = 458306072 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1193753162
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (340138534 ^ var42)) {
                        var58 = 1592129580 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1100512896
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1055753253 ^ var42)) {
                            var58 = 265788835 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -992941632
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (547146796 ^ var42)) {
                                var58 = 724912358 ^ var42;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1723630369) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (643549679 ^ var42)) {
                int var52 = 1991349828 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 439638626
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (495604678 ^ var42)) {
                    var52 = 2017434966 ^ var42;
                    throw new IOException("double");
                }
            }
        }
    }

    @Override
    public void onTickEvent(C322 par0) {
        int var42 = 501559569 ^ 1593193619 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1382218950) {
            var42 = 1423316486 ^ var42;
            ScriptModule var2 = this;
            HashMap var8 = var2.f934;
            String var3 = gpzfptmeyc(m830(), m764(), var42);
            byte var9 = var8.containsKey(var3);
            if (var9 == (23443041 ^ var42)) {
                var42 = m884(var42, 259559294);
            } else {
                label163: {
                    label142:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 187544328) {
                        var42 ^= 882074549;

                        try {
                            ScriptModule var10 = this;
                            HashMap var11 = var10.f934;
                            String var22 = gpzfptmeyc(m828(), m764(), var42);
                            Object var12 = var11.get(var22);
                            JSObject var13 = (JSObject)var12;
                            Object var23 = null;
                            byte var4 = (byte)(905369045 ^ var42);
                            Object[] var33 = new Object[var4];
                            byte var5 = (byte)(905369044 ^ var42);
                            C322 var6 = par0;
                            var33[var5] = var6;
                            Object var14 = var13.call(var23, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1346982239) {
                                break label142;
                            }

                            var42 ^= 1424787860;
                        } catch (Exception var44) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                case -1346982239:
                                    var42 ^= 843979546;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1036416624) {
                                        var42 = 2096887860 ^ var42;
                                        ScriptModule var16 = this;
                                        String var24 = gpzfptmeyc(m834(), m764(), var42);
                                        C129.scriptError(var16, var24);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -635848749) {
                                            break label163;
                                        }

                                        var42 = 2133045124 ^ var42;
                                        byte var17 = (byte)(73439614 ^ var42);
                                        String var26 = var44.getMessage();
                                        C129.print((boolean)var17, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 587516912) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 587516912) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1604946705 ^ var42));

                                            int var54 = 2008460775 ^ var42;
                                            throw new IOException("double");
                                        }

                                        var42 = 832647807 ^ var42;
                                        ScriptModule var18 = this;
                                        HashMap var19 = var18.f934;
                                        String var27 = gpzfptmeyc(m829(), m764(), var42);
                                        Object var20 = var19.remove(var27);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1374857207) {
                                            var42 = 1450821195 ^ var42;
                                            C134 var21 = C134.WARNING;
                                            StringBuilder var28 = new StringBuilder();
                                            String var34 = gpzfptmeyc(m831(), m764(), var42);
                                            StringBuilder var29 = var28.append(var34);
                                            ScriptModule var35 = this;
                                            String var36 = var35.getName();
                                            StringBuilder var30 = var29.append(var36);
                                            String var37 = gpzfptmeyc(m832(), m764(), var42);
                                            StringBuilder var31 = var30.append(var37);
                                            String var32 = var31.toString();
                                            String var38 = gpzfptmeyc(m833(), m764(), var42);
                                            float var39 = 7.0F;
                                            C435.post(var21, var32, var38, var39);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 499346003) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 499346003) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1144032158 ^ var42)
                                                );

                                                int var53 = 702989927 ^ var42;
                                                throw new IOException("double");
                                            }

                                            var42 = 1839551573 ^ var42;
                                            return;
                                        }
                                    }
                                    break label142;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 148038147) {
                            var42 = m884(var42, 1171021812);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 123634682) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var43) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                    case 643984307:
                                        var42 = 1386415210 ^ var42;
                                        break;
                                    case 649076129:
                                        var42 = m884(var42, 314133160);
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1283831583) {
                                var42 = 947023875 ^ var42;
                                return;
                            }
                            break label163;
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1036416624) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1081578775 ^ var42)) {
                            int var57 = 158103723 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 643984307
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1772763419 ^ var42)) {
                                var57 = 56895393 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 148038147
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (48354723 ^ var42)) {
                                    var57 = 674029096 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 187544328
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (219999124 ^ var42)) {
                                        var57 = 1202844059 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1374857207
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (692819235 ^ var42)) {
                                            var57 = 1083965775 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1346982239
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (663466397 ^ var42)) {
                                                var57 = 844750924 ^ var42;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -635848749) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (246312642 ^ var42)) {
                        int var55 = 191992938 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1283831583
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1592511534 ^ var42)) {
                            var55 = 1696355417 ^ var42;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1382218950) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (336931055 ^ var42));

            int var10000 = 1364557264 ^ var42;
            throw new IOException("double");
        }
    }

    @Override
    public void onPacketSendEvent(C57 par0) {
        int var46;
        label150: {
            label149: {
                var46 = 627110874 ^ 969371910 ^ 379626981;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1345927624) {
                    var46 = 1434513742 ^ var46;
                    ScriptModule var2 = this;
                    HashMap var8 = var2.f934;
                    String var3 = gpzfptmeyc(m836(), m764(), var46);
                    byte var9 = var8.containsKey(var3);
                    if (var9 == (1602737783 ^ var46)) {
                        var46 = 366993822 ^ var46;
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -62999622) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -62999622) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1219850839 ^ var46));

                        int var60 = 637180971 ^ var46;
                        throw new RuntimeException("double");
                    }

                    var46 = 559277004 ^ var46;

                    try {
                        ScriptModule var10 = this;
                        HashMap var11 = var10.f934;
                        String var22 = gpzfptmeyc(m835(), m764(), var46);
                        Object var12 = var11.get(var22);
                        JSObject var13 = (JSObject)var12;
                        Object var23 = null;
                        byte var4 = (byte)(2127705530 ^ var46);
                        Object[] var33 = new Object[var4];
                        byte var5 = (byte)(2127705531 ^ var46);
                        C57 var6 = par0;
                        var33[var5] = var6;
                        Object var14 = var13.call(var23, var33);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -158224933) {
                            break label149;
                        }

                        var46 ^= 1605074971;
                    } catch (Exception var44) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                            case -158224933:
                                var46 = m884(var46, 1769025235);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1122444480) {
                                    break label150;
                                }

                                var46 = 174678127 ^ var46;
                                ScriptModule var16 = this;
                                String var24 = gpzfptmeyc(m838(), m764(), var46);
                                C129.scriptError(var16, var24);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -296495048) {
                                    var46 = 1716609638 ^ var46;
                                    byte var17 = (byte)(2073762145 ^ var46);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -589772021) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -589772021) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (776191324 ^ var46));

                                        int var10000 = 1745052306 ^ var46;
                                        throw new IllegalAccessException("double");
                                    }

                                    var46 = 1891346185 ^ var46;
                                    ScriptModule var18 = this;
                                    HashMap var19 = var18.f934;
                                    String var27 = gpzfptmeyc(m837(), m764(), var46);
                                    Object var20 = var19.remove(var27);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1493562176) {
                                        var46 ^= 1483795003;
                                        C134 var21 = C134.WARNING;
                                        StringBuilder var28 = new StringBuilder();
                                        String var34 = gpzfptmeyc(m839(), m764(), var46);
                                        StringBuilder var29 = var28.append(var34);
                                        ScriptModule var35 = this;
                                        String var36 = var35.getName();
                                        StringBuilder var30 = var29.append(var36);
                                        String var37 = gpzfptmeyc(m840(), m764(), var46);
                                        StringBuilder var31 = var30.append(var37);
                                        String var32 = var31.toString();
                                        String var38 = gpzfptmeyc(m841(), m764(), var46);
                                        float var39 = 7.0F;
                                        C435.post(var21, var32, var38, var39);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1702714726) {
                                            var46 = 419980218 ^ var46;
                                            return;
                                        }
                                    }
                                    break label150;
                                }
                                break label149;
                            default:
                                throw new IOException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 198028545) {
                        var46 = 1777566310 ^ var46;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var46) != 210470021) {
                                throw null;
                            }

                            throw new IOException();
                        } catch (IOException var43) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                case -1378619815:
                                    var46 = 1330950599 ^ var46;
                                    break;
                                case 1146207794:
                                    var46 = 845478858 ^ var46;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -680107933) {
                            var46 = 817298405 ^ var46;
                            return;
                        }
                        break label150;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1345927624) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (156452548 ^ var46)) {
                        int var52 = 99225996 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 198028545
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1153421533 ^ var46)) {
                            var52 = 540774603 ^ var46;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -296495048) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (240077845 ^ var46)) {
                    int var58 = 441385658 ^ var46;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -158224933
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (311411816 ^ var46)) {
                        var58 = 1318574274 ^ var46;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1702714726) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (21668396 ^ var46)) {
                int var54 = 1290018736 ^ var46;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1493562176
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1796501041 ^ var46)) {
                    var54 = 867602130 ^ var46;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1122444480
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1252997962 ^ var46)) {
                        var54 = 1034341194 ^ var46;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -680107933
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (181412516 ^ var46)) {
                            var54 = 1413837647 ^ var46;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onPacketReceiveEvent(C39 par0) {
        int var45;
        label156: {
            label165: {
                var45 = 554754704 ^ 351821670 ^ 379626981;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 440451225) {
                    var45 ^= 868671694;
                    ScriptModule var2 = this;
                    HashMap var8 = var2.f934;
                    String var3 = gpzfptmeyc(m846(), m764(), var45);
                    byte var9 = var8.containsKey(var3);
                    if (var9 == (277805277 ^ var45)) {
                        var45 = m884(var45, 598594033);
                        return;
                    }

                    label150:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -2072525080) {
                        var45 ^= 1536468523;

                        try {
                            ScriptModule var10 = this;
                            HashMap var11 = var10.f934;
                            String var22 = gpzfptmeyc(m845(), m764(), var45);
                            Object var12 = var11.get(var22);
                            JSObject var13 = (JSObject)var12;
                            Object var23 = null;
                            byte var4 = (byte)(1260019447 ^ var45);
                            Object[] var33 = new Object[var4];
                            byte var5 = (byte)(1260019446 ^ var45);
                            C39 var6 = par0;
                            var33[var5] = var6;
                            Object var14 = var13.call(var23, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1490220978) {
                                break label150;
                            }

                            var45 ^= 714497674;
                        } catch (Exception var44) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                case 1490220978:
                                    var45 = 1259089182 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 11771712) {
                                        break label156;
                                    }

                                    var45 ^= 1804342743;
                                    ScriptModule var16 = this;
                                    String var24 = gpzfptmeyc(m847(), m764(), var45);
                                    C129.scriptError(var16, var24);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1557344763) {
                                        break label156;
                                    }

                                    var45 = 1731454788 ^ var45;
                                    byte var17 = (byte)(212435323 ^ var45);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1699482584) {
                                        break label165;
                                    }

                                    var45 = 1837268598 ^ var45;
                                    ScriptModule var18 = this;
                                    HashMap var19 = var18.f934;
                                    String var27 = gpzfptmeyc(m848(), m764(), var45);
                                    Object var20 = var19.remove(var27);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 157284459) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 157284459) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (510243363 ^ var45));

                                        int var10000 = 839266439 ^ var45;
                                        throw new RuntimeException("double");
                                    }

                                    var45 = 696797839 ^ var45;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = gpzfptmeyc(m842(), m764(), var45);
                                    StringBuilder var29 = var28.append(var34);
                                    ScriptModule var35 = this;
                                    String var36 = var35.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = gpzfptmeyc(m843(), m764(), var45);
                                    StringBuilder var31 = var30.append(var37);
                                    String var32 = var31.toString();
                                    String var38 = gpzfptmeyc(m844(), m764(), var45);
                                    float var39 = 7.0F;
                                    C435.post(var21, var32, var38, var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1159572498) {
                                        var45 = 2072026286 ^ var45;
                                        return;
                                    }
                                    break label150;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 207619043) {
                            var45 = m884(var45, 1450395739);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 209628212) {
                                    throw null;
                                }

                                throw new RuntimeException();
                            } catch (RuntimeException var43) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                    case -1074118343:
                                        var45 = 422231054 ^ var45;
                                        break;
                                    case 1726440026:
                                        var45 = m884(var45, 1644763234);
                                        break;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1991221577) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1991221577) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1310438550 ^ var45));

                                    int var56 = 643072352 ^ var45;
                                    throw new RuntimeException("double");
                                }

                                var45 = m884(var45, 502717701);
                                return;
                            }
                        }
                        break label165;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -2072525080) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (33832086 ^ var45)) {
                        int var57 = 882749403 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 440451225
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (959818722 ^ var45)) {
                            var57 = 481324592 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1074118343
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1743238444 ^ var45)) {
                                var57 = 742756717 ^ var45;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1726440026
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (314360969 ^ var45)) {
                                    var57 = 1192584830 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1490220978
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1125872151 ^ var45)) {
                                        var57 = 1920181963 ^ var45;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1159572498
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (998346321 ^ var45)) {
                                            var57 = 113748801 ^ var45;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 207619043) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (790276507 ^ var45)) {
                    int var54 = 219157285 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1699482584
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2056273918 ^ var45)) {
                        var54 = 233581156 ^ var45;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 11771712) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1701947994 ^ var45)) {
                int var52 = 1150972567 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1557344763
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1850628911 ^ var45)) {
                    var52 = 2040949399 ^ var45;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    @Override
    public void onAttackEvent(C288 par0) {
        int var42;
        label158: {
            var42 = 53988507 ^ 367566436 ^ 379626981;
            label157:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 67090640) {
                var42 ^= 1482203783;
                ScriptModule var2 = this;
                HashMap var8 = var2.f934;
                String var3 = gpzfptmeyc(m849(), m764(), var42);
                byte var9 = var8.containsKey(var3);
                if (var9 == (1478972829 ^ var42)) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                            case 181169607:
                                var42 = 1620520587 ^ var42;
                                return;
                            case 217342196:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -981215055) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1255924345 ^ var42));

                                int var60 = 1497392601 ^ var42;
                                throw new RuntimeException("double");
                            case 1897955820:
                                break;
                            case 2087306839:
                                return;
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1053119254) {
                    break label158;
                }

                var42 ^= 1810045967;

                try {
                    ScriptModule var10 = this;
                    HashMap var11 = var10.f934;
                    String var22 = gpzfptmeyc(m851(), m764(), var42);
                    Object var12 = var11.get(var22);
                    JSObject var13 = (JSObject)var12;
                    Object var23 = null;
                    byte var4 = (byte)(868501907 ^ var42);
                    Object[] var33 = new Object[var4];
                    byte var5 = (byte)(868501906 ^ var42);
                    C288 var6 = par0;
                    var33[var5] = var6;
                    Object var14 = var13.call(var23, var33);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1641919343) {
                        break label158;
                    }

                    var42 ^= 1566873519;
                } catch (Exception var44) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                        case -1641919343:
                            var42 ^= 1621390664;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1694374190) {
                                break label158;
                            }

                            var42 ^= 486442659;
                            ScriptModule var16 = this;
                            String var24 = gpzfptmeyc(m850(), m764(), var42);
                            C129.scriptError(var16, var24);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2096485322) {
                                var42 = 541300929 ^ var42;
                                byte var17 = (byte)(1876763320 ^ var42);
                                String var26 = var44.getMessage();
                                C129.print((boolean)var17, var26);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2129204675) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 2129204675) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (657496383 ^ var42));

                                    int var10000 = 116241200 ^ var42;
                                    throw new RuntimeException("double");
                                }

                                var42 = 1715195313 ^ var42;
                                ScriptModule var18 = this;
                                HashMap var19 = var18.f934;
                                String var27 = gpzfptmeyc(m852(), m764(), var42);
                                Object var20 = var19.remove(var27);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1329035336) {
                                    var42 ^= 355288837;
                                    C134 var21 = C134.WARNING;
                                    StringBuilder var28 = new StringBuilder();
                                    String var34 = gpzfptmeyc(m853(), m764(), var42);
                                    StringBuilder var29 = var28.append(var34);
                                    ScriptModule var35 = this;
                                    String var36 = var35.getName();
                                    StringBuilder var30 = var29.append(var36);
                                    String var37 = gpzfptmeyc(m854(), m764(), var42);
                                    StringBuilder var31 = var30.append(var37);
                                    String var32 = var31.toString();
                                    String var38 = gpzfptmeyc(m855(), m764(), var42);
                                    float var39 = 7.0F;
                                    C435.post(var21, var32, var38, var39);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -430096288) {
                                        var42 = 612094746 ^ var42;
                                        return;
                                    }
                                }
                                break label158;
                            }
                            break label157;
                        default:
                            throw new RuntimeException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1963389419) {
                    label150:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                            case 106414134:
                                var42 ^= 941043945;
                            case 547139511:
                                break label150;
                            case 878893279:
                                break;
                            case 1362589622:
                            default:
                                break label158;
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 134481933) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var43) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                            case -1245743454:
                                var42 ^= 1650252267;
                                break;
                            case 1907996552:
                                var42 = m884(var42, 987496910);
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1487291911) {
                        var42 = m884(var42, 207309865);
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 67090640) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (599954891 ^ var42)) {
                    int var49 = 576874333 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1487291911
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1128878789 ^ var42)) {
                        var49 = 707002450 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1907996552
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1441120346 ^ var42)) {
                            var49 = 1006484038 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1963389419
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1585851332 ^ var42)) {
                                var49 = 1526581052 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 2096485322
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (833530862 ^ var42)) {
                                    var49 = 1424404193 ^ var42;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -430096288) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (238944018 ^ var42)) {
                int var54 = 1506168436 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1329035336
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1197009351 ^ var42)) {
                    var54 = 196541076 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1641919343
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (549002967 ^ var42)) {
                        var54 = 388476208 ^ var42;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1694374190
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1295236057 ^ var42)) {
                            var54 = 1626165393 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1245743454
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1994502520 ^ var42)) {
                                var54 = 1751435215 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1053119254
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (403034659 ^ var42)) {
                                    var54 = 1133928676 ^ var42;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onRenderModelEvent(C162 par0) {
        int var42 = 1056140137 ^ 499783841 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1395740311) {
            var42 = 357058755 ^ var42;
            ScriptModule var2 = this;
            HashMap var8 = var2.f934;
            String var3 = gpzfptmeyc(m856(), m764(), var42);
            byte var9 = var8.containsKey(var3);
            label168:
            if (var9 != (550608622 ^ var42)) {
                label165: {
                    label183: {
                        label162:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 109901681) {
                            var42 ^= 54218943;

                            try {
                                ScriptModule var10 = this;
                                HashMap var11 = var10.f934;
                                String var22 = gpzfptmeyc(m857(), m764(), var42);
                                Object var12 = var11.get(var22);
                                JSObject var13 = (JSObject)var12;
                                Object var23 = null;
                                byte var4 = (byte)(602590800 ^ var42);
                                Object[] var33 = new Object[var4];
                                byte var5 = (byte)(602590801 ^ var42);
                                C162 var6 = par0;
                                var33[var5] = var6;
                                Object var14 = var13.call(var23, var33);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 525759113) {
                                    break label162;
                                }

                                var42 ^= 622740369;
                            } catch (Exception var44) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                    case 525759113:
                                        var42 ^= 1045473526;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -304925384) {
                                            break label165;
                                        }

                                        var42 = 825826944 ^ var42;
                                        ScriptModule var16 = this;
                                        String var24 = gpzfptmeyc(m858(), m764(), var42);
                                        C129.scriptError(var16, var24);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1679540537) {
                                            break label168;
                                        }

                                        var42 = 501220416 ^ var42;
                                        byte var17 = (byte)(828603495 ^ var42);
                                        String var26 = var44.getMessage();
                                        C129.print((boolean)var17, var26);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1961106631) {
                                            var42 ^= 656051784;
                                            ScriptModule var18 = this;
                                            HashMap var19 = var18.f934;
                                            String var27 = gpzfptmeyc(m862(), m764(), var42);
                                            Object var20 = var19.remove(var27);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1278242440) {
                                                break label183;
                                            }

                                            var42 ^= 1105708045;
                                            C134 var21 = C134.WARNING;
                                            StringBuilder var28 = new StringBuilder();
                                            String var34 = gpzfptmeyc(m859(), m764(), var42);
                                            StringBuilder var29 = var28.append(var34);
                                            ScriptModule var35 = this;
                                            String var36 = var35.getName();
                                            StringBuilder var30 = var29.append(var36);
                                            String var37 = gpzfptmeyc(m860(), m764(), var42);
                                            StringBuilder var31 = var30.append(var37);
                                            String var32 = var31.toString();
                                            String var38 = gpzfptmeyc(m861(), m764(), var42);
                                            float var39 = 7.0F;
                                            C435.post(var21, var32, var38, var39);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1125011182) {
                                                var42 = 1204921849 ^ var42;
                                                return;
                                            }
                                        }
                                        break label162;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 933522944) {
                                break label183;
                            }

                            var42 = m884(var42, 1856975508);

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 171027177) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var43) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                    case -200418952:
                                        var42 = 1449074986 ^ var42;
                                        break;
                                    case 1121843875:
                                        var42 = 545596753 ^ var42;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1190449194) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                                        case 59257479:
                                            break;
                                        case 221184695:
                                            var42 = 1485900254 ^ var42;
                                            return;
                                        case 497423184:
                                            return;
                                        case 943064825:
                                        default:
                                            break label165;
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1190449194) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (867133805 ^ var42)) {
                                int var56 = 990436319 ^ var42;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1961106631
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (243779734 ^ var42)) {
                                    var56 = 1251560963 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1125011182
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1670971595 ^ var42)) {
                                        var56 = 1143130701 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -2105762088
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1989594667 ^ var42)) {
                                            var56 = 1154674874 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 525759113
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1153085357 ^ var42)) {
                                                var56 = 1526704022 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 109901681
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1191419132 ^ var42)
                                                    )
                                                 {
                                                    var56 = 1909442950 ^ var42;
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
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 933522944) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (676893362 ^ var42)) {
                            int var54 = 1985518557 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1278242440
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (680354735 ^ var42)) {
                                var54 = 1446044735 ^ var42;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -304925384) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (1517124436 ^ var42));

                int var53 = 1538637683 ^ var42;
                throw new IllegalAccessException("double");
            } else {
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var42)) {
                        case 261489468:
                            var42 = 815664437 ^ var42;
                            return;
                        case 440724423:
                        default:
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -200418952) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (260900712 ^ var42));

                            int var10000 = 1781832159 ^ var42;
                            throw new IOException("double");
                        case 731774865:
                            return;
                        case 970802462:
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1395740311) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (53511810 ^ var42)) {
                int var50 = 977108168 ^ var42;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1121843875
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1191787316 ^ var42)) {
                    var50 = 1308141349 ^ var42;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1679540537
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2085712277 ^ var42)) {
                        var50 = 1755322865 ^ var42;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    @Override
    public void onCustomBlockRender(C412 par0) {
        int var45;
        label159: {
            label167: {
                var45 = 1696500567 ^ 1910466655 ^ 379626981;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 319436648) {
                    var45 ^= 459963069;
                    ScriptModule var2 = this;
                    HashMap var8 = var2.f934;
                    String var3 = gpzfptmeyc(m865(), m764(), var45);
                    byte var9 = var8.containsKey(var3);
                    if (var9 == (420166736 ^ var45)) {
                        var45 = 1946686856 ^ var45;
                        return;
                    }

                    label145:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -933633408) {
                        var45 ^= 275478286;

                        try {
                            ScriptModule var10 = this;
                            HashMap var11 = var10.f934;
                            String var22 = gpzfptmeyc(m864(), m764(), var45);
                            Object var12 = var11.get(var22);
                            JSObject var13 = (JSObject)var12;
                            Object var23 = null;
                            byte var4 = (byte)(157305695 ^ var45);
                            Object[] var33 = new Object[var4];
                            byte var5 = (byte)(157305694 ^ var45);
                            C412 var6 = par0;
                            var33[var5] = var6;
                            Object var14 = var13.call(var23, var33);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1258445552) {
                                break label167;
                            }

                            var45 ^= 1049860329;
                        } catch (Exception var44) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                case 1258445552:
                                    var45 = 893671737 ^ var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -517958855) {
                                        break label159;
                                    }

                                    var45 ^= 354462689;
                                    ScriptModule var16 = this;
                                    String var24 = gpzfptmeyc(m863(), m764(), var45);
                                    C129.scriptError(var16, var24);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1210436657) {
                                        break label159;
                                    }

                                    var45 = 1912532000 ^ var45;
                                    byte var17 = (byte)(1492800934 ^ var45);
                                    String var26 = var44.getMessage();
                                    C129.print((boolean)var17, var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -942494414) {
                                        var45 = 1116133553 ^ var45;
                                        ScriptModule var18 = this;
                                        HashMap var19 = var18.f934;
                                        String var27 = gpzfptmeyc(m866(), m764(), var45);
                                        Object var20 = var19.remove(var27);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -740005704) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -740005704) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != (1425781141 ^ var45));

                                            int var10000 = 1961288842 ^ var45;
                                            throw new IllegalAccessException("double");
                                        }

                                        var45 = 2083348363 ^ var45;
                                        C134 var21 = C134.WARNING;
                                        StringBuilder var28 = new StringBuilder();
                                        String var34 = gpzfptmeyc(m867(), m764(), var45);
                                        StringBuilder var29 = var28.append(var34);
                                        ScriptModule var35 = this;
                                        String var36 = var35.getName();
                                        StringBuilder var30 = var29.append(var36);
                                        String var37 = gpzfptmeyc(m868(), m764(), var45);
                                        StringBuilder var31 = var30.append(var37);
                                        String var32 = var31.toString();
                                        String var38 = gpzfptmeyc(m869(), m764(), var45);
                                        float var39 = 7.0F;
                                        C435.post(var21, var32, var38, var39);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 848205027) {
                                            var45 = 189987652 ^ var45;
                                            return;
                                        }
                                    }
                                    break label167;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -1080123975) {
                            break label167;
                        }

                        label155:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var45)) {
                                case 208166337:
                                    var45 ^= 887143086;
                                    break label155;
                                case 498439708:
                                default:
                                    break label145;
                                case 730630835:
                                    break label155;
                                case 801696689:
                            }
                        }

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var45) != 48378260) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var43) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var45)) {
                                case 412829896:
                                    var45 = 290026293 ^ var45;
                                    break;
                                case 1650631714:
                                    var45 = m884(var45, 1578520232);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1831808672) {
                            var45 = m884(var45, 2136552436);
                            return;
                        }
                        break label159;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != -933633408) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (765926302 ^ var45)) {
                        int var50 = 1381742841 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1746489027
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (959629816 ^ var45)) {
                            var50 = 258784510 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 319436648
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (2092689151 ^ var45)) {
                                var50 = 1572590604 ^ var45;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 848205027) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1097470942 ^ var45)) {
                    int var58 = 159753202 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1258445552
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (70468539 ^ var45)) {
                        var58 = 1477756184 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -942494414
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1115344560 ^ var45)) {
                            var58 = 644800791 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1080123975
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1827844646 ^ var45)) {
                                var58 = 1589006405 ^ var45;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) != 1650631714) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1321153720 ^ var45)) {
                int var53 = 2020352737 ^ var45;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -1831808672
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (379665958 ^ var45)) {
                    var53 = 423371889 ^ var45;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 412829896
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (640633832 ^ var45)) {
                        var53 = 1808041246 ^ var45;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == 1210436657
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (1897271617 ^ var45)) {
                            var53 = 674116079 ^ var45;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == -517958855
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var45) == (977124896 ^ var45)) {
                                var53 = 5106055 ^ var45;
                                throw new IOException();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onEnable() {
        int var40;
        var40 = 775297725 ^ 691115655 ^ 379626981;
        label175:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1925624072) {
            label171: {
                label193: {
                    var40 = 345871206 ^ var40;
                    ScriptModule var1 = this;
                    HashMap var6 = var1.f934;
                    String var2 = gpzfptmeyc(m874(), m764(), var40);
                    byte var7 = var6.containsKey(var2);
                    label168:
                    if (var7 != (87734969 ^ var40)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 701879752) {
                            break label193;
                        }

                        var40 ^= 863991980;

                        try {
                            ScriptModule var8 = this;
                            HashMap var9 = var8.f934;
                            String var21 = gpzfptmeyc(m870(), m764(), var40);
                            Object var10 = var9.get(var21);
                            JSObject var11 = (JSObject)var10;
                            Object var22 = null;
                            byte var3 = (byte)(910541333 ^ var40);
                            Object[] var32 = new Object[var3];
                            Object var12 = var11.call(var22, var32);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1305603927) {
                                break label193;
                            }

                            var40 ^= 1428146156;
                        } catch (Exception var42) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                                case -1305603927:
                                    var40 = 1217772074 ^ var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -159137285) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -159137285) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1444828625 ^ var40));

                                        int var53 = 1920892003 ^ var40;
                                        throw new IllegalAccessException("double");
                                    }

                                    var40 = 615352001 ^ var40;
                                    ScriptModule var15 = this;
                                    String var23 = gpzfptmeyc(m876(), m764(), var40);
                                    C129.scriptError(var15, var23);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -739248142) {
                                        break label175;
                                    }

                                    var40 = 1432208872 ^ var40;
                                    byte var16 = (byte)(253770518 ^ var40);
                                    String var25 = var42.getMessage();
                                    C129.print((boolean)var16, var25);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 2030164144) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 2030164144) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (760686675 ^ var40));

                                        int var50 = 1190256078 ^ var40;
                                        throw new RuntimeException("double");
                                    }

                                    var40 = 1675608036 ^ var40;
                                    ScriptModule var17 = this;
                                    HashMap var18 = var17.f934;
                                    String var26 = gpzfptmeyc(m875(), m764(), var40);
                                    Object var19 = var18.remove(var26);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1744578451) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1744578451) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1914649790 ^ var40));

                                        int var10000 = 1101902322 ^ var40;
                                        throw new IllegalAccessException("double");
                                    }

                                    var40 = 1160078674 ^ var40;
                                    C134 var20 = C134.WARNING;
                                    StringBuilder var27 = new StringBuilder();
                                    String var33 = gpzfptmeyc(m871(), m764(), var40);
                                    StringBuilder var28 = var27.append(var33);
                                    ScriptModule var34 = this;
                                    String var35 = var34.getName();
                                    StringBuilder var29 = var28.append(var35);
                                    String var36 = gpzfptmeyc(m872(), m764(), var40);
                                    StringBuilder var30 = var29.append(var36);
                                    String var31 = var30.toString();
                                    String var37 = gpzfptmeyc(m873(), m764(), var40);
                                    float var4 = 7.0F;
                                    C435.post(var20, var31, var37, var4);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1322716417) {
                                        break label171;
                                    }

                                    var40 = 894746728 ^ var40;
                                    break label168;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 449851339) {
                            break label171;
                        }

                        var40 = m884(var40, 1214049591);

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var40) != 56444937) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var41) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                                case 1480017521:
                                    var40 = 791694544 ^ var40;
                                    break;
                                case 1909973169:
                                    var40 = 705452040 ^ var40;
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 565518576) {
                            break label171;
                        }

                        var40 = 414746070 ^ var40;
                    } else {
                        var40 = m884(var40, 431266673);
                    }

                    ScriptModule var13 = this;
                    var13.onEnable();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -462352832) {
                        var40 = 1125043861 ^ var40;
                        return;
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -462352832) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (238801470 ^ var40));

                    int var54 = 1238762833 ^ var40;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 701879752) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1441923909 ^ var40)) {
                        int var58 = 219761475 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1305603927
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1052678972 ^ var40)) {
                            var58 = 1972697782 ^ var40;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1322716417) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (925755522 ^ var40)) {
                    int var55 = 999499322 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 565518576
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (2031665248 ^ var40)) {
                        var55 = 2001444295 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 449851339
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1074988587 ^ var40)) {
                            var55 = 1921087898 ^ var40;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -739248142) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1336997222 ^ var40)) {
                int var51 = 404882150 ^ var40;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1925624072
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1807388422 ^ var40)) {
                    var51 = 2067519553 ^ var40;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    @Override
    public void onDisable() {
        int var40;
        label185: {
            var40 = 124026773 ^ 806126116 ^ 379626981;
            label155:
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 239256225) {
                var40 ^= 1550356034;
                ScriptModule var1 = this;
                HashMap var6 = var1.f934;
                String var2 = gpzfptmeyc(m881(), m764(), var40);
                byte var7 = var6.containsKey(var2);
                label174:
                if (var7 != (2107692566 ^ var40)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -318328653) {
                        break label185;
                    }

                    var40 ^= 344161894;

                    try {
                        ScriptModule var8 = this;
                        HashMap var9 = var8.f934;
                        String var21 = gpzfptmeyc(m877(), m764(), var40);
                        Object var10 = var9.get(var21);
                        JSObject var11 = (JSObject)var10;
                        Object var22 = null;
                        byte var3 = (byte)(1763944560 ^ var40);
                        Object[] var32 = new Object[var3];
                        Object var12 = var11.call(var22, var32);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1226654595) {
                            break label185;
                        }

                        var40 ^= 1173982044;
                    } catch (Exception var42) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                            case 1226654595:
                                var40 = m884(var40, 239724457);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 995262155) {
                                    break label185;
                                }

                                var40 = 587261720 ^ var40;
                                ScriptModule var15 = this;
                                String var23 = gpzfptmeyc(m883(), m764(), var40);
                                C129.scriptError(var15, var23);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 592791050) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 592791050) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1739454518 ^ var40));

                                    int var49 = 2080776250 ^ var40;
                                    throw new IOException("double");
                                }

                                var40 = 1269915516 ^ var40;
                                byte var16 = (byte)(266074045 ^ var40);
                                String var25 = var42.getMessage();
                                C129.print((boolean)var16, var25);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 2128592360) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 2128592360) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1850154569 ^ var40));

                                    int var48 = 248698296 ^ var40;
                                    throw new IOException("double");
                                }

                                var40 = 751047275 ^ var40;
                                ScriptModule var17 = this;
                                HashMap var18 = var17.f934;
                                String var26 = gpzfptmeyc(m882(), m764(), var40);
                                Object var19 = var18.remove(var26);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 419376817) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 419376817) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1773819917 ^ var40));

                                    int var10000 = 1706329578 ^ var40;
                                    throw new RuntimeException("double");
                                }

                                var40 = 1030305218 ^ var40;
                                C134 var20 = C134.WARNING;
                                StringBuilder var27 = new StringBuilder();
                                String var33 = gpzfptmeyc(m878(), m764(), var40);
                                StringBuilder var28 = var27.append(var33);
                                ScriptModule var34 = this;
                                String var35 = var34.getName();
                                StringBuilder var29 = var28.append(var35);
                                String var36 = gpzfptmeyc(m879(), m764(), var40);
                                StringBuilder var30 = var29.append(var36);
                                String var31 = var30.toString();
                                String var37 = gpzfptmeyc(m880(), m764(), var40);
                                float var4 = 7.0F;
                                C435.post(var20, var31, var37, var4);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -206143328) {
                                    break label185;
                                }

                                var40 ^= 665605826;
                                break label174;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1724979553) {
                        break label155;
                    }

                    var40 = 68088398 ^ var40;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var40) != 253525369) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var41) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var40)) {
                            case -1653220398:
                                var40 = 275403867 ^ var40;
                                break;
                            case 1185319697:
                                var40 = m884(var40, 1796226627);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 505903370) {
                        break label185;
                    }

                    label168:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                            case 55430283:
                                var40 ^= 2048813559;
                                break label168;
                            case 101177983:
                            default:
                                break label155;
                            case 1806509062:
                                break;
                            case 1939395002:
                                break label168;
                        }
                    }
                } else {
                    label162:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                            case 57140074:
                                var40 ^= 1148866752;
                                break label162;
                            case 497717470:
                                break;
                            case 891025375:
                            default:
                                break label185;
                            case 941734665:
                                break label162;
                        }
                    }
                }

                ScriptModule var13 = this;
                var13.onDisable();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -824953167) {
                    var40 = 1001601964 ^ var40;
                    return;
                }
                break label185;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 1724979553) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (865243909 ^ var40)) {
                    int var50 = 1271656658 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 239256225
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1234612820 ^ var40)) {
                        var50 = 1743806322 ^ var40;
                        throw new RuntimeException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1653220398) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1129097730 ^ var40)) {
                int var52 = 232128078 ^ var40;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 505903370
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (472111191 ^ var40)) {
                    var52 = 1515522913 ^ var40;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 995262155
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (820716687 ^ var40)) {
                        var52 = 1787061571 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -318328653
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (476560865 ^ var40)) {
                            var52 = 1594580958 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -206143328
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1376648092 ^ var40)) {
                                var52 = 92139864 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -824953167
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1227374597 ^ var40)) {
                                    var52 = 1142967362 ^ var40;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1226654595
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1403394466 ^ var40)) {
                                        var52 = 374506919 ^ var40;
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

    public File getFile() {
        int var5 = 752775548 ^ 354856408 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 2059651593) {
            var5 = 95296119 ^ var5;
            ScriptModule var1 = this;
            return var1.f935;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 2059651593) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1468375711 ^ var5)) {
                int var10000 = 1163278855 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1471355313
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (759986551 ^ var5)) {
                    var10000 = 145677003 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isReloadable() {
        int var5 = 2033496408 ^ 386243773 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -997441533) {
            var5 = 426986414 ^ var5;
            ScriptModule var1 = this;
            return var1.f936;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -997441533) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (408628882 ^ var5)) {
                int var10000 = 460309309 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 253107571
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1558958269 ^ var5)) {
                    var10000 = 365378023 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public void setReloadable(boolean par0) {
        int var6 = 346088741 ^ 1668661801 ^ 379626981;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 195827531) {
            var6 = 1735674065 ^ var6;
            ScriptModule var2 = this;
            boolean var3 = par0;
            var2.f936 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 195827531) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (333786326 ^ var6)) {
                    int var10000 = 1899798571 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 806244800
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1396705571 ^ var6)) {
                        var10000 = 1408689072 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f939[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f939[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f939[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f939[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f939[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f939[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f939[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f939[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f939[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f939[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f939[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f939[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f939[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f939[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f939[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f939[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f939[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(5538847169845150859L).nextInt();
        f937 = 949094633 ^ var3;
    }

    public static String gpzfptmeyc(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m764() {
        return new byte[]{
            47,
            44,
            92,
            104,
            10,
            83,
            56,
            68,
            15,
            100,
            38,
            66,
            120,
            87,
            91,
            17,
            89,
            8,
            124,
            46,
            81,
            118,
            77,
            27,
            22,
            91,
            33,
            72,
            94,
            21,
            119,
            16,
            110,
            73,
            86,
            79,
            127,
            41,
            114,
            105,
            13,
            116,
            78,
            121,
            104,
            88,
            84
        };
    }

    private static byte[] m765() {
        return new byte[]{-32, -28, 101, 45, 58, 3, 8, 27, 55, 54, 23, 16, 65, 18};
    }

    private static byte[] m766() {
        return new byte[]{-32, -25, 107, 43, 56, 1, 12, 26, 59, 48, 23, 19, 79, 20};
    }

    private static byte[] m767() {
        return new byte[]{-30, -29, 100, 40, 62, 5, 9, 29, 63, 51, 22, 31, 74, 17};
    }

    private static byte[] m768() {
        return new byte[]{-26, -27, 109, 124};
    }

    private static byte[] m769() {
        return new byte[]{-26, -27, 109, 124, 51, 69, 9, 46, 61, 48, 16, 1, 78, 7, 109, 80, 96, 78};
    }

    private static byte[] m770() {
        return new byte[]{
            -26,
            -27,
            109,
            12,
            51,
            0,
            9,
            19,
            61,
            55,
            16,
            22,
            78,
            28,
            109,
            18,
            96,
            126,
            75,
            56,
            96,
            37,
            116,
            91,
            39,
            7,
            19,
            17,
            104,
            80,
            65,
            9,
            88,
            13,
            111,
            19,
            72,
            115,
            67,
            48,
            52,
            35,
            127,
            36,
            90,
            10,
            98,
            122
        };
    }

    private static byte[] m771() {
        return new byte[]{
            -32,
            -31,
            107,
            53,
            63,
            15,
            1,
            82,
            63,
            47,
            23,
            21,
            79,
            13,
            110,
            71,
            96,
            91,
            76,
            101,
            96,
            118,
            122,
            107,
            35,
            73,
            24,
            27,
            110,
            90,
            70,
            71,
            89,
            19,
            99,
            9
        };
    }

    private static byte[] m772() {
        return new byte[]{
            -28,
            -21,
            108,
            54,
            50,
            13,
            0,
            82,
            58,
            34,
            30,
            26,
            79,
            14,
            107,
            77,
            111,
            88,
            73,
            100,
            97,
            97,
            117,
            78,
            46,
            27,
            20,
            24,
            102,
            75,
            64,
            92
        };
    }

    private static byte[] m773() {
        return new byte[]{-32, -29, 107, 35, 61, 3, 15, 19, 58, 49, 23, 23, 79, 29};
    }

    private static byte[] m774() {
        return new byte[]{-32, -26, 104, 45, 60, 8, 8, 22, 60, 54, 23, 18, 76, 19};
    }

    private static byte[] m775() {
        return new byte[]{-32, -21, 110, 127};
    }

    private static byte[] m776() {
        return new byte[]{-32, -21, 110, 127, 63, 74, 10, 33, 60, 54, 23, 8, 74, 11, 110, 88, 107, 74};
    }

    private static byte[] m777() {
        return new byte[]{
            -32,
            -21,
            110,
            14,
            63,
            2,
            10,
            19,
            60,
            49,
            23,
            31,
            74,
            16,
            110,
            8,
            107,
            91,
            79,
            105,
            96,
            43,
            127,
            64,
            35,
            22,
            19,
            94,
            109,
            81,
            70,
            70,
            92,
            16,
            99,
            25,
            77,
            126,
            65,
            60,
            60,
            41,
            124,
            40
        };
    }

    private static byte[] m778() {
        return new byte[]{-32, -29, 105, 35, 62, 11, 9, 21, 62, 48, 23, 23, 77, 29};
    }

    private static byte[] m779() {
        return new byte[]{-23, -27, 101, 61, 60, 11, 11, 21, 60, 40};
    }

    private static byte[] m780() {
        return new byte[]{
            -32,
            -28,
            107,
            57,
            58,
            13,
            10,
            81,
            56,
            52,
            23,
            29,
            79,
            14,
            107,
            85,
            107,
            29,
            75,
            120,
            96,
            55,
            122,
            70,
            38,
            5,
            19,
            9
        };
    }

    private static byte[] m781() {
        return new byte[]{-29, -30, 110, 120};
    }

    private static byte[] m782() {
        return new byte[]{-29, -30, 110, 120, 57, 75, 10, 37, 62, 62, 20, 1, 74, 12, 104, 89, 107, 78};
    }

    private static byte[] m783() {
        return new byte[]{
            -29,
            -30,
            110,
            25,
            57,
            3,
            10,
            23,
            62,
            41,
            20,
            83,
            74,
            0,
            104,
            95,
            107,
            95,
            77,
            121,
            99,
            51,
            127,
            9,
            37,
            22,
            19,
            20,
            111,
            64,
            69,
            78,
            92,
            26,
            101,
            19,
            77,
            126,
            67,
            52
        };
    }

    private static byte[] m784() {
        return new byte[]{-32, -29, 107, 63, 50, 2, 0, 28, 57, 32};
    }

    private static byte[] m785() {
        return new byte[]{-32, -21, 109, 63, 60, 10, 1, 16, 57, 39};
    }

    private static byte[] m786() {
        return new byte[]{
            -32,
            -26,
            111,
            51,
            57,
            11,
            8,
            85,
            62,
            38,
            19,
            16,
            74,
            2,
            109,
            68,
            104,
            78,
            77,
            122,
            98,
            40,
            126,
            70,
            38,
            74,
            16,
            28,
            107,
            80,
            69,
            70,
            88,
            23,
            103,
            10
        };
    }

    private static byte[] m787() {
        return new byte[]{-28, -27, 108, 123};
    }

    private static byte[] m788() {
        return new byte[]{-28, -27, 108, 123, 51, 69, 15, 32, 59, 50, 16, 0, 73, 7, 109, 86, 110, 72};
    }

    private static byte[] m789() {
        return new byte[]{
            -28,
            -27,
            108,
            10,
            51,
            4,
            15,
            21,
            59,
            52,
            16,
            37,
            73,
            15,
            109,
            74,
            110,
            87,
            73,
            56,
            97,
            34,
            116,
            91,
            33,
            9,
            21,
            19,
            104,
            81,
            70,
            9,
            88,
            11,
            97,
            21,
            74,
            115,
            66,
            55,
            52,
            35,
            121,
            42,
            92,
            8,
            98,
            123
        };
    }

    private static byte[] m790() {
        return new byte[]{-29, -29, 104, 41, 61, 0, 12, 16, 54, 48, 20, 5, 76, 4, 108, 79, 109, 81};
    }

    private static byte[] m791() {
        return new byte[]{-26, -27, 100, 43, 61, 3, 0, 23, 58, 54, 16, 13, 72, 1, 106, 69, 108, 86};
    }

    private static byte[] m792() {
        return new byte[]{-32, -29, 106, 34, 59, 1, 0, 23, 60, 49, 23, 5, 78, 15, 106, 78, 97, 86};
    }

    private static byte[] m793() {
        return new byte[]{
            -32,
            -27,
            109,
            32,
            50,
            7,
            15,
            18,
            59,
            45,
            23,
            17,
            73,
            29,
            99,
            100,
            110,
            90,
            72,
            109,
            96,
            51,
            124,
            66,
            46,
            4,
            22,
            26
        };
    }

    private static byte[] m794() {
        return new byte[]{
            -32,
            -28,
            111,
            47,
            56,
            11,
            9,
            20,
            54,
            37,
            23,
            16,
            75,
            18,
            105,
            104,
            104,
            92,
            69,
            101,
            96,
            50,
            126,
            77,
            36,
            8,
            16,
            28
        };
    }

    private static byte[] m795() {
        return new byte[]{-32, -32, 101, 126};
    }

    private static byte[] m796() {
        return new byte[]{-32, -32, 101, 126, 59, 74, 10, 47, 62, 52, 31, 4, 73, 7, 105, 89, 104, 79};
    }

    private static byte[] m797() {
        return new byte[]{
            -32,
            -32,
            101,
            12,
            59,
            6,
            10,
            29,
            62,
            46,
            31,
            19,
            73,
            28,
            105,
            122,
            104,
            94,
            69,
            116,
            96,
            43,
            127,
            110,
            39,
            13,
            24,
            15,
            111,
            95,
            69,
            73,
            95,
            29,
            111,
            30,
            78,
            48,
            64,
            52,
            60,
            49,
            119,
            40,
            89,
            15,
            102,
            99,
            29,
            79,
            81,
            75,
            98,
            111,
            118,
            91,
            85,
            122,
            123,
            45,
            102,
            6,
            35,
            4,
            57,
            43
        };
    }

    private static byte[] m798() {
        return new byte[]{
            -32,
            -29,
            108,
            56,
            60,
            9,
            10,
            93,
            54,
            36,
            23,
            30,
            72,
            15,
            109,
            92,
            107,
            84,
            69,
            108,
            96,
            11,
            125,
            71,
            32,
            28,
            19,
            2,
            103,
            68,
            70,
            71,
            94,
            21,
            96,
            91,
            77,
            117,
            75,
            47,
            60,
            33,
            126,
            46,
            94,
            24
        };
    }

    private static byte[] m799() {
        return new byte[]{
            -32,
            -27,
            107,
            32,
            62,
            7,
            8,
            16,
            63,
            43,
            23,
            17,
            79,
            29,
            111,
            100,
            105,
            88,
            76,
            107,
            96,
            51,
            122,
            66,
            34,
            4,
            17,
            24
        };
    }

    private static byte[] m800() {
        return new byte[]{-26, -30, 111, 124};
    }

    private static byte[] m801() {
        return new byte[]{-26, -30, 111, 124, 59, 69, 15, 38, 56, 48, 23, 3, 78, 15, 109, 86, 104, 75};
    }

    private static byte[] m802() {
        return new byte[]{
            -26,
            -30,
            111,
            9,
            59,
            10,
            15,
            7,
            56,
            63,
            23,
            21,
            78,
            42,
            109,
            73,
            104,
            94,
            75,
            123,
            98,
            96,
            124,
            72,
            33,
            28,
            22,
            26,
            111,
            72,
            65,
            85,
            88,
            94,
            103,
            13,
            72,
            118,
            65,
            51,
            60,
            45,
            121,
            41,
            95,
            11,
            101,
            121,
            26,
            9
        };
    }

    private static byte[] m803() {
        return new byte[]{
            -25,
            -27,
            100,
            56,
            50,
            9,
            11,
            84,
            62,
            37,
            16,
            21,
            65,
            29,
            111,
            78,
            105,
            93,
            74,
            84,
            105,
            32,
            117,
            78,
            37,
            15,
            16,
            94,
            104,
            72,
            78,
            94,
            90,
            31,
            102,
            16,
            73,
            107
        };
    }

    private static byte[] m804() {
        return new byte[]{-32, -32, 109, 44, 61, 10, 0, 15, 57, 59, 23, 21, 73, 40, 108, 72, 97, 80, 74, 121};
    }

    private static byte[] m805() {
        return new byte[]{-32, -26, 111, 42, 56, 9, 8, 7, 63, 57, 23, 19, 75, 46, 105, 75, 105, 88, 76, 123};
    }

    private static byte[] m806() {
        return new byte[]{-32, -27, 110, 45, 57, 8, 11, 0, 59, 49, 23, 16, 74, 41, 104, 74, 106, 95, 72, 115};
    }

    private static byte[] m807() {
        return new byte[]{-32, -28, 111, 43, 57, 0, 0, 24, 55, 48, 23, 16, 75, 20, 104, 20, 97, 126};
    }

    private static byte[] m808() {
        return new byte[]{-32, -28, 105, 47, 59, 6, 1, 30, 62, 55, 23, 16, 77, 16, 106, 18, 96, 120};
    }

    private static byte[] m809() {
        return new byte[]{-28, -32, 111, 114};
    }

    private static byte[] m810() {
        return new byte[]{-28, -32, 111, 114, 51, 75, 1, 34, 61, 50, 21, 3, 64, 7, 99, 88, 108, 78};
    }

    private static byte[] m811() {
        return new byte[]{
            -28,
            -32,
            111,
            2,
            51,
            14,
            1,
            31,
            61,
            53,
            21,
            20,
            64,
            28,
            99,
            27,
            108,
            126,
            73,
            61,
            98,
            43,
            116,
            85,
            47,
            11,
            19,
            19,
            109,
            82,
            79,
            9,
            86,
            5,
            99,
            19,
            74,
            118,
            65,
            62,
            52,
            45,
            119,
            40,
            90,
            8,
            103,
            120
        };
    }

    private static byte[] m812() {
        return new byte[]{-29, -32, 105, 45, 50, 14, 13, 19, 55, 50, 21, 18, 79, 29, 99, 23, 96, 116};
    }

    private static byte[] m813() {
        return new byte[]{
            -29,
            -30,
            108,
            56,
            60,
            13,
            1,
            85,
            60,
            33,
            20,
            22,
            72,
            0,
            109,
            69,
            96,
            92,
            79,
            107,
            99,
            116,
            125,
            102,
            32,
            75,
            24,
            28,
            109,
            84,
            69,
            68,
            94,
            30,
            96,
            11
        };
    }

    private static byte[] m814() {
        return new byte[]{-23, -32, 109, 61, 56, 9, 15, 6, 59, 53, 21, 28, 64, 11};
    }

    private static byte[] m815() {
        return new byte[]{-25, -28, 109, 115};
    }

    private static byte[] m816() {
        return new byte[]{-25, -28, 109, 115, 57, 68, 10, 33, 57, 48, 23, 9, 75, 9, 105, 87, 111, 75};
    }

    private static byte[] m817() {
        return new byte[]{
            -25,
            -28,
            109,
            28,
            57,
            11,
            10,
            6,
            57,
            58,
            23,
            20,
            75,
            14,
            105,
            7,
            111,
            90,
            77,
            97,
            98,
            36,
            127,
            67,
            32,
            24,
            16,
            81,
            109,
            87,
            69,
            72,
            88,
            18,
            103,
            25,
            76,
            127,
            64,
            59,
            59,
            38,
            127,
            36
        };
    }

    private static byte[] m818() {
        return new byte[]{
            -32,
            -27,
            104,
            49,
            60,
            15,
            13,
            87,
            56,
            62,
            23,
            27,
            76,
            19,
            109,
            74,
            108,
            84,
            75,
            119,
            96,
            96,
            121,
            78,
            32,
            31,
            20,
            30,
            105,
            76,
            70,
            82
        };
    }

    private static byte[] m819() {
        return new byte[]{-32, -28, 107, 60, 61, 9, 15, 5, 54, 56, 23, 26, 79, 0};
    }

    private static byte[] m820() {
        return new byte[]{-23, -21, 105, 50, 58, 10, 11, 2, 55, 53, 30, 24, 79, 9};
    }

    private static byte[] m821() {
        return new byte[]{-32, -31, 110, 55, 51, 10, 8, 11, 57, 56};
    }

    private static byte[] m822() {
        return new byte[]{-29, -31, 109, 49, 57, 12, 12, 10, 62, 51};
    }

    private static byte[] m823() {
        return new byte[]{-32, -21, 111, 48, 51, 4, 0, 1, 54, 48};
    }

    private static byte[] m824() {
        return new byte[]{
            -29,
            -29,
            109,
            48,
            60,
            9,
            8,
            81,
            63,
            57,
            20,
            29,
            73,
            16,
            109,
            64,
            105,
            29,
            76,
            123,
            99,
            48,
            124,
            79,
            32,
            1,
            17,
            9
        };
    }

    private static byte[] m825() {
        return new byte[]{-29, -30, 111, 114};
    }

    private static byte[] m826() {
        return new byte[]{-29, -30, 111, 114, 60, 74, 15, 47, 63, 51, 20, 1, 75, 6, 109, 88, 110, 68};
    }

    private static byte[] m827() {
        return new byte[]{
            -29,
            -30,
            111,
            29,
            60,
            5,
            15,
            10,
            63,
            53,
            20,
            83,
            75,
            10,
            109,
            94,
            110,
            85,
            76,
            116,
            99,
            51,
            126,
            3,
            32,
            23,
            22,
            30,
            110,
            77,
            69,
            78,
            93,
            16,
            96,
            18,
            72,
            116,
            66,
            57
        };
    }

    private static byte[] m828() {
        return new byte[]{-24, -29, 105, 47, 60, 3, 8, 19, 59, 54};
    }

    private static byte[] m829() {
        return new byte[]{-24, -29, 109, 36, 50, 14, 14, 16, 60, 54};
    }

    private static byte[] m830() {
        return new byte[]{-29, -32, 104, 40, 57, 10, 12, 22, 61, 60};
    }

    private static byte[] m831() {
        return new byte[]{-32, -27, 107, 121};
    }

    private static byte[] m832() {
        return new byte[]{-32, -27, 107, 121, 58, 64, 8, 46, 55, 49, 23, 6, 79, 13, 107, 82, 105, 69};
    }

    private static byte[] m833() {
        return new byte[]{
            -32,
            -27,
            107,
            15,
            58,
            9,
            8,
            30,
            55,
            57,
            23,
            84,
            79,
            1,
            107,
            84,
            105,
            84,
            68,
            118,
            96,
            52,
            122,
            8,
            38,
            29,
            17,
            31,
            102,
            79,
            70,
            73,
            89,
            27,
            102,
            24,
            79,
            117,
            74,
            59
        };
    }

    private static byte[] m834() {
        return new byte[]{
            -29,
            -29,
            106,
            57,
            58,
            13,
            10,
            81,
            58,
            36,
            20,
            27,
            78,
            12,
            107,
            74,
            107,
            29,
            73,
            127,
            99,
            48,
            123,
            70,
            38,
            5,
            19,
            9
        };
    }

    private static byte[] m835() {
        return new byte[]{-29, -30, 110, 47, 61, 2, 13, 18, 60, 62, 20, 22, 74, 20, 108, 114, 108, 88, 79, 113, 99, 35};
    }

    private static byte[] m836() {
        return new byte[]{-32, -27, 108, 42, 61, 1, 15, 16, 55, 60, 23, 17, 72, 17, 108, 113, 110, 90, 68, 115, 96, 36};
    }

    private static byte[] m837() {
        return new byte[]{
            -32, -21, 106, 46, 51, 7, 10, 16, 61, 62, 30, 17, 78, 26, 110, 112, 110, 95, 77, 120, 103, 36
        };
    }

    private static byte[] m838() {
        return new byte[]{
            -27,
            -22,
            101,
            57,
            58,
            4,
            8,
            87,
            62,
            32,
            31,
            26,
            64,
            4,
            98,
            74,
            106,
            92,
            72,
            99,
            104,
            29,
            125,
            71,
            38,
            6,
            16,
            24,
            103,
            12,
            79,
            69,
            87,
            15,
            101,
            27,
            75,
            126,
            75,
            37
        };
    }

    private static byte[] m839() {
        return new byte[]{-32, -32, 101, 125};
    }

    private static byte[] m840() {
        return new byte[]{-32, -32, 101, 125, 61, 68, 11, 36, 54, 50, 23, 3, 65, 9, 108, 86, 106, 79};
    }

    private static byte[] m841() {
        return new byte[]{
            -32,
            -32,
            101,
            15,
            61,
            5,
            11,
            20,
            54,
            58,
            23,
            20,
            65,
            20,
            108,
            117,
            106,
            94,
            69,
            117,
            96,
            33,
            116,
            12,
            33,
            9,
            18,
            13,
            103,
            69,
            70,
            77,
            87,
            10,
            97,
            88,
            76,
            111,
            75,
            50,
            60,
            43,
            119,
            33,
            95,
            14,
            103,
            120,
            21,
            12,
            89,
            93
        };
    }

    private static byte[] m842() {
        return new byte[]{-32, -31, 109, 114};
    }

    private static byte[] m843() {
        return new byte[]{-32, -31, 109, 114, 60, 75, 0, 36, 55, 49, 23, 2, 73, 6, 109, 89, 97, 79};
    }

    private static byte[] m844() {
        return new byte[]{
            -32,
            -31,
            109,
            0,
            60,
            10,
            0,
            20,
            55,
            57,
            23,
            21,
            73,
            27,
            109,
            123,
            97,
            94,
            68,
            123,
            96,
            33,
            124,
            74,
            32,
            21,
            25,
            30,
            102,
            3,
            70,
            71,
            95,
            7,
            96,
            18,
            71,
            116,
            74,
            43,
            60,
            102,
            127,
            52,
            94,
            14,
            108,
            112,
            20,
            5,
            89,
            89,
            98,
            100,
            114,
            82,
            92,
            113
        };
    }

    private static byte[] m845() {
        return new byte[]{
            -32,
            -31,
            106,
            40,
            58,
            3,
            1,
            19,
            59,
            57,
            23,
            21,
            78,
            19,
            107,
            114,
            96,
            89,
            72,
            123,
            96,
            33,
            123,
            66,
            38,
            28,
            24,
            25
        };
    }

    private static byte[] m846() {
        return new byte[]{
            -29,
            -28,
            107,
            32,
            58,
            7,
            10,
            16,
            56,
            61,
            17,
            16,
            64,
            19,
            110,
            113,
            110,
            90,
            78,
            122,
            102,
            43,
            125,
            71,
            36,
            26,
            22,
            31
        };
    }

    private static byte[] m847() {
        return new byte[]{
            -32,
            -21,
            108,
            52,
            56,
            5,
            8,
            92,
            60,
            37,
            23,
            27,
            72,
            1,
            105,
            66,
            105,
            85,
            79,
            107,
            96,
            28,
            125,
            75,
            36,
            0,
            17,
            21,
            109,
            77,
            70,
            94,
            94,
            25,
            100,
            87,
            79,
            116,
            65,
            46,
            60,
            41,
            126,
            34,
            90,
            20
        };
    }

    private static byte[] m848() {
        return new byte[]{
            -32,
            -27,
            111,
            40,
            56,
            5,
            11,
            21,
            54,
            60,
            23,
            17,
            75,
            19,
            105,
            116,
            106,
            95,
            69,
            126,
            96,
            37,
            126,
            66,
            36,
            26,
            18,
            31
        };
    }

    private static byte[] m849() {
        return new byte[]{-32, -25, 107, 49, 51, 16, 10, 8, 61, 60, 23, 21, 79, 4};
    }

    private static byte[] m850() {
        return new byte[]{
            -32,
            -32,
            111,
            52,
            50,
            13,
            10,
            80,
            55,
            60,
            23,
            5,
            75,
            22,
            99,
            64,
            107,
            95,
            68,
            124,
            96,
            101,
            126,
            75,
            46,
            29,
            19,
            25,
            102,
            66,
            70,
            87
        };
    }

    private static byte[] m851() {
        return new byte[]{-23, -27, 100, 60, 58, 22, 1, 0, 57, 61, 16, 25, 77, 12};
    }

    private static byte[] m852() {
        return new byte[]{-32, -27, 106, 56, 56, 30, 12, 1, 56, 52, 16, 23, 73, 14};
    }

    private static byte[] m853() {
        return new byte[]{-27, -21, 111, 123};
    }

    private static byte[] m854() {
        return new byte[]{-27, -21, 111, 123, 58, 75, 0, 32, 57, 51, 30, 3, 73, 14, 99, 89, 110, 74};
    }

    private static byte[] m855() {
        return new byte[]{
            -27,
            -21,
            111,
            24,
            58,
            31,
            0,
            7,
            57,
            49,
            30,
            18,
            73,
            12,
            99,
            9,
            110,
            91,
            72,
            96,
            98,
            34,
            125,
            77,
            46,
            24,
            23,
            92,
            102,
            83,
            70,
            78,
            86,
            29,
            97,
            22,
            75,
            112,
            65,
            60,
            61,
            41,
            118,
            42
        };
    }

    private static byte[] m856() {
        return new byte[]{
            -28, -26, 108, 44, 58, 14, 14, 24, 61, 53, 19, 23, 78, 21, 99, 106, 107, 85, 73, 127, 97, 37, 125, 79
        };
    }

    private static byte[] m857() {
        return new byte[]{
            -25, -29, 110, 47, 51, 6, 0, 26, 62, 54, 22, 21, 77, 28, 107, 100, 105, 86, 74, 122, 99, 38, 116, 71
        };
    }

    private static byte[] m858() {
        return new byte[]{
            -26,
            -25,
            106,
            57,
            59,
            14,
            12,
            83,
            54,
            33,
            18,
            17,
            64,
            8,
            104,
            65,
            110,
            84,
            75,
            104,
            103,
            3,
            124,
            71,
            34,
            8,
            24,
            26,
            106,
            79,
            79,
            1,
            93,
            24,
            97,
            0,
            72,
            120,
            68,
            63,
            60,
            51
        };
    }

    private static byte[] m859() {
        return new byte[]{-32, -25, 106, 115};
    }

    private static byte[] m860() {
        return new byte[]{-32, -25, 106, 115, 51, 75, 14, 36, 60, 63, 23, 4, 78, 7, 98, 89, 111, 79};
    }

    private static byte[] m861() {
        return new byte[]{
            -32,
            -25,
            106,
            3,
            51,
            14,
            14,
            25,
            60,
            56,
            23,
            19,
            78,
            28,
            98,
            9,
            111,
            86,
            79,
            121,
            96,
            38,
            123,
            71,
            47,
            15,
            23,
            91,
            109,
            72,
            70,
            82,
            88,
            21,
            111,
            25,
            73,
            110,
            65,
            113,
            60,
            53,
            120,
            46,
            81,
            12,
            98,
            115,
            31,
            5,
            89,
            90,
            101,
            100,
            125,
            83
        };
    }

    private static byte[] m862() {
        return new byte[]{
            -30, -28, 107, 42, 51, 6, 14, 26, 56, 51, 17, 16, 72, 28, 107, 106, 105, 80, 79, 125, 102, 35, 116, 71
        };
    }

    private static byte[] m863() {
        return new byte[]{
            -25,
            -21,
            100,
            48,
            61,
            8,
            12,
            93,
            59,
            49,
            30,
            15,
            73,
            19,
            110,
            81,
            96,
            83,
            74,
            123,
            105,
            5,
            122,
            66,
            34,
            13,
            21,
            29,
            102,
            70,
            70,
            117,
            91,
            24,
            111,
            21,
            73,
            117,
            74,
            61,
            58,
            51,
            122,
            96,
            92,
            11,
            108,
            97,
            29,
            14,
            93,
            80,
            106,
            120
        };
    }

    private static byte[] m864() {
        return new byte[]{
            -32,
            -26,
            107,
            56,
            58,
            19,
            14,
            14,
            59,
            33,
            19,
            26,
            75,
            10,
            110,
            101,
            96,
            80,
            77,
            116,
            102,
            38,
            125,
            69,
            32,
            48,
            21,
            28,
            107,
            76,
            68,
            68,
            91,
            26,
            111,
            9
        };
    }

    private static byte[] m865() {
        return new byte[]{
            -27,
            -31,
            108,
            58,
            60,
            16,
            15,
            4,
            57,
            36,
            20,
            29,
            73,
            12,
            109,
            100,
            106,
            82,
            72,
            115,
            97,
            36,
            123,
            70,
            33,
            58,
            23,
            25,
            108,
            75,
            70,
            66,
            88,
            27,
            101,
            11
        };
    }

    private static byte[] m866() {
        return new byte[]{
            -27,
            -25,
            104,
            56,
            61,
            22,
            9,
            14,
            54,
            36,
            18,
            25,
            75,
            13,
            107,
            98,
            96,
            93,
            72,
            117,
            101,
            38,
            122,
            64,
            39,
            48,
            24,
            25,
            106,
            79,
            68,
            67,
            94,
            29,
            111,
            4
        };
    }

    private static byte[] m867() {
        return new byte[]{-32, -28, 109, 124};
    }

    private static byte[] m868() {
        return new byte[]{-32, -28, 109, 124, 60, 64, 0, 36, 57, 51, 23, 7, 73, 8, 109, 82, 97, 79};
    }

    private static byte[] m869() {
        return new byte[]{
            -32,
            -28,
            109,
            29,
            60,
            21,
            0,
            4,
            57,
            36,
            23,
            26,
            73,
            12,
            109,
            2,
            97,
            121,
            74,
            118,
            96,
            46,
            124,
            78,
            32,
            3,
            25,
            91,
            104,
            115,
            70,
            66,
            95,
            17,
            96,
            24,
            71,
            127,
            68,
            47,
            60,
            99,
            127,
            42,
            94,
            29,
            108,
            121,
            26,
            6,
            89,
            73,
            98,
            46,
            114,
            73,
            92,
            123,
            116,
            32,
            102,
            3,
            32,
            14,
            62,
            43,
            22,
            7,
            64,
            29
        };
    }

    private static byte[] m870() {
        return new byte[]{-24, -30, 108, 56, 62, 12, 11, 22, 60, 63, 23, 30, 77, 6};
    }

    private static byte[] m871() {
        return new byte[]{-26, -29, 110, 120};
    }

    private static byte[] m872() {
        return new byte[]{-26, -29, 110, 120, 59, 67, 12, 33, 59, 48, 22, 2, 74, 15, 107, 85, 111, 72};
    }

    private static byte[] m873() {
        return new byte[]{
            -26,
            -29,
            110,
            31,
            59,
            13,
            12,
            19,
            59,
            49,
            22,
            28,
            74,
            3,
            107,
            5,
            111,
            89,
            75,
            104,
            99,
            33,
            124,
            69,
            34,
            25,
            21,
            95,
            110,
            82,
            69,
            79,
            94,
            17,
            96,
            20,
            72,
            120,
            64,
            63,
            60,
            33,
            122,
            43
        };
    }

    private static byte[] m874() {
        return new byte[]{-23, -28, 107, 62, 62, 4, 14, 28, 55, 49, 17, 29, 76, 11};
    }

    private static byte[] m875() {
        return new byte[]{-32, -21, 110, 53, 60, 5, 13, 21, 59, 52, 23, 22, 74, 10};
    }

    private static byte[] m876() {
        return new byte[]{
            -32,
            -26,
            109,
            57,
            56,
            13,
            14,
            83,
            62,
            57,
            23,
            25,
            73,
            14,
            105,
            67,
            111,
            83,
            77,
            115,
            96,
            99,
            124,
            70,
            36,
            29,
            23,
            26,
            111,
            67,
            70,
            81
        };
    }

    private static byte[] m877() {
        return new byte[]{-32, -28, 106, 63, 51, 14, 12, 2, 57, 53, 23, 23, 78, 8, 98, 64};
    }

    private static byte[] m878() {
        return new byte[]{-28, -30, 109, 123};
    }

    private static byte[] m879() {
        return new byte[]{-28, -30, 109, 123, 58, 65, 1, 46, 57, 50, 23, 1, 73, 14, 105, 88, 96, 74};
    }

    private static byte[] m880() {
        return new byte[]{
            -28,
            -30,
            109,
            29,
            58,
            8,
            1,
            14,
            57,
            48,
            23,
            17,
            73,
            11,
            105,
            77,
            96,
            30,
            73,
            122,
            96,
            49,
            125,
            76,
            47,
            12,
            23,
            9,
            111,
            4,
            70,
            85,
            92,
            30,
            111,
            21,
            74,
            119,
            67,
            57,
            61,
            34,
            119,
            37,
            94,
            9
        };
    }

    private static byte[] m881() {
        return new byte[]{-29, -30, 108, 59, 60, 3, 10, 2, 57, 51, 20, 17, 72, 12, 109, 77};
    }

    private static byte[] m882() {
        return new byte[]{-28, -21, 101, 62, 51, 9, 8, 6, 59, 48, 30, 25, 74, 2, 104, 68};
    }

    private static byte[] m883() {
        return new byte[]{
            -32,
            -30,
            104,
            54,
            50,
            9,
            8,
            83,
            63,
            53,
            23,
            26,
            76,
            19,
            99,
            68,
            105,
            93,
            76,
            119,
            96,
            34,
            121,
            12,
            46,
            10,
            17,
            9,
            110,
            69,
            70,
            79,
            90,
            10
        };
    }

    private static int m884(int par0, int par1) {
        return par1 ^ par0;
    }
}
