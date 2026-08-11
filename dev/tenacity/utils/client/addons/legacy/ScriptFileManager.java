package dev.tenacity.utils.client.addons.legacy;


import dev.tenacity.utils.Utils;
import dev.tenacity.module.ModuleManager;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.module.Category;
import dev.tenacity.utils.player.ChatUtil;
import dev.tenacity.utils.client.addons.api.ScriptModule;
import dev.tenacity.module.Module;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.stream.Stream;
import javax.script.ScriptException;
import net.minecraft.client.Minecraft;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class ScriptFileManager implements Utils {
    private final File f1544;
    private final List<C56> f1545;
    private static int f1546;
    private transient int f1547;
    private static byte[] f1548 = m1342();
    private static String[] f1549 = new String[19];

    public ScriptFileManager() {
        super();
        int var17 = 1903924626 ^ 340557149;
        
        
        var17 = 530638604 ^ var17;
        var17 = 37651199 ^ 1299409219 ^ Integer.parseInt("903537791");
        this.f1547 = 355424121 ^ f1546;
        var17 = 1807738957 ^ var17;
        var17 = 446823764 ^ var17;
        ScriptFileManager var5 = this;
        Minecraft var3 = mc;
        File var14 = var3.mcDataDir;
        String var4 = "/Tenacity/Scripts";
        File var2 = new File(var14, var4);
        var5.f1544 = var2;
        var17 = 476790172 ^ var17;
        ScriptFileManager var6 = this;
        ArrayList var13 = new ArrayList();
        var6.f1545 = var13;
        var17 = 1133058224 ^ var17;
        ScriptFileManager var7 = this;
        File var8 = var7.f1544;
        boolean var9 = var8.exists();
        if (!var9) {
            var17 = 1384778364 ^ var17;
            ScriptFileManager var10 = this;
            File var11 = var10.f1544;
            boolean var12 = var11.mkdirs();
            var17 = 1025284810 ^ var17;
        } else {
            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                    case 59744135:
                        var17 = 1872138422 ^ var17;
                        return;
                    case 1020406641:
                        return;
                    case 1343465845:
                        break;
                    case 1358492155:
                    default:
                        throw new IllegalAccessException();
                }
            }
        }
    }

    public void reloadScripts() {
        int var116 = 2054453803 ^ 1987018184 ^ 2013158623;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -550839837) {
            label577: {
                label576: {
                    label575: {
                        label574: {
                            label638: {
                                label572: {
                                    label571: {
                                        label570: {
                                            label604: {
                                                var116 = 754811931 ^ var116;
                                                Client var1 = Client.INSTANCE;
                                                ModuleManager var13 = var1.getModuleCollection();
                                                HashMap var14 = var13.getModuleMap();
                                                HashMap var6 = var14;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -1194919622) {
                                                    var116 = 1832171404 ^ var116;
                                                    ScriptFileManager var15 = this;
                                                    List var16 = var15.f1545;
                                                    Predicate var2 = C56::isReloadable;
                                                    boolean var17 = var16.removeIf(var2);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -782023335) {
                                                        break label604;
                                                    }

                                                    var116 = 759781087 ^ var116;
                                                    ScriptFileManager var18 = this;
                                                    File var19 = var18.f1544;
                                                    FilenameFilter var69 = (par0, par1) -> {
                                                        int var7x = 826060473 ^ 739007181 ^ 1657867174;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -15729005) {
                                                            var7x = 888479340 ^ var7x;
                                                            String var2x = par1;
                                                            String var3x = vqjhualhtf(m1344(), var7x);
                                                            return var2x.endsWith(var3x);
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -15729005
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                == (636512669 ^ var7x)) {
                                                                int var10000x = 531563734 ^ var7x;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                        == 1487343090
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x)
                                                                        == (1628814874 ^ var7x)) {
                                                                    var10000x = 250799481 ^ var7x;
                                                                    throw new RuntimeException();
                                                                }
                                                            }
                                                        }
                                                    };
                                                    File[] var20 = var19.listFiles(var69);
                                                    File[] var7 = var20;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -1154878560) {
                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                    != -1154878560
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                == (677053085 ^ var116)) {
                                                                int var177 = 847117665 ^ var116;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == 1092804898
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == (80975594 ^ var116)) {
                                                                    var177 = 1882775332 ^ var116;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    var116 = 1812277909 ^ var116;
                                                    File[] var21 = var7;
                                                    if (var21 == null) {
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -620714229) {
                                                            var116 = 860113093 ^ var116;
                                                            return;
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                    != -2002791991
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                == (189773799 ^ var116)) {
                                                                int var175 = 870751346 ^ var116;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == -620714229
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == (202224539 ^ var116)) {
                                                                    var175 = 5385947 ^ var116;
                                                                    throw new IllegalAccessException("double");
                                                                }
                                                            }
                                                        }
                                                    }

                                                    label566:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var116)) {
                                                            case 252334867:
                                                                var116 ^= 648658682;
                                                            case 304175897:
                                                                break label566;
                                                            case 1421051318:
                                                            default:
                                                                break label570;
                                                            case 1906149636:
                                                        }
                                                    }

                                                    HashMap var22 = var6;
                                                    Collection var23 = var22.values();
                                                    Iterator var24 = var23.iterator();
                                                    Iterator var8 = var24;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -296922918) {
                                                        break label571;
                                                    }

                                                    var116 ^= 1270620197;

                                                    label559:
                                                    while (true) {
                                                        Iterator var25 = var8;
                                                        byte var26 = var25.hasNext();
                                                        if (var26 == (376801854 ^ var116)) {
                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var116)) {
                                                                    case 193179053:
                                                                        var116 ^= 1538542511;
                                                                    case 1130397331:
                                                                        HashMap var39 = var6;
                                                                        Collection var40 = var39.values();
                                                                        Predicate var71 = par0 -> {
                                                                            int var11x = 1634741592
                                                                                ^ 1439261607
                                                                                ^ 1657867174;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                    var11x
                                                                                )
                                                                                == -1287509302) {
                                                                                label130: {
                                                                                    label110: {
                                                                                        var11x = 84399407 ^ var11x;
                                                                                        Module var1x = par0;
                                                                                        Category var3x = var1x.getCategory();
                                                                                        Category var2x = Category.SCRIPTS;
                                                                                        byte var4x = var3x.equals(var2x);
                                                                                        if (var4x
                                                                                            != (1399820406 ^ var11x)) {
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var11x
                                                                                                )
                                                                                                != -1686338638) {
                                                                                                break label130;
                                                                                            }

                                                                                            var11x ^= 1242755571;
                                                                                            Module var5x = par0;
                                                                                            ScriptModule var6x = (ScriptModule)var5x;
                                                                                            byte var7x = var6x.isReloadable();
                                                                                            if (var7x
                                                                                                != (427647365 ^ var11x)
                                                                                                )
                                                                                             {
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var11x
                                                                                                    )
                                                                                                    == -873788376) {
                                                                                                    var11x ^= 1689766631;
                                                                                                    byte var8x = (byte)(
                                                                                                        2110434147
                                                                                                            ^ var11x
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var11x
                                                                                                        )
                                                                                                        == -296396013) {
                                                                                                        var11x = 34698812
                                                                                                            ^ var11x;

                                                                                                        try {
                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                    var11x
                                                                                                                )
                                                                                                                != 129598269
                                                                                                                )
                                                                                                             {
                                                                                                                throw null;
                                                                                                            }

                                                                                                            throw new IOException();
                                                                                                        } catch (IOException var12) {
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var11x
                                                                                                            )) {
                                                                                                                case -18945293:
                                                                                                                    var11x = 1374222317
                                                                                                                        ^ var11x;
                                                                                                                    break;
                                                                                                                case 1282594794:
                                                                                                                    var11x = m1360(
                                                                                                                        var11x,
                                                                                                                        1740468302
                                                                                                                    );
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new RuntimeException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }

                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var11x
                                                                                                                )
                                                                                                                != 1905874329
                                                                                                                )
                                                                                                             {
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var11x
                                                                                                                            )
                                                                                                                            != 1905874329
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var11x
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            207383171
                                                                                                                                ^ var11x
                                                                                                                        )
                                                                                                                );

                                                                                                                int var18x = 658635307
                                                                                                                    ^ var11x;
                                                                                                                throw new RuntimeException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                            }

                                                                                                            var11x = 668693373
                                                                                                                ^ var11x;
                                                                                                            return (boolean)var8x;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                break label130;
                                                                                            }

                                                                                            var11x = m1360(
                                                                                                var11x, 141476941
                                                                                            );
                                                                                        } else {
                                                                                            label108:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var11x
                                                                                                )) {
                                                                                                    case 27817099:
                                                                                                        var11x ^= 1115436478;
                                                                                                    case 305853652:
                                                                                                        break label108;
                                                                                                    case 887468986:
                                                                                                    default:
                                                                                                        break label110;
                                                                                                    case 1046648963:
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        byte var24x = (byte)(
                                                                                            286500296 ^ var11x
                                                                                        );
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var11x
                                                                                            )
                                                                                            == -2002964928) {
                                                                                            var11x = 419167238 ^ var11x;
                                                                                            return (boolean)var24x;
                                                                                        }
                                                                                    }

                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var11x
                                                                                                )
                                                                                                != -2002964928
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var11x
                                                                                            )
                                                                                            != (169515389 ^ var11x)
                                                                                    );

                                                                                    int var23x = 753086074 ^ var11x;
                                                                                    throw new IOException("double");
                                                                                }

                                                                                while (true) {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var11x
                                                                                            )
                                                                                            != 1282594794
                                                                                    ) {
                                                                                    }

                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var11x
                                                                                        )
                                                                                        == (1440880972 ^ var11x)) {
                                                                                        int var19x = 2116469843
                                                                                            ^ var11x;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var11x
                                                                                                )
                                                                                                == -296396013
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var11x
                                                                                                )
                                                                                                == (440114967 ^ var11x)
                                                                                            )
                                                                                         {
                                                                                            var19x = 890471209 ^ var11x;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var11x
                                                                                                    )
                                                                                                    == -1686338638
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var11x
                                                                                                    )
                                                                                                    == (
                                                                                                        1299035555
                                                                                                            ^ var11x
                                                                                                    )) {
                                                                                                var19x = 188274849
                                                                                                    ^ var11x;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var11x
                                                                                                        )
                                                                                                        == -873788376
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var11x
                                                                                                        )
                                                                                                        == (
                                                                                                            89474587
                                                                                                                ^ var11x
                                                                                                        )) {
                                                                                                    var19x = 1097003893
                                                                                                        ^ var11x;
                                                                                                    throw new RuntimeException();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var11x
                                                                                            )
                                                                                            != -1287509302
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var11x
                                                                                        )
                                                                                        != (1774183485 ^ var11x)
                                                                                );

                                                                                int var10000x = 941040956 ^ var11x;
                                                                                throw new RuntimeException("double");
                                                                            }
                                                                        };
                                                                        boolean var41 = var40.removeIf(var71);
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                            != 1846414474) {
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var116
                                                                                        )
                                                                                        != 1846414474
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != (858038415 ^ var116)
                                                                            );

                                                                            int var170 = 347618342 ^ var116;
                                                                            throw new RuntimeException("double");
                                                                        }

                                                                        var116 ^= 1242388892;
                                                                        File[] var42 = var7;
                                                                        File[] var112 = var42;
                                                                        File[] var43 = var112;
                                                                        int var44 = var43.length;
                                                                        int var113 = var44;
                                                                        byte var45 = (byte)(130848781 ^ var116);
                                                                        int var10 = var45;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                            == 1046790248) {
                                                                            var116 ^= 916121841;

                                                                            while (true) {
                                                                                int var46 = var10;
                                                                                int var72 = var113;
                                                                                if (var46 >= var72) {
                                                                                    var116 = m1360(var116, 1766192240);
                                                                                    ScriptFileManager var47 = this;
                                                                                    List var48 = var47.f1545;
                                                                                    HashMap var73 = var6;
                                                                                    Consumer var74 = par1 -> {
                                                                                        int var17x = 1365954853
                                                                                            ^ 1074567377
                                                                                            ^ 1657867174;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var17x
                                                                                            )
                                                                                            == -1648749933) {
                                                                                            var17x = 1896006940
                                                                                                ^ var17x;
                                                                                            HashMap var2x = var73;
                                                                                            StringBuilder var3x = new StringBuilder();
                                                                                            C56 var9x = par1;
                                                                                            String var10x = var9x.getName();
                                                                                            StringBuilder var6x = var3x.append(
                                                                                                var10x
                                                                                            );
                                                                                            C56 var11x = par1;
                                                                                            String var12 = var11x.getDescription();
                                                                                            StringBuilder var7x = var6x.append(
                                                                                                var12
                                                                                            );
                                                                                            String var8x = var7x.toString();
                                                                                            C56 var13x = par1;
                                                                                            ScriptModule var14x = var13x.getScriptModule();
                                                                                            Object var4x = var2x.put(
                                                                                                var8x, var14x
                                                                                            );
                                                                                            Module var5x = (Module)var4x;
                                                                                        } else {
                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var17x
                                                                                                        )
                                                                                                        != -1648749933
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var17x
                                                                                                    )
                                                                                                    == (
                                                                                                        1433000812
                                                                                                            ^ var17x
                                                                                                    )) {
                                                                                                    int var10000x = 88360311
                                                                                                        ^ var17x;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var17x
                                                                                                            )
                                                                                                            == 363608688
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var17x
                                                                                                            )
                                                                                                            == (
                                                                                                                147337814
                                                                                                                    ^ var17x
                                                                                                            )) {
                                                                                                        var10000x = 2049146687
                                                                                                            ^ var17x;
                                                                                                        throw new RuntimeException();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    };
                                                                                    var48.forEach(var74);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var116
                                                                                        )
                                                                                        != -1063508894) {
                                                                                        do {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var116
                                                                                                    )
                                                                                                    != -1063508894
                                                                                            ) {
                                                                                            }
                                                                                        } while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var116
                                                                                                )
                                                                                                != (958532512 ^ var116)
                                                                                        );

                                                                                        int var169 = 1747808490
                                                                                            ^ var116;
                                                                                        throw new IllegalAccessException(
                                                                                            "double"
                                                                                        );
                                                                                    }

                                                                                    var116 = 833774672 ^ var116;
                                                                                    ScriptFileManager var49 = this;
                                                                                    List var50 = var49.f1545;
                                                                                    Stream var51 = var50.stream();
                                                                                    Predicate var75 = par0 -> {
                                                                                        int var8x;
                                                                                        label102: {
                                                                                            var8x = 1032663321
                                                                                                ^ 614238655
                                                                                                ^ 1657867174;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var8x
                                                                                                )
                                                                                                == -570058749) {
                                                                                                var8x = 798727662
                                                                                                    ^ var8x;
                                                                                                C56 var1x = par0;
                                                                                                byte var2x = var1x.isReloadable();
                                                                                                if (var2x
                                                                                                    != (
                                                                                                        1415261934
                                                                                                            ^ var8x
                                                                                                    )) {
                                                                                                    var8x ^= 1755100236;
                                                                                                    byte var19x = (byte)(
                                                                                                        1019714210
                                                                                                            ^ var8x
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        == -432220911) {
                                                                                                        var8x = 2093520226
                                                                                                            ^ var8x;
                                                                                                        return (boolean)var19x;
                                                                                                    }
                                                                                                    break label102;
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    != -1562806414) {
                                                                                                    break label102;
                                                                                                }

                                                                                                var8x = 421480812
                                                                                                    ^ var8x;
                                                                                                byte var3x = (byte)(
                                                                                                    1296328579 ^ var8x
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    == 1780694034) {
                                                                                                    while (true) {
                                                                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                            var8x
                                                                                                        )) {
                                                                                                            case 74406978:
                                                                                                                break;
                                                                                                            case 95733199:
                                                                                                                var8x ^= 813040731;
                                                                                                            case 358548111:
                                                                                                                try {
                                                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                            var8x
                                                                                                                        )
                                                                                                                        != 43113542
                                                                                                                        )
                                                                                                                     {
                                                                                                                        throw null;
                                                                                                                    }

                                                                                                                    throw new IOException();
                                                                                                                } catch (IOException var7x) {
                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                        var8x
                                                                                                                    )) {
                                                                                                                        case -802117311:
                                                                                                                            var8x = 68623480
                                                                                                                                ^ var8x;
                                                                                                                            break;
                                                                                                                        case -376234293:
                                                                                                                            var8x = 1126394505
                                                                                                                                ^ var8x;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            throw new RuntimeException(
                                                                                                                                "Error in hash"
                                                                                                                            );
                                                                                                                    }

                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var8x
                                                                                                                        )
                                                                                                                        != -259503487
                                                                                                                        )
                                                                                                                     {
                                                                                                                        do {
                                                                                                                            while (
                                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                        var8x
                                                                                                                                    )
                                                                                                                                    != -259503487
                                                                                                                            ) {
                                                                                                                            }
                                                                                                                        } while (
                                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                    var8x
                                                                                                                                )
                                                                                                                                != (
                                                                                                                                    1838197594
                                                                                                                                        ^ var8x
                                                                                                                                )
                                                                                                                        );

                                                                                                                        int var15x = 1848158308
                                                                                                                            ^ var8x;
                                                                                                                        throw new IllegalAccessException(
                                                                                                                            "double"
                                                                                                                        );
                                                                                                                    }

                                                                                                                    var8x = m1360(
                                                                                                                        var8x,
                                                                                                                        2115896976
                                                                                                                    );
                                                                                                                    return (boolean)var3x;
                                                                                                                }
                                                                                                            case 1114191836:
                                                                                                            default:
                                                                                                                do {
                                                                                                                    while (
                                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                var8x
                                                                                                                            )
                                                                                                                            != 7896578
                                                                                                                    ) {
                                                                                                                    }
                                                                                                                } while (
                                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var8x
                                                                                                                        )
                                                                                                                        != (
                                                                                                                            1135337641
                                                                                                                                ^ var8x
                                                                                                                        )
                                                                                                                );

                                                                                                                int var14x = 980902505
                                                                                                                    ^ var8x;
                                                                                                                throw new IllegalAccessException(
                                                                                                                    "double"
                                                                                                                );
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        != 1780694034
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    == (
                                                                                                        1731973106
                                                                                                            ^ var8x
                                                                                                    )) {
                                                                                                    int var10000x = 2064809945
                                                                                                        ^ var8x;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == -570058749
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == (
                                                                                                                2116745690
                                                                                                                    ^ var8x
                                                                                                            )) {
                                                                                                        var10000x = 1722123123
                                                                                                            ^ var8x;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var8x
                                                                                                                )
                                                                                                                == -802117311
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var8x
                                                                                                                )
                                                                                                                == (
                                                                                                                    196422352
                                                                                                                        ^ var8x
                                                                                                                )) {
                                                                                                            var10000x = 1806912122
                                                                                                                ^ var8x;
                                                                                                            throw new RuntimeException();
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }

                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    != -376234293
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var8x
                                                                                                )
                                                                                                == (3019145 ^ var8x)) {
                                                                                                int var16x = 557653387
                                                                                                    ^ var8x;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        == -432220911
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        == (
                                                                                                            2059854625
                                                                                                                ^ var8x
                                                                                                        )) {
                                                                                                    var16x = 160603482
                                                                                                        ^ var8x;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == -1562806414
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == (
                                                                                                                1149924187
                                                                                                                    ^ var8x
                                                                                                            )) {
                                                                                                        var16x = 744444822
                                                                                                            ^ var8x;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    };
                                                                                    Stream var52 = var51.filter(var75);
                                                                                    Consumer var76 = par0 -> {
                                                                                        int var8x = 893017569
                                                                                            ^ 165577283
                                                                                            ^ 1657867174;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var8x
                                                                                            )
                                                                                            == -240213982) {
                                                                                            var8x ^= 669496261;
                                                                                            C56 var1x = par0;
                                                                                            byte var2x = (byte)(
                                                                                                2043832256 ^ var8x
                                                                                            );
                                                                                            var1x.setReloadable(
                                                                                                (boolean)var2x
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var8x
                                                                                                )
                                                                                                == -829211125) {
                                                                                                var8x = 1354223918
                                                                                                    ^ var8x;
                                                                                                C56 var3x = par0;
                                                                                                ScriptModule var4x = var3x.getScriptModule();
                                                                                                byte var5x = (byte)(
                                                                                                    694531822 ^ var8x
                                                                                                );
                                                                                                var4x.setReloadable(
                                                                                                    (boolean)var5x
                                                                                                );
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    == 1261287289) {
                                                                                                    var8x = 1943011165
                                                                                                        ^ var8x;
                                                                                                    return;
                                                                                                }

                                                                                                do {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            != 1261287289
                                                                                                    ) {
                                                                                                    }
                                                                                                } while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        != (
                                                                                                            1836447265
                                                                                                                ^ var8x
                                                                                                        )
                                                                                                );

                                                                                                int var13x = 922655146
                                                                                                    ^ var8x;
                                                                                                throw new IOException(
                                                                                                    "double"
                                                                                                );
                                                                                            }
                                                                                        }

                                                                                        while (true) {
                                                                                            while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    != -240213982
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var8x
                                                                                                )
                                                                                                == (1407209448 ^ var8x)
                                                                                                )
                                                                                             {
                                                                                                int var10000x = 451937751
                                                                                                    ^ var8x;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        == -716026478
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var8x
                                                                                                        )
                                                                                                        == (
                                                                                                            1352348695
                                                                                                                ^ var8x
                                                                                                        )) {
                                                                                                    var10000x = 906605733
                                                                                                        ^ var8x;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == -829211125
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var8x
                                                                                                            )
                                                                                                            == (
                                                                                                                24787678
                                                                                                                    ^ var8x
                                                                                                            )) {
                                                                                                        var10000x = 983243990
                                                                                                            ^ var8x;
                                                                                                        throw new RuntimeException();
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    };
                                                                                    var52.forEach(var76);
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var116
                                                                                        )
                                                                                        == 1292830435) {
                                                                                        var116 = 1564328701 ^ var116;
                                                                                        byte var53 = (byte)(
                                                                                            882647584 ^ var116
                                                                                        );
                                                                                        ModuleManager.reloadModules = (boolean)var53;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var116
                                                                                            )
                                                                                            != -1528753911) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != -1528753911
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var116
                                                                                                    )
                                                                                                    != (
                                                                                                        675512888
                                                                                                            ^ var116
                                                                                                    )
                                                                                            );

                                                                                            int var168 = 1373885127
                                                                                                ^ var116;
                                                                                            throw new IllegalAccessException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var116 = 82143457 ^ var116;
                                                                                        NotificationType var54 = NotificationType.SUCCESS;
                                                                                        String var77 = vqjhualhtf(
                                                                                            m1347(), var116
                                                                                        );
                                                                                        String var3 = vqjhualhtf(
                                                                                            m1348(), var116
                                                                                        );
                                                                                        NotificationManager.post(var54, var77, var3);
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var116
                                                                                            )
                                                                                            == -2083891711) {
                                                                                            var116 = 745768054 ^ var116;
                                                                                            return;
                                                                                        }
                                                                                        break label574;
                                                                                    }
                                                                                    break label638;
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != -1967945759) {
                                                                                    break label574;
                                                                                }

                                                                                var116 ^= 800367291;
                                                                                File[] var55 = var112;
                                                                                int var78 = var10;
                                                                                File var56 = var55[var78];
                                                                                File var11 = var56;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != -149515720) {
                                                                                    break label570;
                                                                                }

                                                                                var116 = 454559776 ^ var116;
                                                                                ScriptFileManager var57 = this;
                                                                                List var58 = var57.f1545;
                                                                                Stream var59 = var58.stream();
                                                                                File var79 = var11;
                                                                                Predicate var80 = par1 -> {
                                                                                    int var8x = 1165871140
                                                                                        ^ 1152942817
                                                                                        ^ 1657867174;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var8x
                                                                                        )
                                                                                        == 413272859) {
                                                                                        var8x = 2088046095 ^ var8x;
                                                                                        C56 var2x = par1;
                                                                                        File var4x = var2x.getFile();
                                                                                        File var3x = var79;
                                                                                        return var4x.equals(var3x);
                                                                                    }

                                                                                    while (true) {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var8x
                                                                                                )
                                                                                                != -83199136
                                                                                        ) {
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var8x
                                                                                            )
                                                                                            == (1318420163 ^ var8x)) {
                                                                                            int var10000x = 536769992
                                                                                                ^ var8x;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    == 413272859
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var8x
                                                                                                    )
                                                                                                    == (
                                                                                                        215489639
                                                                                                            ^ var8x
                                                                                                    )) {
                                                                                                var10000x = 868846919
                                                                                                    ^ var8x;
                                                                                                throw new IOException();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                };
                                                                                byte var60 = var59.anyMatch(var80);
                                                                                if (var60 != (100325991 ^ var116)) {
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var116
                                                                                        )
                                                                                        != 802607928) {
                                                                                        break label576;
                                                                                    }

                                                                                    var116 = 1342576146 ^ var116;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var116
                                                                                        )
                                                                                        != -1343855702) {
                                                                                        break label570;
                                                                                    }

                                                                                    var116 = 2142657562 ^ var116;

                                                                                    try {
                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                var116
                                                                                            )
                                                                                            != 32529821) {
                                                                                            throw null;
                                                                                        }

                                                                                        throw new IOException();
                                                                                    } catch (IOException var118) {
                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                            var116
                                                                                        )) {
                                                                                            case 1077525689:
                                                                                                var116 = 1240190885
                                                                                                    ^ var116;
                                                                                                break;
                                                                                            case 1381270393:
                                                                                                var116 = 1269196893
                                                                                                    ^ var116;
                                                                                                break;
                                                                                            default:
                                                                                                throw new IOException(
                                                                                                    "Error in hash"
                                                                                                );
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var116
                                                                                            )
                                                                                            != 258458003) {
                                                                                            do {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != 258458003
                                                                                                ) {
                                                                                                }
                                                                                            } while (
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var116
                                                                                                    )
                                                                                                    != (
                                                                                                        1242283116
                                                                                                            ^ var116
                                                                                                    )
                                                                                            );

                                                                                            int var142 = 587865371
                                                                                                ^ var116;
                                                                                            throw new RuntimeException(
                                                                                                "double"
                                                                                            );
                                                                                        }

                                                                                        var116 = m1360(
                                                                                            var116, 556593683
                                                                                        );
                                                                                    }
                                                                                } else {
                                                                                    label599: {
                                                                                        var116 = 1596040836 ^ var116;

                                                                                        try {
                                                                                            ScriptFileManager var61 = this;
                                                                                            List var62 = var61.f1545;
                                                                                            File var4 = var11;
                                                                                            C56 var81 = new C56(var4);
                                                                                            boolean var63 = var62.add(
                                                                                                var81
                                                                                            );
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var116
                                                                                                )
                                                                                                != -690231526) {
                                                                                                break label575;
                                                                                            }

                                                                                            var116 ^= 214919723;
                                                                                        } catch (Exception var120) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var116
                                                                                            )) {
                                                                                                case -690231526:
                                                                                                    var116 = m1360(
                                                                                                        var116,
                                                                                                        118402434
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != -290551030) {
                                                                                                        break label638;
                                                                                                    }

                                                                                                    var116 = 1867584395
                                                                                                        ^ var116;
                                                                                                    byte var65 = (byte)(
                                                                                                        847561450
                                                                                                            ^ var116
                                                                                                    );
                                                                                                    String var82 = vqjhualhtf(
                                                                                                        m1349(), var116
                                                                                                    );
                                                                                                    ChatUtil.print(
                                                                                                        (boolean)var65,
                                                                                                        var82
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != -1809442991) {
                                                                                                        break label577;
                                                                                                    }

                                                                                                    var116 ^= 1346486746;
                                                                                                    File var66 = var11;
                                                                                                    String var83 = vqjhualhtf(
                                                                                                        m1350(), var116
                                                                                                    );
                                                                                                    ChatUtil.scriptError(
                                                                                                        var66, var83
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != 371726723) {
                                                                                                        break label571;
                                                                                                    }

                                                                                                    var116 = 1820470923
                                                                                                        ^ var116;
                                                                                                    byte var67 = (byte)(
                                                                                                        239545787
                                                                                                            ^ var116
                                                                                                    );
                                                                                                    StringBuilder var84 = new StringBuilder();
                                                                                                    String var93 = var120.getMessage();
                                                                                                    String var101 = vqjhualhtf(
                                                                                                        m1351(), var116
                                                                                                    );
                                                                                                    String var5 = vqjhualhtf(
                                                                                                        m1352(), var116
                                                                                                    );
                                                                                                    String var94 = var93.replace(
                                                                                                        var101, var5
                                                                                                    );
                                                                                                    String var102 = vqjhualhtf(
                                                                                                        m1353(), var116
                                                                                                    );
                                                                                                    StringBuilder var103 = new StringBuilder();
                                                                                                    String var108 = vqjhualhtf(
                                                                                                        m1354(), var116
                                                                                                    );
                                                                                                    StringBuilder var104 = var103.append(
                                                                                                        var108
                                                                                                    );
                                                                                                    File var109 = var11;
                                                                                                    String var110 = var109.getName();
                                                                                                    StringBuilder var105 = var104.append(
                                                                                                        var110
                                                                                                    );
                                                                                                    String var111 = vqjhualhtf(
                                                                                                        m1355(), var116
                                                                                                    );
                                                                                                    StringBuilder var106 = var105.append(
                                                                                                        var111
                                                                                                    );
                                                                                                    String var107 = var106.toString();
                                                                                                    String var95 = var94.replace(
                                                                                                        var102, var107
                                                                                                    );
                                                                                                    StringBuilder var85 = var84.append(
                                                                                                        var95
                                                                                                    );
                                                                                                    String var96 = vqjhualhtf(
                                                                                                        m1356(), var116
                                                                                                    );
                                                                                                    StringBuilder var86 = var85.append(
                                                                                                        var96
                                                                                                    );
                                                                                                    String var87 = var86.toString();
                                                                                                    ChatUtil.print(
                                                                                                        (boolean)var67,
                                                                                                        var87
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != 1916366296) {
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var116
                                                                                                                    )
                                                                                                                    != 1916366296
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var116
                                                                                                                )
                                                                                                                != (
                                                                                                                    1525527770
                                                                                                                        ^ var116
                                                                                                                )
                                                                                                        );

                                                                                                        int var146 = 2071198250
                                                                                                            ^ var116;
                                                                                                        throw new RuntimeException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    }

                                                                                                    var116 = 1938926408
                                                                                                        ^ var116;
                                                                                                    NotificationType var68 = NotificationType.WARNING;
                                                                                                    StringBuilder var88 = new StringBuilder();
                                                                                                    String var97 = vqjhualhtf(
                                                                                                        m1345(), var116
                                                                                                    );
                                                                                                    StringBuilder var89 = var88.append(
                                                                                                        var97
                                                                                                    );
                                                                                                    File var98 = var11;
                                                                                                    String var99 = var98.getName();
                                                                                                    StringBuilder var90 = var89.append(
                                                                                                        var99
                                                                                                    );
                                                                                                    String var91 = var90.toString();
                                                                                                    String var100 = vqjhualhtf(
                                                                                                        m1346(), var116
                                                                                                    );
                                                                                                    NotificationManager.post(
                                                                                                        var68,
                                                                                                        var91,
                                                                                                        var100
                                                                                                    );
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var116
                                                                                                        )
                                                                                                        != -290179173) {
                                                                                                        break label559;
                                                                                                    }

                                                                                                    var116 ^= 1024888018;
                                                                                                    break label599;
                                                                                                default:
                                                                                                    throw new IOException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var116
                                                                                            )
                                                                                            != -1331644862) {
                                                                                            break label570;
                                                                                        }

                                                                                        var116 = m1360(
                                                                                            var116, 647288036
                                                                                        );

                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var116
                                                                                                )
                                                                                                != 167315637) {
                                                                                                throw null;
                                                                                            }

                                                                                            throw new RuntimeException();
                                                                                        } catch (RuntimeException var119) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var116
                                                                                            )) {
                                                                                                case -2079977117:
                                                                                                    var116 = m1360(
                                                                                                        var116,
                                                                                                        673433954
                                                                                                    );
                                                                                                    break;
                                                                                                case 188716458:
                                                                                                    var116 = 432339451
                                                                                                        ^ var116;
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var116
                                                                                                )
                                                                                                != -988259726) {
                                                                                                break label577;
                                                                                            }

                                                                                            label494:
                                                                                            while (true) {
                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var116
                                                                                                )) {
                                                                                                    case 196853060:
                                                                                                        var116 ^= 409141615;
                                                                                                        break label494;
                                                                                                    case 1119026360:
                                                                                                    default:
                                                                                                        do {
                                                                                                            while (
                                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var116
                                                                                                                    )
                                                                                                                    != 1483680475
                                                                                                            ) {
                                                                                                            }
                                                                                                        } while (
                                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var116
                                                                                                                )
                                                                                                                != (
                                                                                                                    129178624
                                                                                                                        ^ var116
                                                                                                                )
                                                                                                        );

                                                                                                        int var147 = 1009929842
                                                                                                            ^ var116;
                                                                                                        throw new IOException(
                                                                                                            "double"
                                                                                                        );
                                                                                                    case 2035937123:
                                                                                                        break label494;
                                                                                                    case 2133265090:
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }

                                                                                var10 += 1086327328 ^ var116;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != 100684042) {
                                                                                    break label559;
                                                                                }

                                                                                var116 = 1436335510 ^ var116;

                                                                                try {
                                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                            var116
                                                                                        )
                                                                                        != 157529774) {
                                                                                        throw null;
                                                                                    }

                                                                                    throw new IOException();
                                                                                } catch (IOException var117) {
                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                        var116
                                                                                    )) {
                                                                                        case -2002791991:
                                                                                            var116 = 152519930 ^ var116;
                                                                                            break;
                                                                                        case -1427784264:
                                                                                            var116 = 760744308 ^ var116;
                                                                                            break;
                                                                                        default:
                                                                                            throw new RuntimeException(
                                                                                                "Error in hash"
                                                                                            );
                                                                                    }
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != -1071253991) {
                                                                                    break label572;
                                                                                }

                                                                                var116 = m1360(var116, 156421695);
                                                                            }
                                                                        }
                                                                        break label559;
                                                                    case 789159668:
                                                                    default:
                                                                        break label572;
                                                                    case 1012248639:
                                                                }
                                                            }
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -1280552464) {
                                                            break label577;
                                                        }

                                                        var116 = 2132788271 ^ var116;
                                                        Iterator var27 = var8;
                                                        Object var28 = var27.next();
                                                        Module var29 = (Module)var28;
                                                        Module var9 = var29;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != 1263693963) {
                                                            break label576;
                                                        }

                                                        var116 = 414780254 ^ var116;
                                                        Module var30 = var9;
                                                        Category var31 = var30.getCategory();
                                                        Category var70 = Category.SCRIPTS;
                                                        byte var32 = var31.equals(var70);
                                                        if (var32 != (1909671247 ^ var116)) {
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                != -1902499205) {
                                                                while (true) {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                            != -1427784264
                                                                    ) {
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == (1656166296 ^ var116)) {
                                                                        int var140 = 1557553824 ^ var116;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                                == -1902499205
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                                == (792297735 ^ var116)) {
                                                                            var140 = 468427242 ^ var116;
                                                                            throw new RuntimeException("double");
                                                                        }
                                                                    }
                                                                }
                                                            }

                                                            var116 = 1685698559 ^ var116;
                                                            Module var33 = var9;
                                                            byte var34 = var33.isEnabled();
                                                            if (var34 != (363524784 ^ var116)) {
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                    != -1386769024) {
                                                                    break label571;
                                                                }

                                                                var116 = 254576345 ^ var116;
                                                                Module var35 = var9;
                                                                ScriptModule var36 = (ScriptModule)var35;
                                                                byte var37 = var36.isReloadable();
                                                                if (var37 != (445019241 ^ var116)) {
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        != -734813368) {
                                                                        break label604;
                                                                    }

                                                                    var116 = 191225539 ^ var116;
                                                                    Module var38 = var9;
                                                                    var38.toggleSilent();
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        != -1893903024) {
                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    != -1893903024
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                                != (723645096 ^ var116)
                                                                        );

                                                                        int var139 = 586006699 ^ var116;
                                                                        throw new IllegalAccessException("double");
                                                                    }

                                                                    var116 = 2084757044 ^ var116;
                                                                } else {
                                                                    var116 = 1999044855 ^ var116;
                                                                }
                                                            } else {
                                                                label551:
                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var116)) {
                                                                        case 167453599:
                                                                            var116 ^= 2014021166;
                                                                            break label551;
                                                                        case 1169306408:
                                                                            break;
                                                                        case 1214663126:
                                                                            break label551;
                                                                        case 1827133620:
                                                                        default:
                                                                            break label574;
                                                                    }
                                                                }
                                                            }
                                                        } else {
                                                            var116 = 477245905 ^ var116;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != 1829479667) {
                                                            break;
                                                        }

                                                        var116 = 111972805 ^ var116;

                                                        try {
                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var116) != 258639725) {
                                                                throw null;
                                                            }

                                                            throw new IOException();
                                                        } catch (IOException var121) {
                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var116)) {
                                                                case -58943373:
                                                                    var116 = 1686907289 ^ var116;
                                                                    break;
                                                                case 1483680475:
                                                                    var116 = m1360(var116, 1879990220);
                                                                    break;
                                                                default:
                                                                    throw new RuntimeException("Error in hash");
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -669133640
                                                                )
                                                             {
                                                                break;
                                                            }

                                                            var116 ^= 225849513;
                                                        }
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != 1046790248) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                        == (95825556 ^ var116)) {
                                                        int var149 = 112998352 ^ var116;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == 100684042
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                == (1178352680 ^ var116)) {
                                                            var149 = 247946495 ^ var116;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -290179173
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                    == (1704857690 ^ var116)) {
                                                                var149 = 732638673 ^ var116;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == 1829479667
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                        == (893519679 ^ var116)) {
                                                                    var149 = 848436184 ^ var116;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                            == -1194919622
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                            == (1809348155 ^ var116)) {
                                                                        var149 = 1364361698 ^ var116;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                                == -2079977117
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                                                == (861246804 ^ var116)) {
                                                                            var149 = 214513903 ^ var116;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    == -669133640
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var116
                                                                                    )
                                                                                    == (465759664 ^ var116)) {
                                                                                var149 = 408398313 ^ var116;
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
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -734813368) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (560044799 ^ var116)) {
                                                    int var179 = 1825458253 ^ var116;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -782023335
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                            == (994262727 ^ var116)) {
                                                        var179 = 1312691561 ^ var116;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -149515720) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (901939419 ^ var116)) {
                                                int var161 = 1899863804 ^ var116;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -1343855702
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                        == (1692422236 ^ var116)) {
                                                    var161 = 823307101 ^ var116;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -1331644862
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                            == (741801190 ^ var116)) {
                                                        var161 = 1854522763 ^ var116;
                                                        throw new IOException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != 371726723) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (709604393 ^ var116)) {
                                            int var171 = 487835254 ^ var116;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -296922918
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1600286280 ^ var116)) {
                                                var171 = 1841538867 ^ var116;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -1386769024
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                        == (857051118 ^ var116)) {
                                                    var171 = 1456079961 ^ var116;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -531204688
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116)
                                                            == (780552493 ^ var116)) {
                                                        var171 = 453138995 ^ var116;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -1071253991) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != (1454144467 ^ var116));

                                int var148 = 1558599700 ^ var116;
                                throw new RuntimeException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -290551030) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (836112833 ^ var116)) {
                                    int var164 = 723188279 ^ var116;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == 1292830435
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1005069766 ^ var116)) {
                                        var164 = 58186507 ^ var116;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -1967945759) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1192886772 ^ var116)) {
                                int var166 = 2017417306 ^ var116;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -2083891711
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1919148487 ^ var116)) {
                                    var166 = 723722308 ^ var116;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -690231526) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (2091591672 ^ var116)) {
                            int var159 = 439624500 ^ var116;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == 188716458
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (800952035 ^ var116)) {
                                var159 = 1967353962 ^ var116;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != 1263693963) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (2087463954 ^ var116)) {
                        int var143 = 1629782080 ^ var116;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == 802607928
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (730494201 ^ var116)) {
                            var143 = 1535968017 ^ var116;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == 1381270393
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (408649673 ^ var116)) {
                                var143 = 1974776679 ^ var116;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -1809442991) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (774901380 ^ var116)) {
                    int var156 = 634660845 ^ var116;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -988259726
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1345582527 ^ var116)) {
                        var156 = 109722028 ^ var116;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == -1280552464
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) == (1190933427 ^ var116)) {
                            var156 = 640857694 ^ var116;
                            throw new IOException("double");
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != -550839837) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var116) != (2073304837 ^ var116));

            int var10000 = 1279345158 ^ var116;
            throw new IOException("double");
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public String[] getScriptFileNameList() {
        int var46;
        label333: {
            label334: {
                label307: {
                    label320: {
                        var46 = 1976708283 ^ 1579077254 ^ 2013158623;
                        label233:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -510265582) {
                            var46 ^= 183960671;
                            ScriptFileManager var1 = this;
                            File var10 = var1.f1544;
                            FilenameFilter var2 = (par0, par1) -> {
                                int var7x = 765478240 ^ 893974417 ^ 1657867174;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -775042373) {
                                    var7x = 141129175 ^ var7x;
                                    String var2x = par1;
                                    String var3x = vqjhualhtf(m1343(), var7x);
                                    return var2x.endsWith(var3x);
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) != -1836686333) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1764872408 ^ var7x)) {
                                        int var10000x = 1194557085 ^ var7x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == -775042373
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7x) == (1829752194 ^ var7x)) {
                                            var10000x = 1537133806 ^ var7x;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            };
                            File[] var11 = var10.listFiles(var2);
                            Object var12 = Objects.requireNonNull(var11);
                            Object[] var13 = (Object[])var12;
                            List var14 = Arrays.asList(var13);
                            List var6 = var14;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1238510102) {
                                break label320;
                            }

                            var46 ^= 477978407;
                            HashMap var15 = new HashMap();
                            HashMap var7 = var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1439116498) {
                                break label320;
                            }

                            var46 ^= 1479530719;

                            label348: {
                                label315: {
                                    IOException var10000;
                                    label301: {
                                        label300: {
                                            label299: {
                                                label298: {
                                                    label297: {
                                                        label296: {
                                                            Iterator var8;
                                                            try {
                                                                List var16 = var6;
                                                                Iterator var17 = var16.iterator();
                                                                var8 = var17;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                    != -1799755224) {
                                                                    break label320;
                                                                }

                                                                var46 ^= 540243902;
                                                            } catch (IOException var52) {
                                                                var10000 = var52;
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                                    case -2084451774:
                                                                        break label298;
                                                                    case -1799755224:
                                                                        break label296;
                                                                    case -1792911399:
                                                                        break label300;
                                                                    case -967924527:
                                                                        break label299;
                                                                    case 775385362:
                                                                        break label297;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }
                                                            }

                                                            label293:
                                                            while (true) {
                                                                try {
                                                                    Iterator var18 = var8;
                                                                    byte var19 = var18.hasNext();
                                                                    if (var19 == (849627899 ^ var46)) {
                                                                        break label315;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != -1792911399) {
                                                                        break label334;
                                                                    }

                                                                    var46 ^= 2002953433;
                                                                    Iterator var26 = var8;
                                                                    Object var27 = var26.next();
                                                                    File var28 = (File)var27;
                                                                    File var9 = var28;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != 775385362) {
                                                                        break label320;
                                                                    }

                                                                    var46 ^= 364828522;
                                                                    HashMap var29 = var7;
                                                                    File var39 = var9;
                                                                    File var3 = var9;
                                                                    Path var40 = var3.toPath();
                                                                    Class<BasicFileAttributes> var4 = BasicFileAttributes.class;
                                                                    byte var5 = (byte)(1350056264 ^ var46);
                                                                    LinkOption[] var42 = new LinkOption[var5];
                                                                    BasicFileAttributes var41 = Files.readAttributes(
                                                                        var40, var4, var42
                                                                    );
                                                                    Object var30 = var29.put(var39, var41);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != -2084451774) {
                                                                        break label233;
                                                                    }

                                                                    var46 ^= 1756491218;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                        != -967924527) {
                                                                        break label333;
                                                                    }
                                                                } catch (IOException var49) {
                                                                    var10000 = var49;
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                                        case -2084451774:
                                                                            break label298;
                                                                        case -1799755224:
                                                                            break label293;
                                                                        case -1792911399:
                                                                            break label300;
                                                                        case -967924527:
                                                                            break label299;
                                                                        case 775385362:
                                                                            break label297;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                var46 = 1327052226 ^ var46;

                                                                label290: {
                                                                    label289: {
                                                                        label288: {
                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var46
                                                                                    )
                                                                                    != 136627018) {
                                                                                    throw null;
                                                                                }
                                                                            } catch (IllegalAccessException var51) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var46
                                                                                )) {
                                                                                    case -1098446141:
                                                                                        break label289;
                                                                                    case 1777936443:
                                                                                        break label288;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            try {
                                                                                throw new IllegalAccessException();
                                                                            } catch (IllegalAccessException var50) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var46
                                                                                )) {
                                                                                    case -1098446141:
                                                                                        break label289;
                                                                                    case 1777936443:
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }
                                                                        }

                                                                        var46 = 36236548 ^ var46;
                                                                        break label290;
                                                                    }

                                                                    var46 = m1360(var46, 415705435);
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46)
                                                                    != 2025734171) {
                                                                    break label320;
                                                                }

                                                                var46 = m1360(var46, 1572045560);
                                                            }
                                                        }

                                                        var46 = m1360(var46, 2045904441);
                                                        break label301;
                                                    }

                                                    var46 ^= 782488926;
                                                    break label301;
                                                }

                                                var46 = m1360(var46, 991756852);
                                                break label301;
                                            }

                                            var46 ^= 1403842534;
                                            break label301;
                                        }

                                        var46 ^= 1505849735;
                                    }

                                    IOException var31 = var10000;
                                    IOException var43 = var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1529469923) {
                                        break label233;
                                    }

                                    var46 = 790354486 ^ var46;
                                    IOException var32 = var43;
                                    var32.printStackTrace();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 603392594) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 603392594) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (2079884849 ^ var46));

                                        int var58 = 1563056404 ^ var46;
                                        throw new RuntimeException("double");
                                    }

                                    var46 = 1400912149 ^ var46;
                                    break label348;
                                }

                                var46 = 1618388482 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1768462390) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1768462390) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (1891143482 ^ var46));

                                    int var69 = 1399517980 ^ var46;
                                    throw new RuntimeException("double");
                                }

                                label244:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var46)) {
                                        case 7928304:
                                            var46 ^= 282496403;
                                            break label244;
                                        case 720413892:
                                            break;
                                        case 792028353:
                                            break label244;
                                        case 1308984161:
                                        default:
                                            break label307;
                                    }
                                }

                                label206: {
                                    label205: {
                                        label204: {
                                            try {
                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var46) != 266878649) {
                                                    throw null;
                                                }
                                            } catch (RuntimeException var48) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                    case 270732114:
                                                        break label204;
                                                    case 903683697:
                                                        break label205;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }

                                            try {
                                                throw new RuntimeException();
                                            } catch (RuntimeException var47) {
                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var46)) {
                                                    case 270732114:
                                                        break;
                                                    case 903683697:
                                                        break label205;
                                                    default:
                                                        throw new IllegalAccessException("Error in hash");
                                                }
                                            }
                                        }

                                        var46 = 391784350 ^ var46;
                                        break label206;
                                    }

                                    var46 = 1944446266 ^ var46;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1426966622) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1098446141) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (900236020 ^ var46)) {
                                            int var66 = 1814329149 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1426966622
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1218136399 ^ var46)) {
                                                var66 = 539576917 ^ var46;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 903683697
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (43579581 ^ var46)) {
                                                    var66 = 569369519 ^ var46;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                var46 = 1117822635 ^ var46;
                            }

                            List var20 = var6;
                            HashMap var33 = var7;
                            ToLongFunction var34 = par1 -> {
                                int var10x = 511313672 ^ 1706219355 ^ 1657867174;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == -925966424) {
                                    var10x = 1114605158 ^ var10x;
                                    HashMap var2x = var33;
                                    File var3x = par1;
                                    Object var4x = var2x.get(var3x);
                                    BasicFileAttributes var5x = (BasicFileAttributes)var4x;
                                    FileTime var6x = var5x.lastModifiedTime();
                                    return var6x.toMillis();
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) != -925966424) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == (1002119279 ^ var10x)) {
                                        int var10000x = 788399375 ^ var10x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == -609031014
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10x) == (321592710 ^ var10x)) {
                                            var10000x = 942088088 ^ var10x;
                                            throw new RuntimeException();
                                        }
                                    }
                                }
                            };
                            Comparator var35 = Comparator.comparingLong(var34);
                            Comparator var36 = var35.reversed();
                            var20.sort(var36);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1074347272) {
                                var46 = 1953701362 ^ var46;
                                List var21 = var6;
                                Stream var22 = var21.stream();
                                Function var37 = File::getName;
                                Stream var23 = var22.map(var37);
                                IntFunction var38 = par0 -> {
                                    int var5x = 962529840 ^ 303714863 ^ 1657867174;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 1285725642) {
                                        var5x = 1788349867 ^ var5x;
                                        int var1x = par0;
                                        return new String[var1x];
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 409137297) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (252769724 ^ var5x)) {
                                            int var10000x = 1876848304 ^ var5x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == 1285725642
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (2002485540 ^ var5x)) {
                                                var10000x = 873288608 ^ var5x;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                };
                                Object[] var24 = var23.toArray(var38);
                                return (String[])var24;
                            }
                            break label307;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -510265582) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (638509325 ^ var46)) {
                                int var61 = 1276968441 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -2084451774
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1241618309 ^ var46)) {
                                    var61 = 580732558 ^ var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1529469923
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (247244422 ^ var46)) {
                                        var61 = 1905205436 ^ var46;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1238510102) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (895233766 ^ var46)) {
                            int var70 = 316044811 ^ var46;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -1799755224
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (180472032 ^ var46)) {
                                var70 = 519886976 ^ var46;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 2025734171
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (2084860248 ^ var46)) {
                                    var70 = 1721205748 ^ var46;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 775385362
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (536052233 ^ var46)) {
                                        var70 = 455578298 ^ var46;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 1439116498
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (241060779 ^ var46)) {
                                            var70 = 1644141343 ^ var46;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == 476982635
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (1777817913 ^ var46)) {
                                                var70 = 117491597 ^ var46;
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
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1074347272) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (462362895 ^ var46));

                int var65 = 276692331 ^ var46;
                throw new IOException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != -1792911399) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != (663772660 ^ var46));

            int var64 = 909453222 ^ var46;
            throw new IllegalAccessException("double");
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) != 1777936443) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (968128137 ^ var46)) {
                int var59 = 72363802 ^ var46;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == -967924527
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var46) == (491545469 ^ var46)) {
                    var59 = 1823839178 ^ var46;
                    throw new RuntimeException("double");
                }
            }
        }
    }

    public boolean processScriptData(File par0) {
        int var29;
        label171: {
            label161: {
                var29 = 1891950239 ^ 1030247921 ^ 2013158623;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -761873015) {
                    var29 ^= 1844135616;

                    C56 var5;
                    try {
                        File var3 = par0;
                        C56 var2 = new C56(var3);
                        var5 = var2;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1110668406) {
                            break label161;
                        }

                        var29 ^= 1347336896;
                    } catch (ScriptException var26) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                            case -1110668406:
                                var29 ^= 1663371204;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1528515159) {
                                    var29 ^= 1106846831;
                                    NotificationType var8 = NotificationType.WARNING;
                                    String var16 = vqjhualhtf(m1359(), var29);
                                    String var19 = var26.getMessage();
                                    float var4 = 10.0F;
                                    NotificationManager.post(var8, var16, var19, var4);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1423075629) {
                                        var29 = 333086518 ^ var29;
                                        return (boolean)((byte)(1723846124 ^ var29));
                                    }
                                }
                                break label161;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != 1069112712) {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1673206640) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (919957517 ^ var29)) {
                                int var34 = 1925401288 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 1069112712
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (345626169 ^ var29)) {
                                    var34 = 1754466098 ^ var29;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    var29 = 343914275 ^ var29;

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var29) != 98090194) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var25) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var29)) {
                            case -1673206640:
                                var29 = 172368511 ^ var29;
                                break;
                            case -1328362806:
                                var29 = 1339353012 ^ var29;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -831129752) {
                        break label171;
                    }

                    var29 = 370404229 ^ var29;
                    C56 var10 = var5;
                    HashMap var11 = var10.getEventHashMap();
                    byte var12 = var11.isEmpty();
                    if (var12 != (266163560 ^ var29)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 2129308480) {
                            var29 = 321435810 ^ var29;
                            NotificationType var13 = NotificationType.WARNING;
                            String var17 = vqjhualhtf(m1357(), var29);
                            String var20 = vqjhualhtf(m1358(), var29);
                            float var21 = 10.0F;
                            NotificationManager.post(var13, var17, var20, var21);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -407933360) {
                                var29 = 1012724109 ^ var29;
                                return (boolean)((byte)(547953735 ^ var29));
                            }
                            break label171;
                        }
                        break label161;
                    }

                    label150:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var29)) {
                            case 247257764:
                                var29 ^= 1938947252;
                                return (boolean)((byte)(2085399005 ^ var29));
                            case 363284779:
                                return (boolean)((byte)(2085399005 ^ var29));
                            case 377964997:
                                break;
                            case 510604708:
                            default:
                                break label150;
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -761873015) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1449690264 ^ var29)) {
                        int var10000 = 1016191532 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 88662585
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1503262236 ^ var29)) {
                            var10000 = 1041214866 ^ var29;
                            throw new IOException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -1423075629) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (460818249 ^ var29)) {
                    int var36 = 875963671 ^ var29;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -496677149
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (573595024 ^ var29)) {
                        var36 = 1762312393 ^ var29;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1110668406
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (359397126 ^ var29)) {
                            var36 = 1626754432 ^ var29;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -1528515159
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1306974163 ^ var29)) {
                                var36 = 1100520776 ^ var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == 2129308480
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1587423274 ^ var29)) {
                                    var36 = 1629056826 ^ var29;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) != -407933360) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (617533253 ^ var29)) {
                int var32 = 1002647388 ^ var29;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == -831129752
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var29) == (1796053201 ^ var29)) {
                    var32 = 1046255625 ^ var29;
                    throw new IllegalAccessException("double");
                }
            }
        }
    }

    public File getScriptDirectory() {
        int var5 = 1771780382 ^ 469791355 ^ 2013158623;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 321437136) {
            var5 = 1712004519 ^ var5;
            ScriptFileManager var1 = this;
            return var1.f1544;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 594563307) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (942315743 ^ var5)) {
                int var10000 = 2147213381 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 321437136
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1673755155 ^ var5)) {
                    var10000 = 2040415314 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public List<C56> getScripts() {
        int var5 = 743108217 ^ 192944149 ^ 2013158623;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2119871078) {
            var5 = 1750334907 ^ var5;
            ScriptFileManager var1 = this;
            return var1.f1545;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2119871078) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (191440431 ^ var5)) {
                int var10000 = 1974428191 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1019561919
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1648265139 ^ var5)) {
                    var10000 = 1462192272 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    static {
        f1549[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1549[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1549[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1549[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1549[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1549[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1549[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1549[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1549[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1549[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1549[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1549[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1549[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1549[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1549[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1549[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1549[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1549[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1549[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(-8973099693417098649L).nextInt();
        f1546 = 483250787 ^ var3;
    }

    public static String vqjhualhtf(byte[] par0, int par1) {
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
            byte[] var27 = f1548;
            int var31 = var7;
            byte[] var34 = f1548;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1342() {
        return new byte[]{
            13,
            124,
            53,
            76,
            11,
            58,
            36,
            63,
            24,
            102,
            39,
            66,
            43,
            117,
            41,
            109,
            82,
            67,
            8,
            18,
            85,
            31,
            44,
            112,
            67,
            69,
            106,
            53,
            14,
            39,
            74,
            14,
            114,
            65,
            82,
            96,
            34,
            30,
            12
        };
    }

    private static byte[] m1343() {
        return new byte[]{-62, -70, 4, 85, 51, 105, 19, 116};
    }

    private static byte[] m1344() {
        return new byte[]{-62, -79, 0, 91, 61, 101, 29, 123};
    }

    private static byte[] m1345() {
        return new byte[]{
            -63,
            -78,
            4,
            59,
            57,
            106,
            21,
            100,
            45,
            59,
            21,
            22,
            26,
            32,
            27,
            124,
            99,
            5,
            61,
            76,
            103,
            14,
            29,
            45,
            113,
            27,
            91,
            102,
            59,
            114,
            120,
            31,
            67,
            3,
            96,
            50,
            19,
            94,
            57,
            85,
            78,
            116,
            125,
            78,
            8,
            53,
            14,
            -115,
            83,
            122
        };
    }

    private static byte[] m1346() {
        return new byte[]{
            -63,
            -78,
            4,
            62,
            57,
            99,
            21,
            104,
            45,
            52,
            21,
            24,
            26,
            100,
            27,
            63,
            99,
            25,
            61,
            66,
            103,
            90,
            29,
            97,
            113,
            18,
            91,
            104,
            59,
            100,
            120,
            31,
            67,
            29,
            96,
            62,
            19,
            94,
            57,
            89,
            78,
            36,
            125,
            83,
            8,
            123,
            14,
            76,
            83,
            121,
            112,
            104,
            68,
            117,
            95,
            2,
            114,
            78,
            39,
            13,
            45,
            114,
            65,
            28,
            119,
            117
        };
    }

    private static byte[] m1347() {
        return new byte[]{
            -53,
            -78,
            6,
            45,
            62,
            108,
            23,
            123,
            40,
            55,
            22,
            1,
            25,
            52,
            28,
            126,
            100,
            62,
            48,
            66,
            102,
            67,
            25,
            36,
            112,
            20,
            90,
            104,
            63,
            102
        };
    }

    private static byte[] m1348() {
        return new byte[]{
            -53,
            -78,
            6,
            50,
            62,
            96,
            23,
            106,
            40,
            63,
            22,
            29,
            25,
            96,
            28,
            45,
            100,
            16,
            48,
            81,
            102,
            68,
            25,
            53,
            112,
            7,
            90,
            126,
            63,
            52,
            120,
            87,
            71,
            29,
            100,
            49,
            26,
            75,
            63,
            90,
            73,
            100
        };
    }

    private static byte[] m1349() {
        return new byte[0];
    }

    private static byte[] m1350() {
        return new byte[]{
            -62,
            -75,
            0,
            83,
            59,
            75,
            28,
            107,
            47,
            57,
            22,
            24,
            30,
            39,
            25,
            62,
            106,
            86,
            63,
            80,
            100,
            70,
            25,
            103,
            115,
            30,
            82,
            111,
            57,
            112,
            123,
            92,
            71,
            95
        };
    }

    private static byte[] m1351() {
        return new byte[]{-63, -80, 12, 116};
    }

    private static byte[] m1352() {
        return new byte[0];
    }

    private static byte[] m1353() {
        return new byte[]{-63, -80, 12, 69, 63, 106, 19, 113, 47, 53, 20, 23, 30, 127};
    }

    private static byte[] m1354() {
        return new byte[]{-63, -80, 12, -34, 63, 99};
    }

    private static byte[] m1355() {
        return new byte[]{-63, -80, 12, -34, 63, 125};
    }

    private static byte[] m1356() {
        return new byte[]{-63, -80, 12, 115};
    }

    private static byte[] m1357() {
        return new byte[]{-57, -69, 0, 49, 60, 113, 22, 121, 42, 61, 31, 5};
    }

    private static byte[] m1358() {
        return new byte[]{
            -57,
            -69,
            0,
            45,
            60,
            108,
            22,
            126,
            42,
            114,
            31,
            20,
            19,
            35,
            16,
            49,
            102,
            31,
            60,
            69,
            96,
            83,
            27,
            105,
            113,
            4,
            88,
            113,
            54,
            126,
            114,
            86,
            75,
            18,
            102,
            54,
            22,
            6,
            57,
            80,
            75,
            97,
            126,
            79,
            8,
            100,
            7,
            84,
            94,
            48,
            123,
            106,
            65,
            120,
            89,
            24,
            118,
            89,
            37,
            28,
            45,
            108,
            66,
            4
        };
    }

    private static byte[] m1359() {
        return new byte[]{-62, -70, 3, 48, 62, 113, 29, 124, 33, 61, 22, 9};
    }

    private static int m1360(int par0, int par1) {
        return par0 ^ par1;
    }
}
