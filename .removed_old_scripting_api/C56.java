package dev.tenacity;


import dev.tenacity.utils.client.addons.api.ScriptModule;
import dev.tenacity.module.settings.Setting;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import dev.tenacity.module.settings.impl.StringSetting;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.script.ScriptEngine;
import javax.script.ScriptException;
import javax.script.SimpleBindings;
import jdk.nashorn.api.scripting.JSObject;
import jdk.nashorn.api.scripting.NashornScriptEngineFactory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiScreen;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C56 implements C389 {
    private final ArrayList<Setting> f325;
    private String f326;
    private String f327;
    private String f328;
    private final File f329;
    private final HashMap<String, JSObject> f330;
    private ScriptModule f331;
    private boolean f332;
    private boolean f333;
    private static int f334;
    private transient int f335;
    private static String[] f336 = new String[19];

    public C56(File par0) throws ScriptException {
        int var116 = 497737753 ^ 561277029;
        C56 var2 = this;
        var2./* $VF: Unable to resugar constructor */<init>();
        var116 = 1293859871 ^ var116;
        var116 = 696291150 ^ 1780698010 ^ Integer.parseInt("845410487");
        this.f335 = 520322741 ^ f334;
        var116 = 1654835194 ^ var116;
        var116 = 157809619 ^ var116;
        C56 var10 = this;
        ArrayList var3 = new ArrayList();
        var10.f325 = var3;
        var116 = 136024407 ^ var116;
        C56 var11 = this;
        HashMap var64 = new HashMap();
        var11.f330 = var64;
        var116 = 654146412 ^ var116;
        C56 var12 = this;
        boolean var65 = false;
        var12.f332 = var65;
        var116 = 1098698882 ^ var116;
        C56 var13 = this;
        boolean var66 = true;
        var13.f333 = var66;
        var116 = 106474551 ^ var116;
        C56 var14 = this;
        File var67 = par0;
        var14.f329 = var67;
        var116 = 19521938 ^ var116;
        NashornScriptEngineFactory var15 = new NashornScriptEngineFactory();
        NashornScriptEngineFactory var6 = var15;
        var116 = 885244018 ^ var116;
        NashornScriptEngineFactory var16 = var6;
        C268 var68 = new C268();
        ScriptEngine var17 = var16.getScriptEngine(var68);
        ScriptEngine var7 = var17;
        var116 = 1576080419 ^ var116;
        SimpleBindings var18 = new SimpleBindings();
        SimpleBindings var8 = var18;
        var116 = 664501382 ^ var116;
        SimpleBindings var19 = var8;
        String var69 = "notification";
        C354 var89 = new C354();
        Object var20 = var19.put(var69, var89);
        var116 = 815818387 ^ var116;
        SimpleBindings var21 = var8;
        String var70 = "client";
        C68 var90 = new C68();
        Object var22 = var21.put(var70, var90);
        var116 = 492724272 ^ var116;
        SimpleBindings var23 = var8;
        String var71 = "player";
        C378 var91 = new C378();
        Object var24 = var23.put(var71, var91);
        var116 = 338547413 ^ var116;
        SimpleBindings var25 = var8;
        String var72 = "packet";
        C175 var92 = new C175();
        Object var26 = var25.put(var72, var92);
        var116 = 2035063968 ^ var116;
        SimpleBindings var27 = var8;
        String var73 = "render";
        C206 var93 = new C206();
        Object var28 = var27.put(var73, var93);
        var116 = 226818587 ^ var116;
        SimpleBindings var29 = var8;
        String var74 = "world";
        C104 var94 = new C104();
        Object var30 = var29.put(var74, var94);
        var116 = 781500489 ^ var116;
        SimpleBindings var31 = var8;
        String var75 = "user";
        C189 var95 = new C189();
        Object var32 = var31.put(var75, var95);
        var116 = 712434626 ^ var116;
        SimpleBindings var33 = var8;
        String var76 = "font";
        C207 var96 = new C207();
        Object var34 = var33.put(var76, var96);
        var116 = 872744176 ^ var116;
        SimpleBindings var35 = var8;
        String var77 = "potion";
        C112 var97 = new C112();
        Object var36 = var35.put(var77, var97);
        var116 = 803754175 ^ var116;
        SimpleBindings var37 = var8;
        String var78 = "initScript";
        C56 var4 = this;
        Object var5 = null;
        C56.InitializeScript var98 = var4.new InitializeScript(var4, (<unrepresentable>)var5);
        Object var38 = var37.put(var78, var98);
        var116 = 532634356 ^ var116;
        SimpleBindings var39 = var8;
        String var79 = "color";
        Object var110 = null;
        C56.ColorConstructor var99 = new C56.ColorConstructor((<unrepresentable>)var110);
        Object var40 = var39.put(var79, var99);
        var116 = 458675070 ^ var116;
        SimpleBindings var41 = var8;
        String var80 = "facing";
        C270 var100 = new C270();
        Object var42 = var41.put(var80, var100);
        var116 = 1853930440 ^ var116;
        SimpleBindings var43 = var8;
        String var81 = "action";
        C237 var101 = new C237();
        Object var44 = var43.put(var81, var101);
        var116 = 2050805538 ^ var116;
        SimpleBindings var45 = var8;
        String var82 = "stats";
        C382 var102 = new C382();
        Object var46 = var45.put(var82, var102);
        var116 = 1838459967 ^ var116;
        SimpleBindings var47 = var8;
        String var83 = "createDrag";
        C56 var111 = this;
        Object var113 = null;
        C56.CreateDrag var103 = var111.new CreateDrag(var111, (<unrepresentable>)var113);
        Object var48 = var47.put(var83, var103);
        var116 = 89215003 ^ var116;
        ScriptEngine var49 = var7;
        SimpleBindings var84 = var8;
        short var104 = 200;
        var49.setBindings(var84, var104);
        var116 = 714144413 ^ var116;
        File var50 = par0;
        String var51 = C413.readFile(var50);
        String var9 = var51;
        var116 = 823540946 ^ var116;
        ScriptEngine var52 = var7;
        String var85 = var9;
        Object var53 = var52.eval(var85);
        var116 = 978239885 ^ var116;
        C56 var54 = this;
        String var55 = var54.f326;
        if (var55 != null) {
            var116 = 170076627 ^ var116;
            C56 var56 = this;
            String var57 = var56.f327;
            if (var57 != null) {
                var116 = 200284170 ^ var116;
                C56 var58 = this;
                String var59 = var58.f328;
                if (var59 != null) {
                    var116 = 1975642961 ^ var116;
                    C56 var60 = this;
                    C56 var86 = this;
                    String var87 = var86.f326;
                    C56 var105 = this;
                    String var106 = var105.f328;
                    C56 var108 = this;
                    String var109 = var108.f327;
                    File var112 = par0;
                    var60.m210(var87, var106, var109, var112);
                    var116 = 607907537 ^ var116;
                    ScriptEngine var61 = var7;
                    String var88 = var9;
                    Object var62 = var61.eval(var88);
                    var116 = 139116772 ^ var116;
                    return;
                }

                var116 = 1210969891 ^ var116;
            } else {
                var116 = m248(var116, 1138620201);
            }
        } else {
            var116 = m248(var116, 1241439994);
        }

        String var107 = "Script is missing name, author, or description";
        ScriptException var63 = new ScriptException(var107);
        throw var63;
    }

    public void overrideReload() {
        int var8 = 1278701051 ^ 1988214521 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -998887968) {
            var8 = 189418365 ^ var8;
            C56 var1 = this;
            byte var2 = (byte)(331648705 ^ var8);
            var1.f333 = (boolean)var2;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1641777656) {
                var8 = 915836253 ^ var8;
                C56 var3 = this;
                ScriptModule var4 = var3.f331;
                byte var5 = (byte)(626131868 ^ var8);
                var4.setReloadable((boolean)var5);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 714087649) {
                    var8 = 46642868 ^ var8;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 714087649) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (998670042 ^ var8));

                    int var14 = 525130773 ^ var8;
                    throw new IllegalAccessException("double");
                }
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 1018014017) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1080499869 ^ var8)) {
                        int var12 = 901773502 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1641777656
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (371170946 ^ var8)) {
                            var12 = 799506275 ^ var8;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -998887968) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (1487344071 ^ var8));

            int var10000 = 1922181877 ^ var8;
            throw new RuntimeException("double");
        }
    }

    private void m210(String par0, String par1, String par2, File par3) {
        int var21 = 424116164 ^ 813708913 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1610283096) {
            var21 = 1323840370 ^ var21;
            C56 var5 = this;
            String var7 = par0;
            String var8 = par1;
            C56 var9 = this;
            HashMap var18 = var9.f330;
            String var10 = par2;
            File var11 = par3;
            ScriptModule var6 = new ScriptModule(var7, var8, var18, var10, var11);
            var5.f331 = var6;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 683369418) {
                var21 ^= 1310670852;
                C56 var12 = this;
                ArrayList var13 = var12.f325;
                C56 var15 = this;
                Consumer var16 = par0x -> {
                    int var10x = 201018790 ^ 1466154992 ^ 574101182;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == -184080573) {
                        var10x = 1448053829 ^ var10x;
                        C56 var2 = this;
                        ScriptModule var6x = var2.f331;
                        byte var3 = (byte)(686778540 ^ var10x);
                        Setting[] var7x = new Setting[var3];
                        byte var4 = (byte)(686778541 ^ var10x);
                        Setting var5x = par0x;
                        var7x[var4] = var5x;
                        var6x.addSettings(var7x);
                    } else {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) != 1199261033) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == (1431489937 ^ var10x)) {
                                int var10000x = 1188579076 ^ var10x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == -184080573
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == (251028146 ^ var10x)) {
                                    var10000x = 276066800 ^ var10x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                };
                var13.forEach(var16);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1480680424) {
                    var21 ^= 935471659;
                    C56 var14 = this;
                    byte var17 = (byte)(1019872855 ^ var21);
                    var14.f332 = (boolean)var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -430951759) {
                        var21 = 964715921 ^ var21;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1480680424) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1191942851 ^ var21)) {
                    int var24 = 1920872607 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -430951759
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (767500296 ^ var21)) {
                        var24 = 1825625812 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 683369418
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (387425508 ^ var21)) {
                            var24 = 218687579 ^ var21;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1610283096) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1823452899 ^ var21));

            int var10000 = 1680204093 ^ var21;
            throw new RuntimeException("double");
        }
    }

    public BooleanSetting booleanSetting(String par0, boolean par1) {
        int var32;
        label71: {
            var32 = 870741271 ^ 1692628455 ^ 574101182;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1444367757) {
                var32 = 937388077 ^ var32;
                C56 var3 = this;
                byte var7 = var3.f332;
                if (var7 != (1122139747 ^ var32)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 387183386) {
                        break label71;
                    }

                    var32 = 44972466 ^ var32;
                    C56 var13 = this;
                    ScriptModule var14 = var13.f331;
                    CopyOnWriteArrayList var15 = var14.getSettingsList();
                    Stream var16 = var15.stream();
                    Predicate var24 = par0x -> {
                        int var5x = 79399385 ^ 1568440765 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 669188987) {
                            var5x = 902072681 ^ var5x;
                            Setting var1 = par0x;
                            return var1 instanceof BooleanSetting;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 669188987) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1621231810 ^ var5x)) {
                                int var10000x = 1411847614 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1983428558
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1265520637 ^ var5x)) {
                                    var10000x = 976677284 ^ var5x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    Stream var17 = var16.filter(var24);
                    Function var25 = par0x -> {
                        int var5x = 1359142678 ^ 167154366 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 779693339) {
                            var5x = 1702699600 ^ var5x;
                            Setting var1 = par0x;
                            return (BooleanSetting)var1;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 779693339) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1878950707 ^ var5x)) {
                                int var10000x = 5687926 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 93339544
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1016248363 ^ var5x)) {
                                    var10000x = 404814892 ^ var5x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    Stream var18 = var17.map(var25);
                    String var26 = par0;
                    Predicate var27 = par1x -> {
                        int var8x = 1898401298 ^ 1378863608 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -241205496) {
                            var8x = 885164232 ^ var8x;
                            BooleanSetting var2 = par1x;
                            String var4x = var2.name;
                            String var3x = var26;
                            return var4x.equals(var3x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != -241205496) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (634488747 ^ var8x)) {
                                int var10000x = 265365387 ^ var8x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1468741961
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1399156595 ^ var8x)) {
                                    var10000x = 268539907 ^ var8x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 39992970) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 39992970) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != (1353151967 ^ var32));

                        int var10000 = 427031814 ^ var32;
                        throw new RuntimeException("double");
                    }

                    var32 = 1824186920 ^ var32;
                    Stream var19 = var18.filter(var27);
                    Optional var20 = var19.findFirst();
                    Object var28 = null;
                    Object var21 = var20.orElse(var28);
                    BooleanSetting var22 = (BooleanSetting)var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1739927497) {
                        var32 = 1448558439 ^ var32;
                        return var22;
                    }
                } else {
                    var32 = 87646008 ^ var32;
                    String var4 = par0;
                    boolean var5 = par1;
                    BooleanSetting var8 = new BooleanSetting(var4, var5);
                    BooleanSetting var6 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1054411482) {
                        var32 = 276659142 ^ var32;
                        C56 var9 = this;
                        ArrayList var10 = var9.f325;
                        BooleanSetting var23 = var6;
                        boolean var11 = var10.add(var23);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1120742166) {
                            var32 = 1501375490 ^ var32;
                            return var6;
                        }
                        break label71;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != -1444367757) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1788194274 ^ var32)) {
                    int var36 = 384266423 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1994110200
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1519573550 ^ var32)) {
                        var36 = 1712505299 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1054411482
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (437951643 ^ var32)) {
                            var36 = 781545124 ^ var32;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1739927497
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (170139724 ^ var32)) {
                                var36 = 353755997 ^ var32;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 387183386) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (990452013 ^ var32)) {
                int var40 = 1064677898 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1120742166
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (496468532 ^ var32)) {
                    var40 = 2101403632 ^ var32;
                    throw new IOException("double");
                }
            }
        }
    }

    public ModeSetting modeSetting(String par0, String par1, String... par2) {
        int var33 = 438618445 ^ 1591164693 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 912197427) {
            label72: {
                var33 = 853647119 ^ var33;
                C56 var4 = this;
                byte var9 = var4.f332;
                if (var9 != (1412071401 ^ var33)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1588330678) {
                        break label72;
                    }

                    var33 = 836940890 ^ var33;
                    C56 var15 = this;
                    ScriptModule var16 = var15.f331;
                    CopyOnWriteArrayList var17 = var16.getSettingsList();
                    Stream var18 = var17.stream();
                    Predicate var26 = par0x -> {
                        int var5x = 1040971842 ^ 1769309993 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 1378401027) {
                            var5x = 1569108600 ^ var5x;
                            Setting var1 = par0x;
                            return var1 instanceof ModeSetting;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 1378401027) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (63818303 ^ var5x)) {
                                int var10000x = 476643225 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1105385279
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1818872037 ^ var5x)) {
                                    var10000x = 1162211762 ^ var5x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    Stream var19 = var18.filter(var26);
                    Function var27 = par0x -> {
                        int var5x = 2035551915 ^ 1470270928 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1636869248) {
                            var5x = 669124366 ^ var5x;
                            Setting var1 = par0x;
                            return (ModeSetting)var1;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -1636869248) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1923206299 ^ var5x)) {
                                int var10000x = 1077522724 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1585486863
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1875778302 ^ var5x)) {
                                    var10000x = 430222637 ^ var5x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    Stream var20 = var19.map(var27);
                    String var28 = par0;
                    Predicate var29 = par1x -> {
                        int var8x = 283117035 ^ 1528824725 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -1210354773) {
                            var8x = 1560109555 ^ var8x;
                            ModeSetting var2 = par1x;
                            String var4x = var2.name;
                            String var3 = var28;
                            return var4x.equals(var3);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != -1210354773) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (109917687 ^ var8x)) {
                                int var10000x = 304013228 ^ var8x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1345354801
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (758833452 ^ var8x)) {
                                    var10000x = 1652994551 ^ var8x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 776363419) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 776363419) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (116678895 ^ var33)) {
                                int var39 = 69494873 ^ var33;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -196678893
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (434097542 ^ var33)) {
                                    var39 = 2014925180 ^ var33;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    var33 = 582318700 ^ var33;
                    Stream var21 = var20.filter(var29);
                    Optional var22 = var21.findFirst();
                    Object var30 = null;
                    Object var23 = var22.orElse(var30);
                    ModeSetting var24 = (ModeSetting)var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1005424378) {
                        var33 = 2117919430 ^ var33;
                        return var24;
                    }
                } else {
                    var33 = m248(var33, 1142418643);
                    String var5 = par0;
                    String var6 = par1;
                    String[] var7 = par2;
                    ModeSetting var10 = new ModeSetting(var5, var6, var7);
                    ModeSetting var8 = var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2115200560) {
                        var33 = 2021911492 ^ var33;
                        C56 var11 = this;
                        ArrayList var12 = var11.f325;
                        ModeSetting var25 = var8;
                        boolean var13 = var12.add(var25);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1173604339) {
                            var33 = 372680092 ^ var33;
                            return var8;
                        }
                        break label72;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -905275191) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1712081758 ^ var33)) {
                        int var41 = 1782580997 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 1005424378
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1891941702 ^ var33)) {
                            var41 = 1474989939 ^ var33;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -2115200560
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (313759054 ^ var33)) {
                                var41 = 14094487 ^ var33;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 1173604339) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (612028044 ^ var33)) {
                    int var44 = 483260692 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1588330678
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1672573428 ^ var33)) {
                        var44 = 1304110842 ^ var33;
                        throw new RuntimeException();
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != 912197427) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (367556259 ^ var33));

            int var10000 = 1785547644 ^ var33;
            throw new RuntimeException("double");
        }
    }

    public NumberSetting numberSetting(String par0, float par1, float par2, float par3, float par4) {
        int var44 = 2039176137 ^ 1433091652 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1992530328) {
            var44 = 2000127736 ^ var44;
            C56 var6 = this;
            byte var14 = var6.f332;
            if (var14 != (2045769163 ^ var44)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -813715877) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -813715877) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != (705092938 ^ var44));

                    int var10000 = 1710381412 ^ var44;
                    throw new IllegalAccessException("double");
                }

                var44 = 2139035632 ^ var44;
                C56 var15 = this;
                ScriptModule var16 = var15.f331;
                CopyOnWriteArrayList var17 = var16.getSettingsList();
                Stream var18 = var17.stream();
                Predicate var7 = par0x -> {
                    int var5 = 1030662605 ^ 1145874028 ^ 1027303435;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 550190418) {
                        var5 = 384367888 ^ var5;
                        Setting var1 = par0x;
                        return var1 instanceof NumberSetting;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 550190418) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (672474299 ^ var5)) {
                            int var10000x = 1747815596 ^ var5;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1752377902
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (613852581 ^ var5)) {
                                var10000x = 1838989857 ^ var5;
                                throw new RuntimeException();
                            }
                        }
                    }
                };
                Stream var19 = var18.filter(var7);
                Function var30 = par0x -> {
                    int var5 = 2053552367 ^ 635793657 ^ 1027303435;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 365232363) {
                        var5 = 1373493408 ^ var5;
                        Setting var1 = par0x;
                        return (NumberSetting)var1;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 365232363) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (574279577 ^ var5)) {
                            int var10000x = 1649706824 ^ var5;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1691630103
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (402351221 ^ var5)) {
                                var10000x = 930491664 ^ var5;
                                throw new IOException();
                            }
                        }
                    }
                };
                Stream var20 = var19.map(var30);
                String var31 = par0;
                Predicate var32 = par1x -> {
                    int var8x = 761318674 ^ 2076258148 ^ 1027303435;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1557418987) {
                        var8x = 101670578 ^ var8x;
                        NumberSetting var2 = par1x;
                        String var4 = var2.name;
                        String var3 = var31;
                        return var4.equals(var3);
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != 1557418987) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1325420141 ^ var8x)) {
                            int var10000x = 1066627120 ^ var8x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1823385211
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (723067175 ^ var8x)) {
                                var10000x = 2091064616 ^ var8x;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                };
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 881267160) {
                    var44 ^= 250788751;
                    Stream var21 = var20.filter(var32);
                    Optional var22 = var21.findFirst();
                    Object var33 = null;
                    Object var23 = var22.orElse(var33);
                    NumberSetting var24 = (NumberSetting)var23;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1125305760) {
                        var44 = 1111112843 ^ var44;
                        return var24;
                    }
                }
            } else {
                var44 = m248(var44, 705376647);
                String var8 = par0;
                float var9 = par1;
                double var35 = var9;
                float var10 = par3;
                double var37 = var10;
                float var11 = par2;
                double var39 = var11;
                float var12 = par4;
                double var41 = var12;
                NumberSetting var25 = new NumberSetting(var8, var35, var37, var39, var41);
                NumberSetting var13 = var25;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -1624890782) {
                    var44 ^= 728302877;
                    C56 var26 = this;
                    ArrayList var27 = var26.f325;
                    NumberSetting var34 = var13;
                    boolean var28 = var27.add(var34);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -999421301) {
                        var44 = 870616375 ^ var44;
                        return var13;
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) != -1624890782) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1379914714 ^ var44)) {
                int var48 = 2035141907 ^ var44;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 881267160
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1522002480 ^ var44)) {
                    var48 = 1029593512 ^ var44;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1125305760
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1584078545 ^ var44)) {
                        var48 = 722782775 ^ var44;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == -999421301
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (873009505 ^ var44)) {
                            var48 = 1109829172 ^ var44;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1992530328
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (1655657892 ^ var44)) {
                                var48 = 82373910 ^ var44;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == 1388521978
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var44) == (640200760 ^ var44)) {
                                    var48 = 222652262 ^ var44;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public ColorSetting colorSetting(String par0, Color par1) {
        int var32;
        label71: {
            var32 = 1606459944 ^ 841518004 ^ 574101182;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 2122447122) {
                var32 ^= 1001233455;
                C56 var3 = this;
                byte var8 = var3.f332;
                if (var8 == (1954390797 ^ var32)) {
                    var32 = m248(var32, 1631317736);
                    String var5 = par0;
                    Color var6 = par1;
                    ColorSetting var19 = new ColorSetting(var5, var6);
                    ColorSetting var7 = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1439535320) {
                        var32 = 535798552 ^ var32;
                        C56 var20 = this;
                        ArrayList var21 = var20.f325;
                        ColorSetting var28 = var7;
                        boolean var22 = var21.add(var28);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1431271400) {
                            var32 = 1624448015 ^ var32;
                            return var7;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 26247960) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (632473917 ^ var32)) {
                                int var40 = 1882909474 ^ var32;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1431271400
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1942652027 ^ var32)) {
                                    var40 = 1775620826 ^ var32;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                    break label71;
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1544742805) {
                    var32 ^= 1347589358;
                    C56 var9 = this;
                    ScriptModule var10 = var9.f331;
                    CopyOnWriteArrayList var11 = var10.getSettingsList();
                    Stream var12 = var11.stream();
                    Predicate var4 = par0x -> {
                        int var5x = 1009905936 ^ 443488243 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -617842880) {
                            var5x = 1525666096 ^ var5x;
                            Setting var1 = par0x;
                            return var1 instanceof ColorSetting;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -617842880) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (474355778 ^ var5x)) {
                                int var10000x = 1472299792 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 206765762
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1034479485 ^ var5x)) {
                                    var10000x = 2033945390 ^ var5x;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    };
                    Stream var13 = var12.filter(var4);
                    Function var24 = par0x -> {
                        int var5x = 974741031 ^ 1344637260 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1203897598) {
                            var5x = 1167885757 ^ var5x;
                            Setting var1 = par0x;
                            return (ColorSetting)var1;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -1203897598) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (515241291 ^ var5x)) {
                                int var10000x = 133441421 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1797663000
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1082556463 ^ var5x)) {
                                    var10000x = 1015413285 ^ var5x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    Stream var14 = var13.map(var24);
                    String var25 = par0;
                    Predicate var26 = par1x -> {
                        int var8x = 218500046 ^ 1232891820 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -905419957) {
                            var8x = 1196114516 ^ var8x;
                            ColorSetting var2 = par1x;
                            String var4x = var2.name;
                            String var3x = var25;
                            return var4x.equals(var3x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != -263032343) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (356474252 ^ var8x)) {
                                int var10000x = 455022512 ^ var8x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -905419957
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (538659388 ^ var8x)) {
                                    var10000x = 103271644 ^ var8x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 561626905) {
                        var32 = 1214929190 ^ var32;
                        Stream var15 = var14.filter(var26);
                        Optional var16 = var15.findFirst();
                        Object var27 = null;
                        Object var17 = var16.orElse(var27);
                        ColorSetting var18 = (ColorSetting)var17;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 1647015467) {
                            var32 = 1819770534 ^ var32;
                            return var18;
                        }
                        break label71;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 2122447122) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1339727692 ^ var32)) {
                    int var10000 = 139532815 ^ var32;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == 561626905
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (42714046 ^ var32)) {
                        var10000 = 1482761715 ^ var32;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1544742805
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (2098844242 ^ var32)) {
                            var10000 = 336526144 ^ var32;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) != 1647015467) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (1718958423 ^ var32)) {
                int var38 = 323727461 ^ var32;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == -1439535320
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var32) == (108426097 ^ var32)) {
                    var38 = 742674435 ^ var32;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public StringSetting stringSetting(String par0, String par1) {
        int var33;
        label70: {
            var33 = 1741836335 ^ 633641652 ^ 574101182;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 24568107) {
                var33 = 993816262 ^ var33;
                C56 var3 = this;
                byte var8 = var3.f332;
                if (var8 != (1527952099 ^ var33)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -661285094) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -661285094) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != (819123791 ^ var33));

                        int var10000 = 2052521959 ^ var33;
                        throw new IOException("double");
                    }

                    var33 = 98053577 ^ var33;
                    C56 var9 = this;
                    ScriptModule var10 = var9.f331;
                    CopyOnWriteArrayList var11 = var10.getSettingsList();
                    Stream var12 = var11.stream();
                    Predicate var4 = par0x -> {
                        int var5x = 1155881236 ^ 1785458147 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1649481760) {
                            var5x = 1879138686 ^ var5x;
                            Setting var1 = par0x;
                            return var1 instanceof StringSetting;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -1649481760) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (2027516288 ^ var5x)) {
                                int var10000x = 447981930 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 497413139
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1860779379 ^ var5x)) {
                                    var10000x = 1951184689 ^ var5x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    Stream var13 = var12.filter(var4);
                    Function var24 = par0x -> {
                        int var5x = 474060054 ^ 518628826 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -56965575) {
                            var5x = 1828775959 ^ var5x;
                            Setting var1 = par0x;
                            return (StringSetting)var1;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -1801615742) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (641109003 ^ var5x)) {
                                int var10000x = 1493212145 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -56965575
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (196203445 ^ var5x)) {
                                    var10000x = 585582809 ^ var5x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    Stream var14 = var13.map(var24);
                    String var25 = par0;
                    Predicate var26 = par1x -> {
                        int var8x = 1486412318 ^ 241580396 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1579965387) {
                            var8x = 1818953985 ^ var8x;
                            StringSetting var2 = par1x;
                            String var4x = var2.name;
                            String var3x = var25;
                            return var4x.equals(var3x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != 1579965387) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1708023751 ^ var8x)) {
                                int var10000x = 1151699086 ^ var8x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == 1031017408
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1046771138 ^ var8x)) {
                                    var10000x = 975282518 ^ var8x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -162203310) {
                        break label70;
                    }

                    var33 = 730237877 ^ var33;
                    Stream var15 = var14.filter(var26);
                    Optional var16 = var15.findFirst();
                    Object var27 = null;
                    Object var17 = var16.orElse(var27);
                    StringSetting var18 = (StringSetting)var17;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1436506885) {
                        var33 = 1388295539 ^ var33;
                        return var18;
                    }
                } else {
                    var33 = m248(var33, 572865403);
                    String var5 = par0;
                    String var6 = par1;
                    StringSetting var19 = new StringSetting(var5, var6);
                    StringSetting var7 = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -910406461) {
                        var33 = 1213109284 ^ var33;
                        C56 var20 = this;
                        ArrayList var21 = var20.f325;
                        StringSetting var28 = var7;
                        boolean var22 = var21.add(var28);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1949766175) {
                            var33 = 1788118129 ^ var33;
                            return var7;
                        }
                        break label70;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -910406461) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (2110440080 ^ var33)) {
                    int var36 = 529946742 ^ var33;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == 24568107
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1121281828 ^ var33)) {
                        var36 = 1304207556 ^ var33;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -1436506885
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (202525139 ^ var33)) {
                            var36 = 1911622338 ^ var33;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) != -1949766175) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (207894673 ^ var33)) {
                int var39 = 158005086 ^ var33;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == -162203310
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var33) == (1701592792 ^ var33)) {
                    var39 = 1867672900 ^ var33;
                    throw new IOException("double");
                }
            }
        }
    }

    public MultipleBoolSetting multiBoolSetting(String par0, String... par1) {
        int var31;
        label81: {
            var31 = 2103816208 ^ 1417750703 ^ 574101182;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1592029192) {
                var31 ^= 810281120;
                C56 var3 = this;
                byte var7 = var3.f332;
                if (var7 != (999777953 ^ var31)) {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -591710967) {
                        break label81;
                    }

                    var31 = 478920037 ^ var31;
                    C56 var13 = this;
                    ScriptModule var14 = var13.f331;
                    CopyOnWriteArrayList var15 = var14.getSettingsList();
                    Stream var16 = var15.stream();
                    Predicate var24 = par0x -> {
                        int var5x = 420842714 ^ 222450760 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 1264944329) {
                            var5x = 764934476 ^ var5x;
                            Setting var1 = par0x;
                            return var1 instanceof MultipleBoolSetting;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 1264944329) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (2128912958 ^ var5x)) {
                                int var10000x = 324663512 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 668618408
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1502334859 ^ var5x)) {
                                    var10000x = 1219244494 ^ var5x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    Stream var17 = var16.filter(var24);
                    Function var25 = par0x -> {
                        int var5x = 1727690947 ^ 1861946582 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1445928719) {
                            var5x = 1660213212 ^ var5x;
                            Setting var1 = par0x;
                            return (MultipleBoolSetting)var1;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != -1099538926) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1973790695 ^ var5x)) {
                                int var10000x = 646031899 ^ var5x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1445928719
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1168930969 ^ var5x)) {
                                    var10000x = 1823234378 ^ var5x;
                                    throw new IOException();
                                }
                            }
                        }
                    };
                    Stream var18 = var17.map(var25);
                    String var26 = par0;
                    Predicate var27 = par1x -> {
                        int var8x = 1027616527 ^ 1513657330 ^ 1027303435;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -769742926) {
                            var8x = 2033412213 ^ var8x;
                            MultipleBoolSetting var2 = par1x;
                            String var4x = var2.name;
                            String var3x = var26;
                            return var4x.equals(var3x);
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) != 461759513) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1830281726 ^ var8x)) {
                                int var10000x = 227925194 ^ var8x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == -769742926
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8x) == (1859358410 ^ var8x)) {
                                    var10000x = 2119503720 ^ var8x;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    };
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 954654241) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 954654241) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (714130101 ^ var31));

                        int var10000 = 762234803 ^ var31;
                        throw new IllegalAccessException("double");
                    }

                    var31 = 1170895794 ^ var31;
                    Stream var19 = var18.filter(var27);
                    Optional var20 = var19.findFirst();
                    Object var28 = null;
                    Object var21 = var20.orElse(var28);
                    MultipleBoolSetting var22 = (MultipleBoolSetting)var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 380978099) {
                        var31 = 1148886330 ^ var31;
                        return var22;
                    }
                } else {
                    label77:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                            case 58027328:
                                var31 ^= 1710714514;
                            case 788593796:
                                break label77;
                            case 1634304724:
                                break;
                            case 1976079041:
                            default:
                                break label81;
                        }
                    }

                    String var4 = par0;
                    String[] var5 = par1;
                    MultipleBoolSetting var8 = new MultipleBoolSetting(var4, var5);
                    MultipleBoolSetting var6 = var8;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -218087014) {
                        var31 ^= 1135095996;
                        C56 var9 = this;
                        ArrayList var10 = var9.f325;
                        MultipleBoolSetting var23 = var6;
                        boolean var11 = var10.add(var23);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -297679752) {
                            var31 = 2008871001 ^ var31;
                            return var6;
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1592029192) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (466090107 ^ var31)) {
                    int var37 = 1447280708 ^ var31;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -297679752
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1426006626 ^ var31)) {
                        var37 = 739676658 ^ var31;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 895593057
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (310542891 ^ var31)) {
                            var37 = 936593809 ^ var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -218087014
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (665745009 ^ var31)) {
                                var37 = 1142147311 ^ var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 380978099
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (683463683 ^ var31)) {
                                    var37 = 448387148 ^ var31;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -591710967) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (526833314 ^ var31)) {
                int var35 = 602879555 ^ var31;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1403406003
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1937968578 ^ var31)) {
                    var35 = 463459398 ^ var31;
                    throw new IOException("double");
                }
            }
        }
    }

    public void onAttack(JSObject par0) {
        int var9 = 815110085 ^ 1366648852 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 516377466) {
            var9 ^= 1158892440;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m231(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 912070584) {
                var9 = 570288624 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 516377466) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1211363661 ^ var9)) {
                int var10000 = 1442131756 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 912070584
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (26528587 ^ var9)) {
                    var10000 = 836028371 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 967989305
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1668333247 ^ var9)) {
                        var10000 = 1661800731 ^ var9;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void onRenderModel(JSObject par0) {
        int var9 = 1236450389 ^ 986237097 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1978461678) {
            var9 ^= 674595926;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m232(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -876662621) {
                var9 = 1088131539 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -876662621) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (583002640 ^ var9)) {
                int var10000 = 1299748523 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -849101255
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1418680336 ^ var9)) {
                    var10000 = 953783494 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1978461678
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (924786229 ^ var9)) {
                        var10000 = 1811951349 ^ var9;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void onRender2D(JSObject par0) {
        int var9 = 924103020 ^ 761471051 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1032045367) {
            var9 = 1932396351 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m233(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1527514418) {
                var9 = 126855378 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1735476130) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (130513322 ^ var9)) {
                        int var12 = 783678417 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1527514418
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1106401296 ^ var9)) {
                            var12 = 1842691772 ^ var9;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1032045367) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1571995218 ^ var9));

            int var10000 = 325720801 ^ var9;
            throw new IOException("double");
        }
    }

    public void onRender3D(JSObject par0) {
        int var9 = 1137734574 ^ 818338800 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1988757758) {
            var9 ^= 1700855114;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m234(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1569579695) {
                var9 = 76249169 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1569579695) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (432195193 ^ var9)) {
                int var10000 = 1738444402 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1988757758
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1248725805 ^ var9)) {
                    var10000 = 1136559819 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2044076071
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (944081774 ^ var9)) {
                        var10000 = 1570668829 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void onMotion(JSObject par0) {
        int var9 = 333290180 ^ 1001641071 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1387446440) {
            var9 ^= 1400111037;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m235(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -919782078) {
                var9 = 2066534896 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1387446440) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (443771450 ^ var9)) {
                int var10000 = 1728246395 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -919782078
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1833666248 ^ var9)) {
                    var10000 = 1821776837 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 273396417
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (503922323 ^ var9)) {
                        var10000 = 655497395 ^ var9;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    public void onTick(JSObject par0) {
        int var9 = 307224485 ^ 1843726726 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -325712662) {
            var9 ^= 664938099;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m236(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -779667597) {
                var9 = 582516156 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -325712662) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2114425908 ^ var9)) {
                int var10000 = 1193765634 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -779667597
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1472741718 ^ var9)) {
                    var10000 = 368932099 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void onMove(JSObject par0) {
        int var9 = 1763852605 ^ 505119250 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1475433334) {
            var9 = 370836331 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m237(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 416987090) {
                var9 = 793865585 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1649531995) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1767595645 ^ var9)) {
                        int var12 = 226108674 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 416987090
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (928240456 ^ var9)) {
                            var12 = 1245436098 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1475433334) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1208175604 ^ var9));

            int var10000 = 226698471 ^ var9;
            throw new IOException("double");
        }
    }

    public void onPacketSend(JSObject par0) {
        int var9 = 1853428020 ^ 416393338 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1534754942) {
            var9 = 407457387 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m238(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1724845274) {
                var9 = 1694130941 ^ var9;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1724845274) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (2103709795 ^ var9));

                int var13 = 357556701 ^ var9;
                throw new IllegalAccessException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1534754942) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1934711434 ^ var9)) {
                    int var10000 = 745150012 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1092361009
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (859094169 ^ var9)) {
                        var10000 = 1767691529 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void onPacketReceive(JSObject par0) {
        int var9 = 152717323 ^ 1207831224 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1726128235) {
            var9 ^= 2063145743;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m239(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1322616816) {
                var9 = 467621946 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1322616816) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1905764416 ^ var9)) {
                int var10000 = 1307822862 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1726128235
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1533142027 ^ var9)) {
                    var10000 = 44780182 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void onShader(JSObject par0) {
        int var9 = 893295903 ^ 1627332981 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1077061981) {
            var9 = 564874864 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m240(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1298717406) {
                var9 = 751922367 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1298717406) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1843233739 ^ var9)) {
                        int var12 = 572220408 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -736345893
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (760901064 ^ var9)) {
                            var12 = 1697780792 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1077061981) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (725787262 ^ var9));

            int var10000 = 965145577 ^ var9;
            throw new IllegalAccessException("double");
        }
    }

    public void onChatReceived(JSObject par0) {
        int var9 = 2045572186 ^ 585759511 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -907489381) {
            var9 ^= 1100328440;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m241(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -985292711) {
                var9 = 194363172 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1712825991) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1919933498 ^ var9)) {
                int var10000 = 405415961 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -907489381
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1392742105 ^ var9)) {
                    var10000 = 1151276443 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -985292711
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (74008772 ^ var9)) {
                        var10000 = 1342766179 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void onPlayerSendMessage(JSObject par0) {
        int var9 = 1922395391 ^ 1078145327 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2022548624) {
            var9 = 2096610188 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m242(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1624213267) {
                var9 = 1030028256 ^ var9;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1947707374) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (100260812 ^ var9)) {
                        int var12 = 260192665 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1624213267
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1326148050 ^ var9)) {
                            var12 = 882946781 ^ var9;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -2022548624) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (125965220 ^ var9));

            int var10000 = 517256429 ^ var9;
            throw new IOException("double");
        }
    }

    public void onWorldLoad(JSObject par0) {
        int var9 = 1242935325 ^ 1480190539 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2136840383) {
            var9 ^= 2050616770;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m243(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1366100306) {
                var9 = 1565933838 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -2136840383) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2112600350 ^ var9)) {
                int var10000 = 1892866986 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1366100306
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (324374858 ^ var9)) {
                    var10000 = 2026068449 ^ var9;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void onSafeWalk(JSObject par0) {
        int var9 = 598657594 ^ 1857283540 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2032781955) {
            var9 ^= 1595818494;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m244(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2116303503) {
                var9 = 1775718756 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -815706542) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (273187151 ^ var9)) {
                int var10000 = 1339440543 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 2032781955
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1234751040 ^ var9)) {
                    var10000 = 1549480524 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -2116303503
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (2117067193 ^ var9)) {
                        var10000 = 188227283 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void onCustomBlockRender(JSObject par0) {
        int var9 = 1611911785 ^ 1598541543 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -346009216) {
            var9 ^= 1120767306;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m245(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -49529902) {
                var9 = 1013006713 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 503722011) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (879994325 ^ var9)) {
                int var10000 = 1604213071 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -49529902
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (45639178 ^ var9)) {
                    var10000 = 257289179 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -346009216
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (215388443 ^ var9)) {
                        var10000 = 1910739920 ^ var9;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    public void onEnable(JSObject par0) {
        int var9 = 463780115 ^ 580915655 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -639241392) {
            var9 ^= 162658555;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m246(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -1804979064) {
                var9 = 1396240218 ^ var9;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1804979064) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (882103903 ^ var9)) {
                int var10000 = 1323527047 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -639241392
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1345363200 ^ var9)) {
                    var10000 = 2129967290 ^ var9;
                    throw new IOException();
                }
            }
        }
    }

    public void onDisable(JSObject par0) {
        int var9 = 2011963816 ^ 153611360 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -409019470) {
            var9 = 1621158103 ^ var9;
            C56 var2 = this;
            HashMap var5 = var2.f330;
            String var3 = qebyphsauk(m247(), m230(), var9);
            JSObject var4 = par0;
            Object var6 = var5.put(var3, var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -493249271) {
                var9 = 1456767746 ^ var9;
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -493249271) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (820214267 ^ var9));

                int var13 = 1312793906 ^ var9;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1413317915) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1490310395 ^ var9)) {
                    int var10000 = 1131296148 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -409019470
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1869841990 ^ var9)) {
                        var10000 = 806980284 ^ var9;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public ArrayList<Setting> getSettings() {
        int var5 = 174829278 ^ 503980012 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1295172511) {
            var5 = 139411010 ^ var5;
            C56 var1 = this;
            return var1.f325;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -256586127) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2090499161 ^ var5)) {
                int var10000 = 2086807976 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1295172511
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1851176321 ^ var5)) {
                    var10000 = 1987557664 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public String getName() {
        int var5 = 522946789 ^ 236902553 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1737869807) {
            var5 = 1277943390 ^ var5;
            C56 var1 = this;
            return var1.f326;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1737869807) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1519417475 ^ var5)) {
                int var10000 = 521322376 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -113982237
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (256140730 ^ var5)) {
                    var10000 = 1642272424 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public String getAuthor() {
        int var5 = 1466953431 ^ 411277462 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1856178171) {
            var5 = 107430103 ^ var5;
            C56 var1 = this;
            return var1.f327;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1856178171) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1766157737 ^ var5)) {
                int var10000 = 514734235 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1570308419
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (745643570 ^ var5)) {
                    var10000 = 1556824161 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public String getDescription() {
        int var5 = 1702487186 ^ 394436891 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2045077062) {
            var5 = 1184483710 ^ var5;
            C56 var1 = this;
            return var1.f328;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2045077062) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1967081752 ^ var5)) {
                int var10000 = 498470581 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1294675384
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1702527510 ^ var5)) {
                    var10000 = 528121718 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public File getFile() {
        int var5 = 1852583802 ^ 272811047 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -524816614) {
            var5 = 1600065852 ^ var5;
            C56 var1 = this;
            return var1.f329;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 441411320) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (821040713 ^ var5)) {
                int var10000 = 908915697 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -524816614
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (433248067 ^ var5)) {
                    var10000 = 1369874170 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public HashMap<String, JSObject> getEventHashMap() {
        int var5 = 1602035817 ^ 2654049 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -345354829) {
            var5 = 1086334844 ^ var5;
            C56 var1 = this;
            return var1.f330;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -345354829) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1837951552 ^ var5)) {
                int var10000 = 384683821 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -311724463
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (537801420 ^ var5)) {
                    var10000 = 1358404924 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public ScriptModule getScriptModule() {
        int var5 = 2066057165 ^ 1595462026 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 808060872) {
            var5 = 1275415733 ^ var5;
            C56 var1 = this;
            return var1.f331;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1342202466) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (407318178 ^ var5)) {
                int var10000 = 838498173 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 808060872
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (857525748 ^ var5)) {
                    var10000 = 574558293 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean isInitializedSettings() {
        int var5 = 1645009192 ^ 1278144208 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1624312368) {
            var5 = 1525547574 ^ var5;
            C56 var1 = this;
            return var1.f332;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1624312368) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1878200796 ^ var5)) {
                int var10000 = 1130511176 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1214178430
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1789762847 ^ var5)) {
                    var10000 = 1033047405 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public boolean isReloadable() {
        int var5 = 687335568 ^ 185412921 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 236361912) {
            var5 = 473384584 ^ var5;
            C56 var1 = this;
            return var1.f333;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -273896200) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2128246624 ^ var5)) {
                int var10000 = 2093486180 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 236361912
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (748731263 ^ var5)) {
                    var10000 = 552004479 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public void setReloadable(boolean par0) {
        int var6 = 548356026 ^ 1882908970 ^ 574101182;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1787952781) {
            var6 = 1227549853 ^ var6;
            C56 var2 = this;
            boolean var3 = par0;
            var2.f333 = var3;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1787952781) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1633409179 ^ var6)) {
                    int var10000 = 536995327 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -600218215
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1650888573 ^ var6)) {
                        var10000 = 1116845404 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f336[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f336[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f336[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f336[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f336[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f336[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f336[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f336[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f336[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f336[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f336[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f336[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f336[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f336[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f336[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f336[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f336[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f336[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f336[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-6271050410096891516L).nextInt();
        f334 = 1878327796 ^ var3;
    }

    public static String qebyphsauk(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m230() {
        return new byte[]{
            116,
            51,
            49,
            79,
            50,
            35,
            102,
            23,
            20,
            114,
            8,
            122,
            109,
            109,
            11,
            116,
            102,
            40,
            115,
            112,
            107,
            8,
            101,
            10,
            31,
            110,
            86,
            83,
            64,
            87,
            75,
            31,
            3,
            37,
            111,
            101,
            20,
            76,
            114,
            85,
            57,
            29,
            92,
            59,
            124,
            82,
            79,
            67,
            87,
            122,
            80,
            66,
            91,
            48,
            35,
            54,
            26,
            1,
            42,
            118,
            26,
            69,
            84,
            124,
            99,
            66,
            115,
            47,
            6,
            46,
            92,
            112,
            96,
            26,
            11,
            104,
            110,
            19,
            120,
            68,
            19,
            97,
            108,
            20,
            32,
            78,
            56,
            107,
            77,
            98,
            97,
            77,
            45,
            118,
            81,
            109,
            7,
            28,
            54,
            60,
            81,
            95
        };
    }

    private static byte[] m231() {
        return new byte[]{-69, -3, 5, 30, 2, 111, 94, 81, 39, 34, 57, 45, 93, 54};
    }

    private static byte[] m232() {
        return new byte[]{
            -72, -4, 2, 10, 11, 118, 86, 65, 38, 38, 58, 47, 94, 40, 50, 9, 86, 127, 65, 36, 89, 93, 86, 81
        };
    }

    private static byte[] m233() {
        return new byte[]{-69, -2, 7, 9, 4, 126, 87, 72, 38, 32, 57, 45, 91, 43};
    }

    private static byte[] m234() {
        return new byte[]{-78, -5, 6, 8, 6, 114, 85, 79, 38, 46, 63, 40, 88, 43, 63, 116, 80, 94};
    }

    private static byte[] m235() {
        return new byte[]{-69, -8, 8, 23, 4, 127, 95, 90, 35, 45, 57, 33, 84, 54};
    }

    private static byte[] m236() {
        return new byte[]{-72, -4, 4, 11, 2, 120, 83, 69, 45, 33};
    }

    private static byte[] m237() {
        return new byte[]{-69, -3, 3, 23, 10, 122, 83, 83, 37, 39};
    }

    private static byte[] m238() {
        return new byte[]{-69, -2, 9, 6, 1, 118, 81, 64, 44, 42, 57, 45, 85, 32, 56, 19, 81, 121, 75, 45, 90, 94};
    }

    private static byte[] m239() {
        return new byte[]{
            -71,
            -5,
            0,
            10,
            6,
            113,
            94,
            69,
            36,
            42,
            63,
            46,
            88,
            45,
            56,
            30,
            87,
            125,
            64,
            36,
            90,
            88,
            81,
            80,
            39,
            41,
            102,
            5
        };
    }

    private static byte[] m240() {
        return new byte[]{-69, -8, 5, 4, 0, 124, 85, 70, 34, 38, 57, 43, 89, 39};
    }

    private static byte[] m241() {
        return new byte[]{-77, -7, 1, 25, 10, 123, 84, 69, 33, 63};
    }

    private static byte[] m242() {
        return new byte[]{
            -69,
            -12,
            0,
            12,
            4,
            124,
            95,
            69,
            45,
            63,
            57,
            39,
            92,
            44,
            61,
            10,
            95,
            126,
            74,
            55,
            90,
            67,
            84,
            88,
            41,
            58,
            111,
            5
        };
    }

    private static byte[] m243() {
        return new byte[]{-69, -2, 5, 12, 7, 124, 82, 86, 34, 44, 57, 44, 89, 21, 62, 43, 82, 122, 69, 38};
    }

    private static byte[] m244() {
        return new byte[]{-78, -4, 8, 14, 2, 113, 94, 73, 34, 47, 56, 52, 95, 60, 56, 32, 94, 117};
    }

    private static byte[] m245() {
        return new byte[]{
            -69,
            -6,
            1,
            24,
            6,
            100,
            87,
            80,
            45,
            62,
            57,
            35,
            93,
            52,
            63,
            4,
            87,
            112,
            74,
            39,
            90,
            93,
            85,
            85,
            43,
            14,
            103,
            2,
            121,
            1,
            122,
            77,
            51,
            116,
            91,
            37
        };
    }

    private static byte[] m246() {
        return new byte[]{-71, -3, 0, 24, 6, 117, 83, 68, 45, 35, 57, 39, 95, 60};
    }

    private static byte[] m247() {
        return new byte[]{-69, -4, 0, 25, 2, 114, 83, 82, 34, 38, 57, 40, 92, 51, 59, 41};
    }

    private static int m248(int par0, int par1) {
        return par1 ^ par0;
    }

    private static class ColorConstructor implements Function<JSObject, Color> {
        private static int f2052;
        private transient int f2053;
        private static String f2054 = ByteBuffer.wrap(m2093()).asCharBuffer().toString();
        private static String[] f2055 = new String[15];

        private ColorConstructor() {
            int var4 = 1784987518 ^ 1215119679;
            C56.ColorConstructor var1 = this;
            var1./* $VF: Unable to resugar constructor */<init>();
            var4 = 730078208 ^ var4;
            var4 = 1898213245 ^ 1148195047 ^ Integer.parseInt("1020894683");
            this.f2053 = 1594359683 ^ f2052;
            var4 = m2094(var4, 150258929);
        }

        public Color apply(JSObject par0) {
            int var8;
            int var9;
            int var10;
            int var11;
            label103: {
                int var47;
                label102: {
                    label101: {
                        var47 = 1239313547 ^ 51162525 ^ 1054005222;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1610565757) {
                            var47 ^= 2129469107;
                            JSObject var2 = par0;
                            String var3 = homzarsfzb(m2087(), var47);
                            byte var12 = var2.hasMember(var3);
                            if (var12 != (183306307 ^ var47)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1466450456) {
                                    var47 = 530565576 ^ var47;
                                    JSObject var39 = par0;
                                    String var43 = homzarsfzb(m2088(), var47);
                                    Object var40 = var39.getMember(var43);
                                    Integer var41 = (Integer)var40;
                                    int var42 = var41;
                                    return new Color(var42);
                                }
                                break label101;
                            }

                            var47 = m2094(var47, 1473532011);
                            JSObject var13 = par0;
                            String var34 = homzarsfzb(m2086(), var47);
                            Object var14 = var13.getMember(var34);
                            Integer var15 = (Integer)var14;
                            int var16 = var15;
                            var8 = var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -372588222) {
                                break label101;
                            }

                            var47 ^= 228365043;
                            JSObject var17 = par0;
                            String var35 = homzarsfzb(m2091(), var47);
                            Object var18 = var17.getMember(var35);
                            Integer var19 = (Integer)var18;
                            int var20 = var19;
                            var9 = var20;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -2060560678) {
                                break label101;
                            }

                            var47 = 1792864915 ^ var47;
                            JSObject var21 = par0;
                            String var36 = homzarsfzb(m2089(), var47);
                            Object var22 = var21.getMember(var36);
                            Integer var23 = (Integer)var22;
                            int var24 = var23;
                            var10 = var24;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -741752255) {
                                break label102;
                            }

                            var47 = 865599577 ^ var47;
                            short var25 = (short)(165755118 ^ var47);
                            var11 = var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1326039176) {
                                break label101;
                            }

                            var47 ^= 1638036733;
                            JSObject var26 = par0;
                            String var37 = homzarsfzb(m2090(), var47);
                            byte var27 = var26.hasMember(var37);
                            if (var27 == (1749241068 ^ var47)) {
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var47)) {
                                        case 89225859:
                                            break;
                                        case 167906634:
                                            var47 = 588747335 ^ var47;
                                        case 540581047:
                                            break label103;
                                        case 826964286:
                                        default:
                                            break label101;
                                    }
                                }
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1109026659) {
                                var47 = 313015854 ^ var47;
                                JSObject var28 = par0;
                                String var38 = homzarsfzb(m2092(), var47);
                                Object var29 = var28.getMember(var38);
                                Integer var30 = (Integer)var29;
                                int var31 = var30;
                                var11 = var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -681863661) {
                                    var47 = 834645097 ^ var47;
                                    break label103;
                                }
                                break label102;
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -1610565757) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (323908314 ^ var47)) {
                                int var10000 = 1188410251 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1109026659
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (2139521498 ^ var47)) {
                                    var10000 = 881031099 ^ var47;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != 1520891226) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (688774181 ^ var47)) {
                            int var55 = 1173442231 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1326039176
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1708766786 ^ var47)) {
                                var55 = 351913380 ^ var47;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -2060560678
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (212960118 ^ var47)) {
                                    var55 = 618149875 ^ var47;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == 1466450456
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (226127808 ^ var47)) {
                                        var55 = 1983017607 ^ var47;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -372588222
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (1887700905 ^ var47)) {
                                            var55 = 772013059 ^ var47;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) != -681863661) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (51058056 ^ var47)) {
                        int var52 = 1616749134 ^ var47;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -741752255
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (314029544 ^ var47)) {
                            var52 = 128512583 ^ var47;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == -1416229800
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var47) == (696228150 ^ var47)) {
                                var52 = 2007091662 ^ var47;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            int var4 = var8;
            int var5 = var9;
            int var6 = var10;
            int var7 = var11;
            return new Color(var4, var5, var6, var7);
        }

        static {
            f2055[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
            f2055[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
            f2055[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
            f2055[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
            f2055[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
            f2055[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
            f2055[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
            f2055[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
            f2055[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
            f2055[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
            f2055[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
            f2055[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
            f2055[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
            f2055[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
            f2055[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
            int var3 = new Random(-8625111970775395419L).nextInt();
            f2052 = 1096785936 ^ var3;
        }

        public static String homzarsfzb(byte[] par0, int par1) {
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
            String var29 = f2054;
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

        private static byte[] m2086() {
            return new byte[]{0, 0, 0, 3, 0, 0, 0, 0};
        }

        private static byte[] m2087() {
            return new byte[]{0, 0, 0, 3, 0, 0, 0, 3};
        }

        private static byte[] m2088() {
            return new byte[]{0, 0, 0, 3, 0, 0, 0, 6};
        }

        private static byte[] m2089() {
            return new byte[]{0, 0, 0, 4, 0, 0, 0, 9};
        }

        private static byte[] m2090() {
            return new byte[]{0, 0, 0, 5, 0, 0, 0, 13};
        }

        private static byte[] m2091() {
            return new byte[]{0, 0, 0, 5, 0, 0, 0, 18};
        }

        private static byte[] m2092() {
            return new byte[]{0, 0, 0, 5, 0, 0, 0, 23};
        }

        private static byte[] m2093() {
            return new byte[]{
                49,
                71,
                54,
                81,
                48,
                87,
                49,
                80,
                51,
                86,
                48,
                78,
                51,
                93,
                57,
                93,
                52,
                74,
                57,
                90,
                49,
                92,
                50,
                71,
                55,
                92,
                49,
                86,
                52,
                85,
                50,
                68,
                49,
                88,
                54,
                89,
                49,
                84,
                53,
                65,
                48,
                81,
                50,
                83,
                53,
                95,
                50,
                81,
                54,
                94,
                50,
                69,
                48,
                94,
                57,
                81
            };
        }

        private static int m2094(int par0, int par1) {
            return par0 ^ par1;
        }
    }

    private class CreateDrag implements Function<JSObject, C338> {
        private static int f304;
        private transient int f305;
        private static String[] f306 = new String[17];

        private CreateDrag(C56 par0) {
            int var7 = 825773440 ^ 165396264;
            C56.CreateDrag var2 = this;
            C56 var3 = par0;
            var2.this$0 = var3;
            C56.CreateDrag var4 = this;
            var4./* $VF: Unable to resugar constructor */<init>();
            var7 = m204(var7, 1647792906);
            var7 = 535641243 ^ 1894825839 ^ Integer.parseInt("902373974");
            this.f305 = 953480017 ^ f304;

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                    case 268149757:
                        var7 = 104277532 ^ var7;
                    case 477191057:
                        return;
                    case 633619634:
                    default:
                        throw new IOException();
                    case 1153747006:
                }
            }
        }

        public C338 apply(JSObject par0) {
            int var40 = 2118777373 ^ 1014943973 ^ 898442260;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1110411421) {
                label99: {
                    var40 = 447727738 ^ var40;
                    JSObject var2 = par0;
                    String var3 = ujsflgvnfq(m202(), m200(), var40);
                    Object var9 = var2.getMember(var3);
                    Integer var10 = (Integer)var9;
                    int var11 = var10;
                    int var6 = var11;
                    label75:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1756247219) {
                        var40 ^= 1021830625;
                        JSObject var12 = par0;
                        String var23 = ujsflgvnfq(m203(), m200(), var40);
                        Object var13 = var12.getMember(var23);
                        Integer var14 = (Integer)var13;
                        int var15 = var14;
                        int var7 = var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1886315590) {
                            break label99;
                        }

                        var40 ^= 704478899;
                        Minecraft var16 = C389.mc;
                        GuiScreen var17 = var16.currentScreen;
                        byte var18 = var17 instanceof GuiChat;
                        if (var18 != (2014272964 ^ var40)) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1065685469) {
                                break label99;
                            }

                            var40 ^= 492206244;
                            Minecraft var19 = C389.mc;
                            Object var24 = null;
                            var19.displayGuiScreen((GuiScreen)var24);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 717826819) {
                                break label99;
                            }

                            var40 ^= 1723980173;
                        } else {
                            label83:
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var40)) {
                                    case 144555428:
                                        var40 ^= 2073534761;
                                        break label83;
                                    case 162759254:
                                    default:
                                        break label75;
                                    case 428525527:
                                        break label83;
                                    case 1899917556:
                                }
                            }
                        }

                        C361 var20 = C361.INSTANCE;
                        C56.CreateDrag var25 = this;
                        C56 var26 = var25.this$0;
                        ScriptModule var27 = C56.access$300(var26);
                        StringBuilder var4 = new StringBuilder();
                        String var31 = ujsflgvnfq(m201(), m200(), var40);
                        StringBuilder var28 = var4.append(var31);
                        C56.CreateDrag var32 = this;
                        C56 var33 = var32.this$0;
                        String var34 = C56.access$400(var33);
                        StringBuilder var29 = var28.append(var34);
                        String var30 = var29.toString();
                        int var35 = var6;
                        float var36 = var35;
                        int var5 = var7;
                        float var37 = var5;
                        C338 var21 = var20.createDrag(var27, var30, var36, var37);
                        C338 var8 = var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 482862952) {
                            var40 = 1056230617 ^ var40;
                            C323.loadDragData();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -345931359) {
                                var40 = 1676968415 ^ var40;
                                return var8;
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -345931359) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (1859954348 ^ var40));

                            int var47 = 249503161 ^ var40;
                            throw new IOException("double");
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -188379302) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (837534906 ^ var40)) {
                            int var44 = 70868979 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 1756247219
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (2062246657 ^ var40)) {
                                var44 = 416780525 ^ var40;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == 482862952
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (231811092 ^ var40)) {
                                    var44 = 131568376 ^ var40;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != 717826819) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (1260171144 ^ var40)) {
                        int var48 = 1954908688 ^ var40;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1065685469
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (516148070 ^ var40)) {
                            var48 = 537073214 ^ var40;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == -1886315590
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) == (357739098 ^ var40)) {
                                var48 = 790817444 ^ var40;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != -1110411421) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var40) != (542530153 ^ var40));

                int var10000 = 1680935593 ^ var40;
                throw new IllegalAccessException("double");
            }
        }

        static {
            f306[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
            f306[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
            f306[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
            f306[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
            f306[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
            f306[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
            f306[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
            f306[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
            f306[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
            f306[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
            f306[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
            f306[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
            f306[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
            f306[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
            f306[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
            f306[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
            f306[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
            int var3 = new Random(-1001189822044053151L).nextInt();
            f304 = -319645185 ^ var3;
        }

        public static String ujsflgvnfq(byte[] par0, byte[] par1, int par2) {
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

        private static byte[] m200() {
            return new byte[]{
                111,
                71,
                81,
                80,
                26,
                2,
                106,
                60,
                34,
                84,
                27,
                31,
                124,
                71,
                15,
                78,
                60,
                12,
                8,
                104,
                56,
                69,
                71,
                35,
                89,
                28,
                91,
                58,
                56,
                24,
                59,
                84,
                17,
                74,
                104,
                22,
                126,
                92,
                38,
                31,
                81,
                35,
                75,
                59,
                100,
                116,
                105,
                58,
                121,
                54
            };
        }

        private static byte[] m201() {
            return new byte[]{-89, -120, 98, 22, 45, 89, 92, 119, 20, 13, 40, 90, 75, 11};
        }

        private static byte[] m202() {
            return new byte[]{-96, -128, 98, 9, 43, 88, 89, 99, 17, 24, 42, 78, 79, 22, 62, 22, 15, 98};
        }

        private static byte[] m203() {
            return new byte[]{-96, -117, 102, 13, 34, 94, 89, 103, 26, 23, 42, 69, 75, 18, 55, 16, 15, 103};
        }

        private static int m204(int par0, int par1) {
            return par1 ^ par0;
        }
    }

    private class InitializeScript implements Function<JSObject, C56> {
        private static int f1214;
        private transient int f1215;
        private static byte[] f1216 = m1052();
        private static String[] f1217 = new String[18];

        private InitializeScript(C56 par0) {
            int var7 = 703840203 ^ 361568414;
            C56.InitializeScript var2 = this;
            C56 var3 = par0;
            var2.this$0 = var3;
            C56.InitializeScript var4 = this;
            var4./* $VF: Unable to resugar constructor */<init>();
            var7 = 1818240471 ^ var7;
            var7 = 271274829 ^ 2005372127 ^ Integer.parseInt("934436112");
            this.f1215 = 264322961 ^ f1214;
            var7 = 2033881866 ^ var7;
        }

        public C56 apply(JSObject par0) {
            int var27 = 49254913 ^ 1556280863 ^ 1178148567;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == -1063004600) {
                var27 = 1503251076 ^ var27;
                C56.InitializeScript var2 = this;
                C56 var5 = var2.this$0;
                JSObject var3 = par0;
                String var4 = ibcpxcouwf(m1055(), var27);
                Object var15 = var3.getMember(var4);
                String var16 = (String)var15;
                String var6 = C56.access$502(var5, var16);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 208503402) {
                    var27 ^= 633954912;
                    C56.InitializeScript var7 = this;
                    C56 var8 = var7.this$0;
                    JSObject var17 = par0;
                    String var23 = ibcpxcouwf(m1054(), var27);
                    Object var18 = var17.getMember(var23);
                    String var19 = (String)var18;
                    String var9 = C56.access$402(var8, var19);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 572952939) {
                        var27 ^= 246028536;
                        C56.InitializeScript var10 = this;
                        C56 var11 = var10.this$0;
                        JSObject var20 = par0;
                        String var24 = ibcpxcouwf(m1053(), var27);
                        Object var21 = var20.getMember(var24);
                        String var22 = (String)var21;
                        String var12 = C56.access$602(var11, var22);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1467373227) {
                            var27 = 1148672412 ^ var27;
                            C56.InitializeScript var13 = this;
                            return var13.this$0;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != 208503402) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (907343867 ^ var27)) {
                        int var30 = 1074913242 ^ var27;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1959565897
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1181271129 ^ var27)) {
                            var30 = 1834471604 ^ var27;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 572952939
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (1347549056 ^ var27)) {
                                var30 = 1713642497 ^ var27;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == 1467373227
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) == (402355870 ^ var27)) {
                                    var30 = 1523897409 ^ var27;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != -1063004600) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var27) != (1294039367 ^ var27));

                int var10000 = 525486867 ^ var27;
                throw new RuntimeException("double");
            }
        }

        static {
            f1217[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1217[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            int var3 = new Random(-4968671141335214717L).nextInt();
            f1214 = 1700785861 ^ var3;
        }

        public static String ibcpxcouwf(byte[] par0, int par1) {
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
                byte[] var27 = f1216;
                int var31 = var7;
                byte[] var34 = f1216;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var28 = var27[var32];
                int var22 = var21 ^ var28;
                byte var23 = (byte)var22;
                var13[var17] = var23;
                var7++;
            }
        }

        private static byte[] m1052() {
            return new byte[]{
                9,
                106,
                21,
                105,
                8,
                4,
                110,
                57,
                94,
                106,
                117,
                14,
                110,
                2,
                88,
                3,
                35,
                26,
                77,
                31,
                75,
                59,
                59,
                124,
                2,
                88,
                22,
                18,
                46,
                4,
                3,
                72
            };
        }

        private static byte[] m1053() {
            return new byte[]{-58, -94, 44, 60, 56, 66, 90, 126, 102, 59, 68, 86, 87, 68};
        }

        private static byte[] m1054() {
            return new byte[]{
                -58, -93, 45, 63, 58, 82, 95, 114, 107, 58, 68, 74, 86, 89, 106, 64, 18, 86, 120, 69, 122, 98, 3, 32
            };
        }

        private static byte[] m1055() {
            return new byte[]{-58, -91, 44, 62, 48, 85, 90, 99, 106, 54};
        }

        private static int m1056(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
