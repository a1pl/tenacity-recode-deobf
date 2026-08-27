package dev.tenacity.commands.impl;
import dev.tenacity.Client;

import dev.tenacity.ui.sidegui.utils.CloudDataAPI;
import dev.tenacity.ui.sidegui.panels.scriptpanel.ScriptPanel;
import dev.tenacity.commands.Command;
import dev.tenacity.config.ConfigManager;
import dev.tenacity.ui.sidegui.SideGUI;
import dev.tenacity.utils.misc.Multithreading;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Random;
import net.minecraft.client.Minecraft;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class LoadCommand extends Command {
    private static int f175;
    private transient int f176;
    private static String f177 = ByteBuffer.wrap(m153()).asCharBuffer().toString();
    private static String[] f178 = new String[13];

    public LoadCommand() {
        super("load", "Loads a script or config from the cloud.", ".load <share code>", new String[var5]);
        int var9 = 163127775 ^ 1496314507;
        
        String var2 = "load";
        String var3 = "Loads a script or config from the cloud.";
        String var4 = ".load <share code>";
        byte var5 = 0;
        String[] var6 = new String[var5];
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                case 203712996:
                    var9 = 747062730 ^ var9;
                case 2094420081:
                    var9 = 79174562 ^ 1403189695 ^ Integer.parseInt("722171011");
                    this.f176 = 907431850 ^ f175;
                    var9 = m154(var9, 1091842913);
                    var9 = 1486296894 ^ var9;
                    return;
                case 638328631:
                    break;
                case 1863324504:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public void execute(String[] par0) {
        int var15 = 1768433187 ^ 1916332341 ^ 496120470;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 907537408) {
            var15 = 61856145 ^ var15;
            String[] var2 = par0;
            int var5 = var2.length;
            byte var3 = (byte)(91038736 ^ var15);
            if (var5 == var3) {
                var15 = m154(var15, 2053263427);
                String[] var6 = par0;
                byte var11 = (byte)(2131719250 ^ var15);
                String var7 = var6[var11];
                String var4 = var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -126115181) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -126115181) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1168287406 ^ var15));

                    int var30 = 667181761 ^ var15;
                    throw new IOException("double");
                }

                var15 = 1300904193 ^ var15;
                LoadCommand var8 = this;
                String var12 = var4;
                Runnable var9 = () -> {
                    int var64;
                    label384: {
                        label340: {
                            label379: {
                                label338: {
                                    var64 = 29046703 ^ 1831772363 ^ 496120470;
                                    label337:
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -2009256045) {
                                        var64 = 1339472388 ^ var64;
                                        LoadCommand var2x = this;
                                        String var3x = eegfmgiiik(m147(), var64);
                                        var2x.sendChatWithPrefix(var3x);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -158793807) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -158793807) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1007338708 ^ var64));

                                            int var104 = 891658380 ^ var64;
                                            throw new RuntimeException("double");
                                        }

                                        var64 = 1016821174 ^ var64;
                                        String var11x = var12;
                                        JsonObject var12x = CloudDataAPI.getData(var11x);
                                        JsonObject var5x = var12x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 307450368) {
                                            var64 = 1169620514 ^ var64;
                                            JsonObject var13 = var5x;
                                            if (var13 == null) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1071948562) {
                                                    var64 = 440543674 ^ var64;
                                                    LoadCommand var14 = this;
                                                    String var39 = eegfmgiiik(m146(), var64);
                                                    var14.sendChatError(var39);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -302649662) {
                                                        var64 = 292784255 ^ var64;
                                                        return;
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -302649662) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (214566669 ^ var64)
                                                    );

                                                    int var103 = 862121761 ^ var64;
                                                    throw new IOException("double");
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1071948562) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (899630178 ^ var64)
                                                );

                                                int var102 = 1344809394 ^ var64;
                                                throw new IllegalAccessException("double");
                                            }

                                            var64 = 1994140041 ^ var64;
                                            JsonObject var15x = var5x;
                                            String var40 = eegfmgiiik(m143(), var64);
                                            JsonElement var16x = var15x.get(var40);
                                            String var17x = var16x.getAsString();
                                            String var41 = eegfmgiiik(m144(), var64);
                                            String[] var18x = var17x.split(var41);
                                            String[] var6x = var18x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1996099751) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1996099751) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (810509603 ^ var64)
                                                );

                                                int var101 = 532488869 ^ var64;
                                                throw new IllegalAccessException("double");
                                            }

                                            var64 = 604091911 ^ var64;
                                            JsonObject var19x = var5x;
                                            String var42 = eegfmgiiik(m148(), var64);
                                            JsonElement var20x = var19x.get(var42);
                                            String var21x = var20x.getAsString();
                                            String var7x = var21x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1459069088) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1459069088) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (256751243 ^ var64)
                                                );

                                                int var100 = 1765666848 ^ var64;
                                                throw new IOException("double");
                                            }

                                            var64 = 463990783 ^ var64;
                                            String[] var22x = var6x;
                                            byte var43 = (byte)(243721234 ^ var64);
                                            String var23x = var22x[var43];
                                            String var44 = eegfmgiiik(m142(), var64);
                                            byte var24x = (byte)((var23x.equals(var44)) ? 1 : 0);
                                            byte var8x = var24x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1949769880) {
                                                break label338;
                                            }

                                            var64 = 1157953078 ^ var64;
                                            JsonObject var25x = var5x;
                                            String var45 = eegfmgiiik(m140(), var64);
                                            JsonElement var26x = var25x.get(var45);
                                            String var27x = var26x.getAsString();
                                            String var9x = var27x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1544589610) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1544589610) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1300868937 ^ var64)
                                                );

                                                int var98 = 52859650 ^ var64;
                                                throw new IOException("double");
                                            }

                                            var64 = 769963927 ^ var64;
                                            byte var28x = var8x;
                                            if (var28x == (1718003122 ^ var64)) {
                                                var64 = 686098506 ^ var64;
                                                Client var34 = Client.INSTANCE;
                                                ConfigManager var35 = var34.getConfigManager();
                                                String var47 = var9x;
                                                byte var56 = (byte)(1317252600 ^ var64);
                                                byte var36 = (byte)((var35.loadConfig(var47, (var56 != 0))) ? 1 : 0);
                                                if (var36 == (1317252600 ^ var64)) {
                                                    var64 = m154(var64, 1839817610);
                                                    LoadCommand var38 = this;
                                                    String var49 = eegfmgiiik(m145(), var64);
                                                    var38.sendChatError(var49);
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 425096081) {
                                                        var64 = 1259145426 ^ var64;
                                                        return;
                                                    }
                                                    break label379;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1948086210) {
                                                    break label340;
                                                }

                                                var64 ^= 1346335985;
                                                LoadCommand var37 = this;
                                                String var48 = eegfmgiiik(m141(), var64);
                                                var37.sendChatWithPrefix(var48);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -169424824) {
                                                    label316:
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                            case 193854013:
                                                                var64 ^= 585689840;
                                                                break label316;
                                                            case 721688584:
                                                            default:
                                                                break label384;
                                                            case 745353277:
                                                                break;
                                                            case 2144965789:
                                                                break label316;
                                                        }
                                                    }

                                                    try {
                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var64) != 81991910) {
                                                            throw null;
                                                        }

                                                        throw new IllegalAccessException();
                                                    } catch (IllegalAccessException var66) {
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                            case -492724279:
                                                                var64 = m154(var64, 1734656745);
                                                                break;
                                                            case -10459166:
                                                                var64 = 81591788 ^ var64;
                                                                break;
                                                            default:
                                                                throw new IOException("Error in hash");
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -645429118) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        != -645429118
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    != (854701768 ^ var64)
                                                            );

                                                            int var94 = 1664595084 ^ var64;
                                                            throw new RuntimeException("double");
                                                        }
                                                    }

                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                            case 11438143:
                                                                var64 = 857159600 ^ var64;
                                                                return;
                                                            case 524964489:
                                                            default:
                                                                break label338;
                                                            case 1670555952:
                                                                break;
                                                            case 2049858822:
                                                                return;
                                                        }
                                                    }
                                                }
                                                break label337;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 859123091) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 859123091) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (1290315385 ^ var64)
                                                );

                                                int var89 = 1846426743 ^ var64;
                                                throw new IllegalAccessException("double");
                                            }

                                            var64 = 285057484 ^ var64;
                                            StringBuilder var4x = new StringBuilder();
                                            Minecraft var57 = Minecraft.getMinecraft();
                                            File var58 = var57.mcDataDir;
                                            StringBuilder var50 = var4x.append(var58);
                                            String var59 = eegfmgiiik(m149(), var64);
                                            StringBuilder var51 = var50.append(var59);
                                            String var60 = var7x;
                                            StringBuilder var52 = var51.append(var60);
                                            String var61 = eegfmgiiik(m150(), var64);
                                            StringBuilder var53 = var52.append(var61);
                                            String var54 = var53.toString();
                                            File var29x = new File(var54);
                                            File var10x = var29x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -1260903437) {
                                                var64 = 1225401410 ^ var64;
                                                LoadCommand var30x = this;
                                                File var46 = var10x;
                                                String var55 = var9x;
                                                var30x.downloadScriptToFile(var46, var55);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -58129951) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -58129951) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            != (1206206799 ^ var64)
                                                    );

                                                    int var88 = 345113230 ^ var64;
                                                    throw new IllegalAccessException("double");
                                                }

                                                var64 = 1382829066 ^ var64;
                                                Client var31 = Client.INSTANCE;
                                                SideGUI var32 = var31.getSideGui();
                                                ScriptPanel var33 = var32.getScriptPanel();
                                                var33.refresh();
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1877696947) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1985679193) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            == (1905318492 ^ var64)) {
                                                            int var85 = 647474897 ^ var64;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1718201658
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                    == (1490590367 ^ var64)) {
                                                                var85 = 201967946 ^ var64;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == 1877696947
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                                        == (1997804707 ^ var64)) {
                                                                    var85 = 125476159 ^ var64;
                                                                    throw new IOException();
                                                                }
                                                            }
                                                        }
                                                    }
                                                }

                                                var64 = 1489449267 ^ var64;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1445795799) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1445795799) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var64)
                                                            != (1815071946 ^ var64)
                                                    );

                                                    int var84 = 1924505991 ^ var64;
                                                    throw new IOException("double");
                                                }

                                                label298:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                        case 20424163:
                                                            break label298;
                                                        case 119611651:
                                                            var64 ^= 379975783;
                                                            break label298;
                                                        case 291464536:
                                                            break;
                                                        case 821942886:
                                                        default:
                                                            break label379;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var64) != 84243442) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var65) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var64)) {
                                                        case 486353681:
                                                            var64 = m154(var64, 1931258115);
                                                            break;
                                                        case 1985679193:
                                                            var64 = m154(var64, 2118675850);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -2078776566) {
                                                    break label384;
                                                }

                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var64)) {
                                                        case 201176952:
                                                            var64 = 950323905 ^ var64;
                                                            return;
                                                        case 687744017:
                                                            return;
                                                        case 2007445087:
                                                        default:
                                                            break label340;
                                                        case 2137869547:
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -1260903437) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (944311985 ^ var64)) {
                                                int var10000x = 380787574 ^ var64;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 307450368
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1528142955 ^ var64)
                                                    )
                                                 {
                                                    var10000x = 1783677030 ^ var64;
                                                    throw new IOException("double");
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -169424824) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (2139868361 ^ var64)) {
                                            int var90 = 209727726 ^ var64;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == -2009256045
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1676465100 ^ var64)) {
                                                var90 = 735155333 ^ var64;
                                                throw new IOException("double");
                                            }
                                        }
                                    }
                                }

                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1949769880) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (799702445 ^ var64));

                                int var99 = 214046942 ^ var64;
                                throw new IllegalAccessException("double");
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 425096081) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (287293007 ^ var64)) {
                                    int var96 = 1837358340 ^ var64;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 1094595843
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (403755247 ^ var64)) {
                                        var96 = 818825656 ^ var64;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != 1948086210) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != (247785625 ^ var64));

                        int var95 = 571923075 ^ var64;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) != -2078776566) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (1451820521 ^ var64)) {
                            int var92 = 1542712448 ^ var64;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == 486353681
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var64) == (919132957 ^ var64)) {
                                var92 = 1419577669 ^ var64;
                                throw new IOException("double");
                            }
                        }
                    }
                };
                Multithreading.runAsync(var9);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -1809159527) {
                    var15 = 1274150587 ^ var15;
                    return;
                }
            } else {
                label132: {
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 728309896) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 728309896) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1075507208 ^ var15));

                        int var25 = 919354774 ^ var15;
                        throw new RuntimeException("double");
                    }

                    var15 = 1584989956 ^ var15;
                    LoadCommand var10 = this;
                    var10.usage();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -660531030) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -660531030) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (558019766 ^ var15));

                        int var24 = 1748646990 ^ var15;
                        throw new RuntimeException("double");
                    }

                    label118:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                            case 7821548:
                                var15 ^= 368510009;
                            case 815734026:
                                break label118;
                            case 870911716:
                            default:
                                break label132;
                            case 1389239294:
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var15) != 148395270) {
                            throw null;
                        }

                        throw new IllegalAccessException();
                    } catch (IllegalAccessException var16) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var15)) {
                            case -67400733:
                                var15 = m154(var15, 405164534);
                                break;
                            case 1998141794:
                                var15 = 700057510 ^ var15;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 986252371) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 986252371) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (1750557027 ^ var15));

                            int var23 = 2108739402 ^ var15;
                            throw new IOException("double");
                        }

                        var15 = 506303330 ^ var15;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != -1809159527) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1896641112 ^ var15)) {
                    int var26 = 25346804 ^ var15;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -67400733
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1542766425 ^ var15)) {
                        var26 = 96864324 ^ var15;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == -878338237
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1452600988 ^ var15)) {
                            var26 = 1409897635 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1998141794
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2135128795 ^ var15)) {
                                var26 = 1859427562 ^ var15;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 907537408) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (173861323 ^ var15));

            int var10000 = 2127997806 ^ var15;
            throw new IOException("double");
        }
    }

    public void downloadScriptToFile(File par0, String par1) {
        int var35;
        label135: {
            label134: {
                var35 = 2060322109 ^ 1440925822 ^ 496120470;
                label133:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1778909527) {
                    var35 ^= 1194871800;

                    try {
                        File var3 = par0;
                        Path var7 = var3.toPath();
                        String var4 = par1;
                        Charset var5 = StandardCharsets.UTF_8;
                        byte[] var13 = var4.getBytes(var5);
                        byte var22 = (byte)(1971762221 ^ var35);
                        OpenOption[] var23 = new OpenOption[var22];
                        Path var8 = Files.write(var7, var13, var23);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1405771413) {
                            break label134;
                        }

                        var35 ^= 988921752;
                        LoadCommand var9 = this;
                        StringBuilder var14 = new StringBuilder();
                        String var24 = eegfmgiiik(m151(), var35);
                        StringBuilder var15 = var14.append(var24);
                        File var25 = par0;
                        String var26 = var25.getPath();
                        StringBuilder var16 = var15.append(var26);
                        String var17 = var16.toString();
                        var9.sendChatWithPrefix(var17);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 2075680170) {
                            break label133;
                        }

                        var35 ^= 934651996;
                    } catch (IOException var34) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                            case -1405771413:
                                var35 = 283248607 ^ var35;
                                break;
                            case 2075680170:
                                var35 = 705935431 ^ var35;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 723885971) {
                            break label135;
                        }

                        var35 = 681657233 ^ var35;
                        var34.printStackTrace();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1848607514) {
                            var35 = 1637958284 ^ var35;
                            LoadCommand var12 = this;
                            StringBuilder var18 = new StringBuilder();
                            String var27 = eegfmgiiik(m152(), var35);
                            StringBuilder var19 = var18.append(var27);
                            File var28 = par0;
                            String var29 = var28.getAbsolutePath();
                            StringBuilder var20 = var19.append(var29);
                            String var21 = var20.toString();
                            var12.sendChatError(var21);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1663407993) {
                                var35 = 1733327989 ^ var35;
                                return;
                            }
                            break label135;
                        }
                        break label133;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -971694261) {
                        var35 = 1698376731 ^ var35;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var35) != 169057053) {
                                throw null;
                            }

                            throw new RuntimeException();
                        } catch (RuntimeException var33) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var35)) {
                                case -271810672:
                                    var35 = m154(var35, 198395983);
                                    break;
                                case 1528785914:
                                    var35 = 1565076162 ^ var35;
                                    break;
                                default:
                                    throw new IllegalAccessException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1319748120) {
                            while (true) {
                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var35)) {
                                    case 183694548:
                                        var35 = 1562249511 ^ var35;
                                        return;
                                    case 548055698:
                                    default:
                                        break label134;
                                    case 770299096:
                                        return;
                                    case 1291288858:
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -1319748120) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (386475741 ^ var35)) {
                        int var41 = 219590176 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -971694261
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (369035584 ^ var35)) {
                            var41 = 1806202316 ^ var35;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1848607514
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1760589793 ^ var35)) {
                                var41 = 159886126 ^ var35;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1778909527
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1648251987 ^ var35)) {
                                    var41 = 1709399051 ^ var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 2075680170
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1562590513 ^ var35)) {
                                        var41 = 903620563 ^ var35;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != -271810672) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (839719878 ^ var35)) {
                    int var46 = 508043533 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1504081106
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (913845233 ^ var35)) {
                        var46 = 1821190700 ^ var35;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == -1405771413
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (530265889 ^ var35)) {
                            var46 = 717858150 ^ var35;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) != 723885971) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1878839715 ^ var35)) {
                int var10000 = 1766048033 ^ var35;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1528785914
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (1958260160 ^ var35)) {
                    var10000 = 2025117050 ^ var35;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == 1663407993
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var35) == (396316476 ^ var35)) {
                        var10000 = 731704983 ^ var35;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    static {
        f178[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f178[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f178[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f178[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f178[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f178[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f178[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f178[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f178[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f178[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f178[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f178[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f178[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(2968785455117277463L).nextInt();
        f175 = -1773542439 ^ var3;
    }

    public static String eegfmgiiik(byte[] par0, int par1) {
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
        String var29 = f177;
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

    private static byte[] m140() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 0};
    }

    private static byte[] m141() {
        return new byte[]{0, 0, 0, 27, 0, 0, 0, 4};
    }

    private static byte[] m142() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 31};
    }

    private static byte[] m143() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, 35};
    }

    private static byte[] m144() {
        return new byte[]{0, 0, 0, 1, 0, 0, 0, 39};
    }

    private static byte[] m145() {
        return new byte[]{0, 0, 0, 44, 0, 0, 0, 40};
    }

    private static byte[] m146() {
        return new byte[]{0, 0, 0, 27, 0, 0, 0, 84};
    }

    private static byte[] m147() {
        return new byte[]{0, 0, 0, 42, 0, 0, 0, 111};
    }

    private static byte[] m148() {
        return new byte[]{0, 0, 0, 4, 0, 0, 0, -103};
    }

    private static byte[] m149() {
        return new byte[]{0, 0, 0, 18, 0, 0, 0, -99};
    }

    private static byte[] m150() {
        return new byte[]{0, 0, 0, 3, 0, 0, 0, -81};
    }

    private static byte[] m151() {
        return new byte[]{0, 0, 0, 21, 0, 0, 0, -78};
    }

    private static byte[] m152() {
        return new byte[]{0, 0, 0, 29, 0, 0, 0, -57};
    }

    private static byte[] m153() {
        return new byte[]{
            49,
            80,
            54,
            89,
            56,
            85,
            53,
            76,
            53,
            114,
            53,
            89,
            57,
            92,
            56,
            86,
            57,
            92,
            49,
            82,
            54,
            25,
            50,
            84,
            48,
            86,
            53,
            80,
            53,
            82,
            57,
            87,
            56,
            84,
            57,
            21,
            49,
            70,
            54,
            76,
            50,
            91,
            48,
            90,
            53,
            84,
            53,
            69,
            57,
            65,
            56,
            86,
            57,
            64,
            49,
            89,
            54,
            85,
            50,
            65,
            48,
            24,
            50,
            64,
            51,
            69,
            50,
            68,
            50,
            86,
            56,
            95,
            52,
            87,
            50,
            77,
            51,
            84,
            56,
            8,
            53,
            109,
            48,
            88,
            48,
            82,
            57,
            18,
            50,
            90,
            57,
            94,
            48,
            92,
            55,
            80,
            50,
            92,
            53,
            92,
            48,
            16,
            48,
            84,
            57,
            93,
            50,
            91,
            57,
            86,
            48,
            89,
            55,
            94,
            50,
            18,
            53,
            93,
            48,
            89,
            48,
            83,
            57,
            18,
            50,
            91,
            57,
            95,
            48,
            68,
            55,
            25,
            50,
            94,
            53,
            86,
            48,
            81,
            48,
            83,
            57,
            18,
            50,
            70,
            57,
            69,
            48,
            83,
            55,
            90,
            50,
            87,
            53,
            74,
            48,
            67,
            48,
            81,
            57,
            71,
            50,
            89,
            57,
            92,
            48,
            73,
            55,
            24,
            49,
            97,
            55,
            90,
            55,
            93,
            49,
            21,
            50,
            75,
            49,
            93,
            55,
            83,
            55,
            74,
            49,
            80,
            50,
            24,
            49,
            86,
            55,
            93,
            55,
            92,
            49,
            80,
            50,
            24,
            49,
            66,
            55,
            83,
            55,
            75,
            49,
            21,
            50,
            81,
            49,
            91,
            55,
            68,
            55,
            89,
            49,
            89,
            50,
            81,
            49,
            81,
            55,
            19,
            49,
            124,
            53,
            92,
            56,
            88,
            50,
            81,
            57,
            81,
            49,
            94,
            53,
            84,
            56,
            25,
            50,
            70,
            57,
            91,
            49,
            66,
            53,
            90,
            56,
            73,
            50,
            65,
            57,
            24,
            49,
            95,
            53,
            65,
            56,
            25,
            50,
            86,
            57,
            87,
            49,
            94,
            53,
            85,
            56,
            80,
            50,
            82,
            57,
            24,
            49,
            86,
            53,
            65,
            56,
            86,
            50,
            88,
            57,
            24,
            49,
            68,
            53,
            91,
            56,
            92,
            50,
            21,
            57,
            91,
            49,
            92,
            53,
            92,
            56,
            76,
            50,
            81,
            57,
            22,
            49,
            30,
            53,
            29,
            51,
            91,
            52,
            85,
            56,
            90,
            50,
            82,
            49,
            22,
            56,
            109,
            56,
            82,
            48,
            89,
            49,
            89,
            49,
            90,
            56,
            80,
            56,
            67,
            48,
            78,
            49,
            23,
            49,
            106,
            56,
            90,
            56,
            69,
            48,
            94,
            49,
            72,
            49,
            77,
            56,
            74,
            56,
            24,
            49,
            23,
            56,
            83,
            56,
            68,
            49,
            96,
            51,
            80,
            50,
            66,
            49,
            81,
            52,
            69,
            49,
            71,
            51,
            19,
            50,
            84,
            49,
            87,
            52,
            66,
            49,
            93,
            51,
            95,
            50,
            95,
            49,
            89,
            52,
            81,
            49,
            86,
            51,
            87,
            50,
            16,
            49,
            76,
            52,
            90,
            49,
            19,
            55,
            119,
            52,
            88,
            57,
            67,
            57,
            93,
            49,
            83,
            52,
            20,
            55,
            87,
            54,
            86,
            49,
            69,
            55,
            20,
            52,
            83,
            57,
            89,
            57,
            70,
            49,
            89,
            52,
            88,
            55,
            86,
            54,
            88,
            49,
            85,
            55,
            20,
            52,
            68,
            57,
            85,
            57,
            67,
            49,
            94,
            52,
            68,
            55,
            77,
            54,
            25,
            49,
            69,
            55,
            91,
            52,
            23
        };
    }

    private static int m154(int par0, int par1) {
        return par1 ^ par0;
    }
}
