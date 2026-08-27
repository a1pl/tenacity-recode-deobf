package dev.tenacity.ui.sidegui.utils;
import dev.tenacity.Client;

import dev.tenacity.ui.sidegui.utils.ConfigCloudData;
import dev.tenacity.ui.sidegui.utils.ScriptCloudData;
import dev.tenacity.ui.sidegui.utils.Votes;
import dev.tenacity.ui.sidegui.utils.CloudDataAPI;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.utils.client.ReleaseType;
import dev.tenacity.ui.sidegui.SideGUI;
import dev.tenacity.ui.sidegui.utils.CloudDataUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class CloudDataManager {
    private List<ConfigCloudData> f102;
    private List<ScriptCloudData> f103;
    private boolean f104;
    private Map<String, Votes> f105;
    private Map<String, Boolean> f106;
    private boolean f107;
    private static int f108;
    private transient int f109;
    private static byte[] f110 = m94();
    private static String[] f111 = new String[13];

    public CloudDataManager() {
        super();
        int var16 = 1377463656 ^ 1236778417;
        
        
        var16 = m120(var16, 1887308386);
        var16 = 326784903 ^ 555651711 ^ Integer.parseInt("1505173315");
        this.f109 = 1975484911 ^ f108;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var16)) {
                case 15342617:
                    var16 ^= 404401678;
                case 2101663268:
                    var16 = 2119586795 ^ var16;
                    CloudDataManager var3 = this;
                    ArrayList var2 = new ArrayList();
                    var3.f102 = var2;
                    var16 = 329237570 ^ var16;
                    CloudDataManager var4 = this;
                    ArrayList var9 = new ArrayList();
                    var4.f103 = var9;
                    var16 = 2004830891 ^ var16;
                    CloudDataManager var5 = this;
                    boolean var10 = false;
                    var5.f104 = var10;
                    var16 = 2108344973 ^ var16;
                    CloudDataManager var6 = this;
                    HashMap var11 = new HashMap();
                    var6.f105 = var11;
                    var16 = 1356676009 ^ var16;
                    CloudDataManager var7 = this;
                    HashMap var12 = new HashMap();
                    var7.f106 = var12;
                    var16 = 459034751 ^ var16;
                    CloudDataManager var8 = this;
                    boolean var13 = false;
                    var8.f107 = var13;
                    return;
                case 831112145:
                    break;
                case 1088223717:
                default:
                    throw new IOException();
            }
        }
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public void refreshData() {
        int var124;
        label1200: {
            label1138: {
                label1201: {
                    label1136: {
                        label1202: {
                            label1134: {
                                label1203: {
                                    label1132: {
                                        label1131: {
                                            label1130: {
                                                label1204: {
                                                    label1128: {
                                                        label1127: {
                                                            label1205: {
                                                                label1206: {
                                                                    label1207: {
                                                                        label1123: {
                                                                            label1208: {
                                                                                label1209: {
                                                                                    label1120: {
                                                                                        label1119: {
                                                                                            label1164: {
                                                                                                var124 = 333165639
                                                                                                    ^ 1074120548
                                                                                                    ^ 175368455;
                                                                                                label713:
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var124
                                                                                                    )
                                                                                                    == -848506590) {
                                                                                                    var124 ^= 1681211915;
                                                                                                    CloudDataManager var1 = this;
                                                                                                    byte var2 = (byte)(
                                                                                                        1033426990
                                                                                                            ^ var124
                                                                                                    );
                                                                                                    var1.f104 = (var2 != 0);
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        != -322518663) {
                                                                                                        break label1164;
                                                                                                    }

                                                                                                    var124 ^= 577644307;

                                                                                                    Throwable var10000;
                                                                                                    label1149: {
                                                                                                        JsonArray var11;
                                                                                                        label1114: {
                                                                                                            label1113: {
                                                                                                                label1112: {
                                                                                                                    label1111: {
                                                                                                                        label1110: {
                                                                                                                            label1109: {
                                                                                                                                label1108: {
                                                                                                                                    label1107: {
                                                                                                                                        label1106: {
                                                                                                                                            label1105: {
                                                                                                                                                label1104: {
                                                                                                                                                    try {
                                                                                                                                                        Client var26 = Client.INSTANCE;
                                                                                                                                                        SideGUI var27 = var26.getSideGui();
                                                                                                                                                        List var28 = var27.getTooltips();
                                                                                                                                                        var28.clear();
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            != -4720160
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1119;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 1713258919;
                                                                                                                                                        CloudDataManager var29 = this;
                                                                                                                                                        List var30 = var29.f102;
                                                                                                                                                        var30.clear();
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            != -817498917
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1120;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 830840791;
                                                                                                                                                        CloudDataManager var31 = this;
                                                                                                                                                        List var32 = var31.f103;
                                                                                                                                                        var32.clear();
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            != 1130957410
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label713;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 1637399186;
                                                                                                                                                        CloudDataManager var33 = this;
                                                                                                                                                        var33.refreshVotes();
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            != 1336729329
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1119;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 2019276652;
                                                                                                                                                        JsonArray var34 = CloudDataAPI.listAllData();
                                                                                                                                                        var11 = var34;
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            != -1921948270
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            break label1209;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 1607291593;
                                                                                                                                                        JsonArray var35 = var11;
                                                                                                                                                        if (var35
                                                                                                                                                            != null
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var124
                                                                                                                                                                )
                                                                                                                                                                != 1931211736
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1206;
                                                                                                                                                            }

                                                                                                                                                            var124 ^= 1732366917;
                                                                                                                                                            JsonArray var36 = var11;
                                                                                                                                                            int var37 = var36.size();
                                                                                                                                                            if (var37
                                                                                                                                                                != (
                                                                                                                                                                    1763879998
                                                                                                                                                                        ^ var124
                                                                                                                                                                )
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1114;
                                                                                                                                                            }

                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                    var124
                                                                                                                                                                )
                                                                                                                                                                != 1226138099
                                                                                                                                                                )
                                                                                                                                                             {
                                                                                                                                                                break label1205;
                                                                                                                                                            }

                                                                                                                                                            var124 ^= 1504970413;
                                                                                                                                                            break label1104;
                                                                                                                                                        }
                                                                                                                                                    } catch (Throwable var143) {
                                                                                                                                                        var10000 = var143;
                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                            var124
                                                                                                                                                        )) {
                                                                                                                                                            case -2068491111:
                                                                                                                                                                break label1110;
                                                                                                                                                            case -1921948270:
                                                                                                                                                                break label1105;
                                                                                                                                                            case -817498917:
                                                                                                                                                                break label1108;
                                                                                                                                                            case -758203350:
                                                                                                                                                                break label1111;
                                                                                                                                                            case -4720160:
                                                                                                                                                                break label1112;
                                                                                                                                                            case 1130957410:
                                                                                                                                                                break label1106;
                                                                                                                                                            case 1226138099:
                                                                                                                                                                break label1113;
                                                                                                                                                            case 1336729329:
                                                                                                                                                                break label1107;
                                                                                                                                                            case 1931211736:
                                                                                                                                                                break label1109;
                                                                                                                                                            default:
                                                                                                                                                                throw new RuntimeException(
                                                                                                                                                                    "Error in hash"
                                                                                                                                                                );
                                                                                                                                                        }
                                                                                                                                                    }

                                                                                                                                                    var124 = m120(
                                                                                                                                                        var124,
                                                                                                                                                        1056298216
                                                                                                                                                    );
                                                                                                                                                }

                                                                                                                                                try {
                                                                                                                                                    PrintStream var91 = System.err;
                                                                                                                                                    String var111 = dqbdudrtxe(
                                                                                                                                                        m103(),
                                                                                                                                                        var124
                                                                                                                                                    );
                                                                                                                                                    var91.println(
                                                                                                                                                        var111
                                                                                                                                                    );
                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                            var124
                                                                                                                                                        )
                                                                                                                                                        == -2068491111
                                                                                                                                                        )
                                                                                                                                                     {
                                                                                                                                                        var124 ^= 1791982870;
                                                                                                                                                        NotificationType var92 = NotificationType.DISABLE;
                                                                                                                                                        String var112 = dqbdudrtxe(
                                                                                                                                                            m101(),
                                                                                                                                                            var124
                                                                                                                                                        );
                                                                                                                                                        String var114 = dqbdudrtxe(
                                                                                                                                                            m102(),
                                                                                                                                                            var124
                                                                                                                                                        );
                                                                                                                                                        NotificationManager.post(
                                                                                                                                                            var92,
                                                                                                                                                            var112,
                                                                                                                                                            var114
                                                                                                                                                        );
                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                var124
                                                                                                                                                            )
                                                                                                                                                            == -758203350
                                                                                                                                                            )
                                                                                                                                                         {
                                                                                                                                                            var124 ^= 1460365214;
                                                                                                                                                            break label1207;
                                                                                                                                                        }
                                                                                                                                                        break label1123;
                                                                                                                                                    }
                                                                                                                                                    break label1208;
                                                                                                                                                } catch (Throwable var142) {
                                                                                                                                                    var10000 = var142;
                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                        var124
                                                                                                                                                    )) {
                                                                                                                                                        case -2068491111:
                                                                                                                                                            break label1110;
                                                                                                                                                        case -1921948270:
                                                                                                                                                            break;
                                                                                                                                                        case -817498917:
                                                                                                                                                            break label1108;
                                                                                                                                                        case -758203350:
                                                                                                                                                            break label1111;
                                                                                                                                                        case -4720160:
                                                                                                                                                            break label1112;
                                                                                                                                                        case 1130957410:
                                                                                                                                                            break label1106;
                                                                                                                                                        case 1226138099:
                                                                                                                                                            break label1113;
                                                                                                                                                        case 1336729329:
                                                                                                                                                            break label1107;
                                                                                                                                                        case 1931211736:
                                                                                                                                                            break label1109;
                                                                                                                                                        default:
                                                                                                                                                            throw new RuntimeException(
                                                                                                                                                                "Error in hash"
                                                                                                                                                            );
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }

                                                                                                                                            var124 ^= 993869994;
                                                                                                                                            break label1149;
                                                                                                                                        }

                                                                                                                                        var124 = m120(
                                                                                                                                            var124,
                                                                                                                                            587091284
                                                                                                                                        );
                                                                                                                                        break label1149;
                                                                                                                                    }

                                                                                                                                    var124 ^= 1130821574;
                                                                                                                                    break label1149;
                                                                                                                                }

                                                                                                                                var124 ^= 326881923;
                                                                                                                                break label1149;
                                                                                                                            }

                                                                                                                            var124 ^= 1693454947;
                                                                                                                            break label1149;
                                                                                                                        }

                                                                                                                        var124 = m120(
                                                                                                                            var124,
                                                                                                                            1510327947
                                                                                                                        );
                                                                                                                        break label1149;
                                                                                                                    }

                                                                                                                    var124 = m120(
                                                                                                                        var124,
                                                                                                                        818592669
                                                                                                                    );
                                                                                                                    break label1149;
                                                                                                                }

                                                                                                                var124 ^= 1969591076;
                                                                                                                break label1149;
                                                                                                            }

                                                                                                            var124 ^= 61980710;
                                                                                                            break label1149;
                                                                                                        }

                                                                                                        var124 ^= 169849153;

                                                                                                        label1057: {
                                                                                                            label1056: {
                                                                                                                label1055: {
                                                                                                                    label1054: {
                                                                                                                        label1053: {
                                                                                                                            label1052: {
                                                                                                                                label1051: {
                                                                                                                                    label1050: {
                                                                                                                                        label1049: {
                                                                                                                                            label1048: {
                                                                                                                                                label1047: {
                                                                                                                                                    label1046: {
                                                                                                                                                        label1045: {
                                                                                                                                                            label1044: {
                                                                                                                                                                label1043: {
                                                                                                                                                                    label1042: {
                                                                                                                                                                        label1041: {
                                                                                                                                                                            label1040: {
                                                                                                                                                                                label1039: {
                                                                                                                                                                                    label1038: {
                                                                                                                                                                                        label1037: {
                                                                                                                                                                                            label1036: {
                                                                                                                                                                                                label1035: {
                                                                                                                                                                                                    label1252: {
                                                                                                                                                                                                        Iterator var12;
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            JsonArray var38 = var11;
                                                                                                                                                                                                            Iterator var39 = var38.iterator();
                                                                                                                                                                                                            var12 = var39;
                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )
                                                                                                                                                                                                                != 434695163
                                                                                                                                                                                                                )
                                                                                                                                                                                                             {
                                                                                                                                                                                                                break label1208;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var124 ^= 2033739318;
                                                                                                                                                                                                        } catch (Throwable var133) {
                                                                                                                                                                                                            var10000 = var133;
                                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                case -2097733416:
                                                                                                                                                                                                                    break label1035;
                                                                                                                                                                                                                case -2070442454:
                                                                                                                                                                                                                    break label1046;
                                                                                                                                                                                                                case -1937532287:
                                                                                                                                                                                                                    break label1039;
                                                                                                                                                                                                                case -1887828878:
                                                                                                                                                                                                                    break label1052;
                                                                                                                                                                                                                case -1680732592:
                                                                                                                                                                                                                    break label1044;
                                                                                                                                                                                                                case -1164939384:
                                                                                                                                                                                                                    break label1041;
                                                                                                                                                                                                                case -1073034919:
                                                                                                                                                                                                                    break label1042;
                                                                                                                                                                                                                case -1048460326:
                                                                                                                                                                                                                    break label1045;
                                                                                                                                                                                                                case -802432440:
                                                                                                                                                                                                                    break label1038;
                                                                                                                                                                                                                case -726115528:
                                                                                                                                                                                                                    break label1043;
                                                                                                                                                                                                                case 22583297:
                                                                                                                                                                                                                    break label1036;
                                                                                                                                                                                                                case 434695163:
                                                                                                                                                                                                                    break label1055;
                                                                                                                                                                                                                case 593895267:
                                                                                                                                                                                                                    break label1053;
                                                                                                                                                                                                                case 693419786:
                                                                                                                                                                                                                    break label1252;
                                                                                                                                                                                                                case 753061307:
                                                                                                                                                                                                                    break label1040;
                                                                                                                                                                                                                case 997161552:
                                                                                                                                                                                                                    break label1054;
                                                                                                                                                                                                                case 1029024673:
                                                                                                                                                                                                                    break label1056;
                                                                                                                                                                                                                case 1126635419:
                                                                                                                                                                                                                    break label1047;
                                                                                                                                                                                                                case 1155988603:
                                                                                                                                                                                                                    break label1049;
                                                                                                                                                                                                                case 1307533075:
                                                                                                                                                                                                                    break label1050;
                                                                                                                                                                                                                case 1331645522:
                                                                                                                                                                                                                    break label1037;
                                                                                                                                                                                                                case 1394563346:
                                                                                                                                                                                                                    break label1057;
                                                                                                                                                                                                                case 1718788104:
                                                                                                                                                                                                                    break label1051;
                                                                                                                                                                                                                case 1886830281:
                                                                                                                                                                                                                    break label1048;
                                                                                                                                                                                                                default:
                                                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                                    );
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }

                                                                                                                                                                                                        label1032:
                                                                                                                                                                                                        while (true) {
                                                                                                                                                                                                            String var15;
                                                                                                                                                                                                            String var16;
                                                                                                                                                                                                            String var17;
                                                                                                                                                                                                            String var18;
                                                                                                                                                                                                            String[] var19;
                                                                                                                                                                                                            String var20;
                                                                                                                                                                                                            String var21;
                                                                                                                                                                                                            byte var94;
                                                                                                                                                                                                            label1153: {
                                                                                                                                                                                                                label1154: {
                                                                                                                                                                                                                    label1028: {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            Iterator var40 = var12;
                                                                                                                                                                                                                            byte var41 = (byte)((var40.hasNext()) ? 1 : 0);
                                                                                                                                                                                                                            if (var41
                                                                                                                                                                                                                                == (
                                                                                                                                                                                                                                    436566857
                                                                                                                                                                                                                                        ^ var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -802432440
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1204;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 731187225;
                                                                                                                                                                                                                            Iterator var47 = var12;
                                                                                                                                                                                                                            Object var48 = var47.next();
                                                                                                                                                                                                                            JsonElement var49 = (JsonElement)var48;
                                                                                                                                                                                                                            JsonElement var13 = var49;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -1937532287
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1205;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 650280609;
                                                                                                                                                                                                                            JsonElement var50 = var13;
                                                                                                                                                                                                                            JsonObject var51 = var50.getAsJsonObject();
                                                                                                                                                                                                                            JsonObject var14 = var51;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -1164939384
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1164;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 2144260734;
                                                                                                                                                                                                                            JsonObject var52 = var14;
                                                                                                                                                                                                                            String var97 = dqbdudrtxe(
                                                                                                                                                                                                                                m104(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var53 = var52.get(
                                                                                                                                                                                                                                var97
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var54 = var53.getAsString();
                                                                                                                                                                                                                            var15 = var54;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 1155988603
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1127;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 1878077637;
                                                                                                                                                                                                                            JsonObject var55 = var14;
                                                                                                                                                                                                                            String var98 = dqbdudrtxe(
                                                                                                                                                                                                                                m100(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var56 = var55.get(
                                                                                                                                                                                                                                var98
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var57 = var56.getAsString();
                                                                                                                                                                                                                            var16 = var57;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 997161552
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1130;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 502981677;
                                                                                                                                                                                                                            JsonObject var58 = var14;
                                                                                                                                                                                                                            String var99 = dqbdudrtxe(
                                                                                                                                                                                                                                m107(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var59 = var58.get(
                                                                                                                                                                                                                                var99
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var60 = var59.getAsString();
                                                                                                                                                                                                                            var17 = var60;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -726115528
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1131;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 985405543;
                                                                                                                                                                                                                            JsonObject var61 = var14;
                                                                                                                                                                                                                            String var100 = dqbdudrtxe(
                                                                                                                                                                                                                                m98(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var62 = var61.get(
                                                                                                                                                                                                                                var100
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var63 = var62.getAsString();
                                                                                                                                                                                                                            var18 = var63;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 22583297
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label713;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 1774254730;
                                                                                                                                                                                                                            JsonObject var64 = var14;
                                                                                                                                                                                                                            String var101 = dqbdudrtxe(
                                                                                                                                                                                                                                m105(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var65 = var64.get(
                                                                                                                                                                                                                                var101
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var66 = var65.getAsString();
                                                                                                                                                                                                                            String var102 = dqbdudrtxe(
                                                                                                                                                                                                                                m106(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String[] var67 = var66.split(
                                                                                                                                                                                                                                var102
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            var19 = var67;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 1331645522
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1204;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 1743076947;
                                                                                                                                                                                                                            JsonObject var68 = var14;
                                                                                                                                                                                                                            String var103 = dqbdudrtxe(
                                                                                                                                                                                                                                m108(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var69 = var68.get(
                                                                                                                                                                                                                                var103
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var70 = var69.getAsString();
                                                                                                                                                                                                                            var20 = var70;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 1886830281
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1132;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 1045443522;
                                                                                                                                                                                                                            JsonObject var71 = var14;
                                                                                                                                                                                                                            String var104 = dqbdudrtxe(
                                                                                                                                                                                                                                m97(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var72 = var71.get(
                                                                                                                                                                                                                                var104
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            String var73 = var72.getAsString();
                                                                                                                                                                                                                            var21 = var73;
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -2097733416
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1205;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 1102161045;
                                                                                                                                                                                                                            JsonObject var74 = var14;
                                                                                                                                                                                                                            String var105 = dqbdudrtxe(
                                                                                                                                                                                                                                m99(),
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            JsonElement var75 = var74.get(
                                                                                                                                                                                                                                var105
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            byte var76 = (byte)((var75.getAsBoolean()) ? 1 : 0);
                                                                                                                                                                                                                            if (var76
                                                                                                                                                                                                                                == (
                                                                                                                                                                                                                                    1374634126
                                                                                                                                                                                                                                        ^ var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    != -1887828878
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                    break label1203;
                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                var124 ^= 965452413;
                                                                                                                                                                                                                                ReleaseType var77 = Client.RELEASE;
                                                                                                                                                                                                                                ReleaseType var106 = ReleaseType.DEV;
                                                                                                                                                                                                                                byte var78 = (byte)((var77.equals(
                                                                                                                                                                                                                                    var106
                                                                                                                                                                                                                                )) ? 1 : 0);


                                                                                                                                                                                                                                if (var78
                                                                                                                                                                                                                                    == (
                                                                                                                                                                                                                                        1751442163
                                                                                                                                                                                                                                            ^ var124
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                    break label1028;
                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    != 1126635419
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                    break label1131;
                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                var124 ^= 810867336;
                                                                                                                                                                                                                                break label1154;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } catch (Throwable var141) {
                                                                                                                                                                                                                            var10000 = var141;
                                                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                                case -2097733416:
                                                                                                                                                                                                                                    break label1035;
                                                                                                                                                                                                                                case -2070442454:
                                                                                                                                                                                                                                    break label1046;
                                                                                                                                                                                                                                case -1937532287:
                                                                                                                                                                                                                                    break label1039;
                                                                                                                                                                                                                                case -1887828878:
                                                                                                                                                                                                                                    break label1052;
                                                                                                                                                                                                                                case -1680732592:
                                                                                                                                                                                                                                    break label1044;
                                                                                                                                                                                                                                case -1164939384:
                                                                                                                                                                                                                                    break label1041;
                                                                                                                                                                                                                                case -1073034919:
                                                                                                                                                                                                                                    break label1042;
                                                                                                                                                                                                                                case -1048460326:
                                                                                                                                                                                                                                    break label1045;
                                                                                                                                                                                                                                case -802432440:
                                                                                                                                                                                                                                    break label1038;
                                                                                                                                                                                                                                case -726115528:
                                                                                                                                                                                                                                    break label1043;
                                                                                                                                                                                                                                case 22583297:
                                                                                                                                                                                                                                    break label1036;
                                                                                                                                                                                                                                case 434695163:
                                                                                                                                                                                                                                    break label1055;
                                                                                                                                                                                                                                case 593895267:
                                                                                                                                                                                                                                    break label1053;
                                                                                                                                                                                                                                case 693419786:
                                                                                                                                                                                                                                    break label1252;
                                                                                                                                                                                                                                case 753061307:
                                                                                                                                                                                                                                    break label1040;
                                                                                                                                                                                                                                case 997161552:
                                                                                                                                                                                                                                    break label1054;
                                                                                                                                                                                                                                case 1029024673:
                                                                                                                                                                                                                                    break label1056;
                                                                                                                                                                                                                                case 1126635419:
                                                                                                                                                                                                                                    break label1047;
                                                                                                                                                                                                                                case 1155988603:
                                                                                                                                                                                                                                    break label1049;
                                                                                                                                                                                                                                case 1307533075:
                                                                                                                                                                                                                                    break label1050;
                                                                                                                                                                                                                                case 1331645522:
                                                                                                                                                                                                                                    break label1037;
                                                                                                                                                                                                                                case 1394563346:
                                                                                                                                                                                                                                    break label1057;
                                                                                                                                                                                                                                case 1718788104:
                                                                                                                                                                                                                                    break label1051;
                                                                                                                                                                                                                                case 1886830281:
                                                                                                                                                                                                                                    break label1048;
                                                                                                                                                                                                                                default:
                                                                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        while (true) {
                                                                                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                                case 247454972:
                                                                                                                                                                                                                                    var124 ^= 165640437;
                                                                                                                                                                                                                                    break label1154;
                                                                                                                                                                                                                                case 370787070:
                                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                                case 421467053:
                                                                                                                                                                                                                                default:
                                                                                                                                                                                                                                    break label1131;
                                                                                                                                                                                                                                case 1394606337:
                                                                                                                                                                                                                                    break label1154;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    var124 ^= 31000849;

                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        var94 = (byte)(
                                                                                                                                                                                                                            1774054370
                                                                                                                                                                                                                                ^ var124
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != 1307533075
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            break label1134;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 ^= 2059905576;
                                                                                                                                                                                                                        break label1153;
                                                                                                                                                                                                                    } catch (Throwable var137) {
                                                                                                                                                                                                                        var10000 = var137;
                                                                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )) {
                                                                                                                                                                                                                            case -2097733416:
                                                                                                                                                                                                                                break label1035;
                                                                                                                                                                                                                            case -2070442454:
                                                                                                                                                                                                                                break label1046;
                                                                                                                                                                                                                            case -1937532287:
                                                                                                                                                                                                                                break label1039;
                                                                                                                                                                                                                            case -1887828878:
                                                                                                                                                                                                                                break label1052;
                                                                                                                                                                                                                            case -1680732592:
                                                                                                                                                                                                                                break label1044;
                                                                                                                                                                                                                            case -1164939384:
                                                                                                                                                                                                                                break label1041;
                                                                                                                                                                                                                            case -1073034919:
                                                                                                                                                                                                                                break label1042;
                                                                                                                                                                                                                            case -1048460326:
                                                                                                                                                                                                                                break label1045;
                                                                                                                                                                                                                            case -802432440:
                                                                                                                                                                                                                                break label1038;
                                                                                                                                                                                                                            case -726115528:
                                                                                                                                                                                                                                break label1043;
                                                                                                                                                                                                                            case 22583297:
                                                                                                                                                                                                                                break label1036;
                                                                                                                                                                                                                            case 434695163:
                                                                                                                                                                                                                                break label1055;
                                                                                                                                                                                                                            case 593895267:
                                                                                                                                                                                                                                break label1053;
                                                                                                                                                                                                                            case 693419786:
                                                                                                                                                                                                                                break label1252;
                                                                                                                                                                                                                            case 753061307:
                                                                                                                                                                                                                                break label1040;
                                                                                                                                                                                                                            case 997161552:
                                                                                                                                                                                                                                break label1054;
                                                                                                                                                                                                                            case 1029024673:
                                                                                                                                                                                                                                break label1056;
                                                                                                                                                                                                                            case 1126635419:
                                                                                                                                                                                                                                break label1047;
                                                                                                                                                                                                                            case 1155988603:
                                                                                                                                                                                                                                break label1049;
                                                                                                                                                                                                                            case 1307533075:
                                                                                                                                                                                                                                break label1050;
                                                                                                                                                                                                                            case 1331645522:
                                                                                                                                                                                                                                break label1037;
                                                                                                                                                                                                                            case 1394563346:
                                                                                                                                                                                                                                break label1057;
                                                                                                                                                                                                                            case 1718788104:
                                                                                                                                                                                                                                break label1051;
                                                                                                                                                                                                                            case 1886830281:
                                                                                                                                                                                                                                break label1048;
                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                throw new IOException(
                                                                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                                                                );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }

                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    var94 = (byte)(
                                                                                                                                                                                                                        1479555194
                                                                                                                                                                                                                            ^ var124
                                                                                                                                                                                                                    );
                                                                                                                                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )
                                                                                                                                                                                                                        != -1048460326
                                                                                                                                                                                                                        )
                                                                                                                                                                                                                     {
                                                                                                                                                                                                                        break label1203;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } catch (Throwable var136) {
                                                                                                                                                                                                                    var10000 = var136;
                                                                                                                                                                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                    )) {
                                                                                                                                                                                                                        case -2097733416:
                                                                                                                                                                                                                            break label1035;
                                                                                                                                                                                                                        case -2070442454:
                                                                                                                                                                                                                            break label1046;
                                                                                                                                                                                                                        case -1937532287:
                                                                                                                                                                                                                            break label1039;
                                                                                                                                                                                                                        case -1887828878:
                                                                                                                                                                                                                            break label1052;
                                                                                                                                                                                                                        case -1680732592:
                                                                                                                                                                                                                            break label1044;
                                                                                                                                                                                                                        case -1164939384:
                                                                                                                                                                                                                            break label1041;
                                                                                                                                                                                                                        case -1073034919:
                                                                                                                                                                                                                            break label1042;
                                                                                                                                                                                                                        case -1048460326:
                                                                                                                                                                                                                            break label1045;
                                                                                                                                                                                                                        case -802432440:
                                                                                                                                                                                                                            break label1038;
                                                                                                                                                                                                                        case -726115528:
                                                                                                                                                                                                                            break label1043;
                                                                                                                                                                                                                        case 22583297:
                                                                                                                                                                                                                            break label1036;
                                                                                                                                                                                                                        case 434695163:
                                                                                                                                                                                                                            break label1055;
                                                                                                                                                                                                                        case 593895267:
                                                                                                                                                                                                                            break label1053;
                                                                                                                                                                                                                        case 693419786:
                                                                                                                                                                                                                            break label1252;
                                                                                                                                                                                                                        case 753061307:
                                                                                                                                                                                                                            break label1040;
                                                                                                                                                                                                                        case 997161552:
                                                                                                                                                                                                                            break label1054;
                                                                                                                                                                                                                        case 1029024673:
                                                                                                                                                                                                                            break label1056;
                                                                                                                                                                                                                        case 1126635419:
                                                                                                                                                                                                                            break label1047;
                                                                                                                                                                                                                        case 1155988603:
                                                                                                                                                                                                                            break label1049;
                                                                                                                                                                                                                        case 1307533075:
                                                                                                                                                                                                                            break label1050;
                                                                                                                                                                                                                        case 1331645522:
                                                                                                                                                                                                                            break label1037;
                                                                                                                                                                                                                        case 1394563346:
                                                                                                                                                                                                                            break label1057;
                                                                                                                                                                                                                        case 1718788104:
                                                                                                                                                                                                                            break label1051;
                                                                                                                                                                                                                        case 1886830281:
                                                                                                                                                                                                                            break label1048;
                                                                                                                                                                                                                        default:
                                                                                                                                                                                                                            throw new IOException(
                                                                                                                                                                                                                                "Error in hash"
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 = 650175375
                                                                                                                                                                                                                    ^ var124;

                                                                                                                                                                                                                label595: {
                                                                                                                                                                                                                    label594: {
                                                                                                                                                                                                                        label1253: {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    != 99800280
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (RuntimeException var130) {
                                                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                                    case -1423372399:
                                                                                                                                                                                                                                        break label594;
                                                                                                                                                                                                                                    case -142155869:
                                                                                                                                                                                                                                        break label1253;
                                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                throw new RuntimeException();
                                                                                                                                                                                                                            } catch (RuntimeException var129) {
                                                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                                    case -1423372399:
                                                                                                                                                                                                                                        break label594;
                                                                                                                                                                                                                                    case -142155869:
                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                                        throw new IllegalAccessException(
                                                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 = 1017398517
                                                                                                                                                                                                                            ^ var124;
                                                                                                                                                                                                                        break label595;
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    var124 = 1999748851
                                                                                                                                                                                                                        ^ var124;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                    != 312801290
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                 {
                                                                                                                                                                                                                    break label1127;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 ^= 1362026187;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            label1156: {
                                                                                                                                                                                                                label1157: {
                                                                                                                                                                                                                    byte var22;
                                                                                                                                                                                                                    String var24;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        var22 = var94;
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != -1680732592
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            break label1127;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 ^= 1494854376;
                                                                                                                                                                                                                        String[] var79 = var19;
                                                                                                                                                                                                                        byte var107 = (byte)(
                                                                                                                                                                                                                            1248062243
                                                                                                                                                                                                                                ^ var124
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        String var80 = var79[var107];
                                                                                                                                                                                                                        byte var81 = (byte)((Boolean.parseBoolean(
                                                                                                                                                                                                                            var80
                                                                                                                                                                                                                        )) ? 1 : 0);


                                                                                                                                                                                                                        byte var23 = var81;
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != 1394563346
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            break label1127;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 ^= 256474307;
                                                                                                                                                                                                                        String[] var82 = var19;
                                                                                                                                                                                                                        byte var108 = (byte)(
                                                                                                                                                                                                                            1160419298
                                                                                                                                                                                                                                ^ var124
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        String var83 = var82[var108];
                                                                                                                                                                                                                        var24 = var83;
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != 693419786
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            break label1202;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 ^= 548851286;
                                                                                                                                                                                                                        byte var84 = var23;
                                                                                                                                                                                                                        if (var84
                                                                                                                                                                                                                            != (
                                                                                                                                                                                                                                1704745399
                                                                                                                                                                                                                                    ^ var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 753061307
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1201;
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            var124 ^= 890153074;
                                                                                                                                                                                                                            CloudDataManager var88 = this;
                                                                                                                                                                                                                            List var89 = var88.f103;
                                                                                                                                                                                                                            String var115 = var15;
                                                                                                                                                                                                                            String var116 = var16;
                                                                                                                                                                                                                            String var117 = var17;
                                                                                                                                                                                                                            String var118 = var18;
                                                                                                                                                                                                                            String var119 = var24;
                                                                                                                                                                                                                            String var120 = var20;
                                                                                                                                                                                                                            byte var121 = var22;
                                                                                                                                                                                                                            ScriptCloudData var110 = new ScriptCloudData(
                                                                                                                                                                                                                                var115,
                                                                                                                                                                                                                                var116,
                                                                                                                                                                                                                                var117,
                                                                                                                                                                                                                                var118,
                                                                                                                                                                                                                                var119,
                                                                                                                                                                                                                                var120,
                                                                                                                                                                                                                                (var121 != 0)
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            boolean var90 = var89.add(
                                                                                                                                                                                                                                var110
                                                                                                                                                                                                                            );
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != -2070442454
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                break label1138;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            break label1157;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } catch (Throwable var140) {
                                                                                                                                                                                                                        var10000 = var140;
                                                                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )) {
                                                                                                                                                                                                                            case -2097733416:
                                                                                                                                                                                                                                break label1035;
                                                                                                                                                                                                                            case -2070442454:
                                                                                                                                                                                                                                break label1046;
                                                                                                                                                                                                                            case -1937532287:
                                                                                                                                                                                                                                break label1039;
                                                                                                                                                                                                                            case -1887828878:
                                                                                                                                                                                                                                break label1052;
                                                                                                                                                                                                                            case -1680732592:
                                                                                                                                                                                                                                break label1044;
                                                                                                                                                                                                                            case -1164939384:
                                                                                                                                                                                                                                break label1041;
                                                                                                                                                                                                                            case -1073034919:
                                                                                                                                                                                                                                break label1042;
                                                                                                                                                                                                                            case -1048460326:
                                                                                                                                                                                                                                break label1045;
                                                                                                                                                                                                                            case -802432440:
                                                                                                                                                                                                                                break label1038;
                                                                                                                                                                                                                            case -726115528:
                                                                                                                                                                                                                                break label1043;
                                                                                                                                                                                                                            case 22583297:
                                                                                                                                                                                                                                break label1036;
                                                                                                                                                                                                                            case 434695163:
                                                                                                                                                                                                                                break label1055;
                                                                                                                                                                                                                            case 593895267:
                                                                                                                                                                                                                                break label1053;
                                                                                                                                                                                                                            case 693419786:
                                                                                                                                                                                                                                break label1252;
                                                                                                                                                                                                                            case 753061307:
                                                                                                                                                                                                                                break label1040;
                                                                                                                                                                                                                            case 997161552:
                                                                                                                                                                                                                                break label1054;
                                                                                                                                                                                                                            case 1029024673:
                                                                                                                                                                                                                                break label1056;
                                                                                                                                                                                                                            case 1126635419:
                                                                                                                                                                                                                                break label1047;
                                                                                                                                                                                                                            case 1155988603:
                                                                                                                                                                                                                                break label1049;
                                                                                                                                                                                                                            case 1307533075:
                                                                                                                                                                                                                                break label1050;
                                                                                                                                                                                                                            case 1331645522:
                                                                                                                                                                                                                                break label1037;
                                                                                                                                                                                                                            case 1394563346:
                                                                                                                                                                                                                                break label1057;
                                                                                                                                                                                                                            case 1718788104:
                                                                                                                                                                                                                                break label1051;
                                                                                                                                                                                                                            case 1886830281:
                                                                                                                                                                                                                                break label1048;
                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                throw new IOException(
                                                                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                                                                );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    var124 ^= 1110895811;

                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        CloudDataManager var85 = this;
                                                                                                                                                                                                                        List var86 = var85.f102;
                                                                                                                                                                                                                        String var3 = var15;
                                                                                                                                                                                                                        String var4 = var16;
                                                                                                                                                                                                                        String var5 = var17;
                                                                                                                                                                                                                        String var6 = var18;
                                                                                                                                                                                                                        String var7 = var24;
                                                                                                                                                                                                                        String var8 = var20;
                                                                                                                                                                                                                        String var9 = var21;
                                                                                                                                                                                                                        byte var10 = var22;
                                                                                                                                                                                                                        ConfigCloudData var109 = new ConfigCloudData(
                                                                                                                                                                                                                            var3,
                                                                                                                                                                                                                            var4,
                                                                                                                                                                                                                            var5,
                                                                                                                                                                                                                            var6,
                                                                                                                                                                                                                            var7,
                                                                                                                                                                                                                            var8,
                                                                                                                                                                                                                            var9,
                                                                                                                                                                                                                            (var10 != 0)
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        boolean var87 = var86.add(
                                                                                                                                                                                                                            var109
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != 1029024673
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            break label1136;
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 ^= 728031605;
                                                                                                                                                                                                                        break label1156;
                                                                                                                                                                                                                    } catch (Throwable var135) {
                                                                                                                                                                                                                        var10000 = var135;
                                                                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )) {
                                                                                                                                                                                                                            case -2097733416:
                                                                                                                                                                                                                                break label1035;
                                                                                                                                                                                                                            case -2070442454:
                                                                                                                                                                                                                                break label1046;
                                                                                                                                                                                                                            case -1937532287:
                                                                                                                                                                                                                                break label1039;
                                                                                                                                                                                                                            case -1887828878:
                                                                                                                                                                                                                                break label1052;
                                                                                                                                                                                                                            case -1680732592:
                                                                                                                                                                                                                                break label1044;
                                                                                                                                                                                                                            case -1164939384:
                                                                                                                                                                                                                                break label1041;
                                                                                                                                                                                                                            case -1073034919:
                                                                                                                                                                                                                                break label1042;
                                                                                                                                                                                                                            case -1048460326:
                                                                                                                                                                                                                                break label1045;
                                                                                                                                                                                                                            case -802432440:
                                                                                                                                                                                                                                break label1038;
                                                                                                                                                                                                                            case -726115528:
                                                                                                                                                                                                                                break label1043;
                                                                                                                                                                                                                            case 22583297:
                                                                                                                                                                                                                                break label1036;
                                                                                                                                                                                                                            case 434695163:
                                                                                                                                                                                                                                break label1055;
                                                                                                                                                                                                                            case 593895267:
                                                                                                                                                                                                                                break label1053;
                                                                                                                                                                                                                            case 693419786:
                                                                                                                                                                                                                                break label1252;
                                                                                                                                                                                                                            case 753061307:
                                                                                                                                                                                                                                break label1040;
                                                                                                                                                                                                                            case 997161552:
                                                                                                                                                                                                                                break label1054;
                                                                                                                                                                                                                            case 1029024673:
                                                                                                                                                                                                                                break label1056;
                                                                                                                                                                                                                            case 1126635419:
                                                                                                                                                                                                                                break label1047;
                                                                                                                                                                                                                            case 1155988603:
                                                                                                                                                                                                                                break label1049;
                                                                                                                                                                                                                            case 1307533075:
                                                                                                                                                                                                                                break label1050;
                                                                                                                                                                                                                            case 1331645522:
                                                                                                                                                                                                                                break label1037;
                                                                                                                                                                                                                            case 1394563346:
                                                                                                                                                                                                                                break label1057;
                                                                                                                                                                                                                            case 1718788104:
                                                                                                                                                                                                                                break label1051;
                                                                                                                                                                                                                            case 1886830281:
                                                                                                                                                                                                                                break label1048;
                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                throw new IOException(
                                                                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                                                                );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 = m120(
                                                                                                                                                                                                                    var124,
                                                                                                                                                                                                                    891510241
                                                                                                                                                                                                                );

                                                                                                                                                                                                                label572: {
                                                                                                                                                                                                                    label571: {
                                                                                                                                                                                                                        label1254: {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                    != 84432948
                                                                                                                                                                                                                                    )
                                                                                                                                                                                                                                 {
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (RuntimeException var128) {
                                                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                                    case 452162225:
                                                                                                                                                                                                                                        break label1254;
                                                                                                                                                                                                                                    case 764240163:
                                                                                                                                                                                                                                        break label571;
                                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }

                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                throw new RuntimeException();
                                                                                                                                                                                                                            } catch (RuntimeException var127) {
                                                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                                    case 452162225:
                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                    case 764240163:
                                                                                                                                                                                                                                        break label571;
                                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                                        throw new RuntimeException(
                                                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                                                        );
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        var124 = m120(
                                                                                                                                                                                                                            var124,
                                                                                                                                                                                                                            1613036427
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                        break label572;
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    var124 = 650852857
                                                                                                                                                                                                                        ^ var124;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                    != 466923242
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                 {
                                                                                                                                                                                                                    break label1205;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 = m120(
                                                                                                                                                                                                                    var124,
                                                                                                                                                                                                                    1337246172
                                                                                                                                                                                                                );
                                                                                                                                                                                                            }

                                                                                                                                                                                                            try {
                                                                                                                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                        var124
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                    != 1718788104
                                                                                                                                                                                                                    )
                                                                                                                                                                                                                 {
                                                                                                                                                                                                                    break label713;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } catch (Throwable var134) {
                                                                                                                                                                                                                var10000 = var134;
                                                                                                                                                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                    case -2097733416:
                                                                                                                                                                                                                        break label1035;
                                                                                                                                                                                                                    case -2070442454:
                                                                                                                                                                                                                        break label1046;
                                                                                                                                                                                                                    case -1937532287:
                                                                                                                                                                                                                        break label1039;
                                                                                                                                                                                                                    case -1887828878:
                                                                                                                                                                                                                        break label1052;
                                                                                                                                                                                                                    case -1680732592:
                                                                                                                                                                                                                        break label1044;
                                                                                                                                                                                                                    case -1164939384:
                                                                                                                                                                                                                        break label1041;
                                                                                                                                                                                                                    case -1073034919:
                                                                                                                                                                                                                        break label1042;
                                                                                                                                                                                                                    case -1048460326:
                                                                                                                                                                                                                        break label1045;
                                                                                                                                                                                                                    case -802432440:
                                                                                                                                                                                                                        break label1038;
                                                                                                                                                                                                                    case -726115528:
                                                                                                                                                                                                                        break label1043;
                                                                                                                                                                                                                    case 22583297:
                                                                                                                                                                                                                        break label1036;
                                                                                                                                                                                                                    case 434695163:
                                                                                                                                                                                                                        break label1055;
                                                                                                                                                                                                                    case 593895267:
                                                                                                                                                                                                                        break label1053;
                                                                                                                                                                                                                    case 693419786:
                                                                                                                                                                                                                        break label1252;
                                                                                                                                                                                                                    case 753061307:
                                                                                                                                                                                                                        break label1040;
                                                                                                                                                                                                                    case 997161552:
                                                                                                                                                                                                                        break label1054;
                                                                                                                                                                                                                    case 1029024673:
                                                                                                                                                                                                                        break label1056;
                                                                                                                                                                                                                    case 1126635419:
                                                                                                                                                                                                                        break label1047;
                                                                                                                                                                                                                    case 1155988603:
                                                                                                                                                                                                                        break label1049;
                                                                                                                                                                                                                    case 1307533075:
                                                                                                                                                                                                                        break label1050;
                                                                                                                                                                                                                    case 1331645522:
                                                                                                                                                                                                                        break label1037;
                                                                                                                                                                                                                    case 1394563346:
                                                                                                                                                                                                                        break label1057;
                                                                                                                                                                                                                    case 1718788104:
                                                                                                                                                                                                                        break label1051;
                                                                                                                                                                                                                    case 1886830281:
                                                                                                                                                                                                                        break label1048;
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        throw new IOException(
                                                                                                                                                                                                                            "Error in hash"
                                                                                                                                                                                                                        );
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var124 = m120(
                                                                                                                                                                                                                var124,
                                                                                                                                                                                                                111348721
                                                                                                                                                                                                            );

                                                                                                                                                                                                            label995: {
                                                                                                                                                                                                                label994: {
                                                                                                                                                                                                                    label993: {
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                                != 70509452
                                                                                                                                                                                                                                )
                                                                                                                                                                                                                             {
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } catch (RuntimeException var139) {
                                                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                                case -1561053672:
                                                                                                                                                                                                                                    break label993;
                                                                                                                                                                                                                                case 1399521152:
                                                                                                                                                                                                                                    break label994;
                                                                                                                                                                                                                                default:
                                                                                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }

                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            throw new RuntimeException();
                                                                                                                                                                                                                        } catch (RuntimeException var138) {
                                                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                                case -1561053672:
                                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                                case 1399521152:
                                                                                                                                                                                                                                    break label994;
                                                                                                                                                                                                                                default:
                                                                                                                                                                                                                                    throw new IllegalAccessException(
                                                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                                                    );
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    var124 = m120(
                                                                                                                                                                                                                        var124,
                                                                                                                                                                                                                        438538387
                                                                                                                                                                                                                    );
                                                                                                                                                                                                                    break label995;
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 = 68176288
                                                                                                                                                                                                                    ^ var124;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )
                                                                                                                                                                                                                != 1944629888
                                                                                                                                                                                                                )
                                                                                                                                                                                                             {
                                                                                                                                                                                                                break label1205;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                    case 202528070:
                                                                                                                                                                                                                        var124 ^= 343436569;
                                                                                                                                                                                                                        continue label1032;
                                                                                                                                                                                                                    case 230832635:
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        break label1134;
                                                                                                                                                                                                                    case 856349312:
                                                                                                                                                                                                                        continue label1032;
                                                                                                                                                                                                                    case 1167638391:
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }

                                                                                                                                                                                                        label721:
                                                                                                                                                                                                        while (true) {
                                                                                                                                                                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                case 40535256:
                                                                                                                                                                                                                    var124 ^= 570696290;
                                                                                                                                                                                                                    break label721;
                                                                                                                                                                                                                case 307270082:
                                                                                                                                                                                                                    break;
                                                                                                                                                                                                                case 1426311898:
                                                                                                                                                                                                                default:
                                                                                                                                                                                                                    break label1205;
                                                                                                                                                                                                                case 1785291273:
                                                                                                                                                                                                                    break label721;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }

                                                                                                                                                                                                        try {
                                                                                                                                                                                                            CloudDataManager var42 = this;
                                                                                                                                                                                                            var42.applyVotes();
                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )
                                                                                                                                                                                                                != -1073034919
                                                                                                                                                                                                                )
                                                                                                                                                                                                             {
                                                                                                                                                                                                                break label1127;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var124 ^= 1550686919;
                                                                                                                                                                                                            CloudDataUtils.refreshCloud();
                                                                                                                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )
                                                                                                                                                                                                                != 593895267
                                                                                                                                                                                                                )
                                                                                                                                                                                                             {
                                                                                                                                                                                                                break label1128;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var124 ^= 1687682059;
                                                                                                                                                                                                        } catch (Throwable var132) {
                                                                                                                                                                                                            var10000 = var132;
                                                                                                                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )) {
                                                                                                                                                                                                                case -2097733416:
                                                                                                                                                                                                                    break label1035;
                                                                                                                                                                                                                case -2070442454:
                                                                                                                                                                                                                    break label1046;
                                                                                                                                                                                                                case -1937532287:
                                                                                                                                                                                                                    break label1039;
                                                                                                                                                                                                                case -1887828878:
                                                                                                                                                                                                                    break label1052;
                                                                                                                                                                                                                case -1680732592:
                                                                                                                                                                                                                    break label1044;
                                                                                                                                                                                                                case -1164939384:
                                                                                                                                                                                                                    break label1041;
                                                                                                                                                                                                                case -1073034919:
                                                                                                                                                                                                                    break label1042;
                                                                                                                                                                                                                case -1048460326:
                                                                                                                                                                                                                    break label1045;
                                                                                                                                                                                                                case -802432440:
                                                                                                                                                                                                                    break label1038;
                                                                                                                                                                                                                case -726115528:
                                                                                                                                                                                                                    break label1043;
                                                                                                                                                                                                                case 22583297:
                                                                                                                                                                                                                    break label1036;
                                                                                                                                                                                                                case 434695163:
                                                                                                                                                                                                                    break label1055;
                                                                                                                                                                                                                case 593895267:
                                                                                                                                                                                                                    break label1053;
                                                                                                                                                                                                                case 693419786:
                                                                                                                                                                                                                    break label1252;
                                                                                                                                                                                                                case 753061307:
                                                                                                                                                                                                                    break label1040;
                                                                                                                                                                                                                case 997161552:
                                                                                                                                                                                                                    break label1054;
                                                                                                                                                                                                                case 1029024673:
                                                                                                                                                                                                                    break label1056;
                                                                                                                                                                                                                case 1126635419:
                                                                                                                                                                                                                    break label1047;
                                                                                                                                                                                                                case 1155988603:
                                                                                                                                                                                                                    break label1049;
                                                                                                                                                                                                                case 1307533075:
                                                                                                                                                                                                                    break label1050;
                                                                                                                                                                                                                case 1331645522:
                                                                                                                                                                                                                    break label1037;
                                                                                                                                                                                                                case 1394563346:
                                                                                                                                                                                                                    break label1057;
                                                                                                                                                                                                                case 1718788104:
                                                                                                                                                                                                                    break label1051;
                                                                                                                                                                                                                case 1886830281:
                                                                                                                                                                                                                    break label1048;
                                                                                                                                                                                                                default:
                                                                                                                                                                                                                    throw new IOException(
                                                                                                                                                                                                                        "Error in hash"
                                                                                                                                                                                                                    );
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }

                                                                                                                                                                                                        CloudDataManager var43 = this;
                                                                                                                                                                                                        byte var95 = (byte)(
                                                                                                                                                                                                            16465895
                                                                                                                                                                                                                ^ var124
                                                                                                                                                                                                        );
                                                                                                                                                                                                        var43.f104 = (var95 != 0);
                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )
                                                                                                                                                                                                            != 131727160
                                                                                                                                                                                                            )
                                                                                                                                                                                                         {
                                                                                                                                                                                                            break label1205;
                                                                                                                                                                                                        }

                                                                                                                                                                                                        var124 ^= 722872771;
                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )
                                                                                                                                                                                                            != 1600696609
                                                                                                                                                                                                            )
                                                                                                                                                                                                         {
                                                                                                                                                                                                            break label1204;
                                                                                                                                                                                                        }

                                                                                                                                                                                                        var124 = 17607162
                                                                                                                                                                                                            ^ var124;

                                                                                                                                                                                                        label545: {
                                                                                                                                                                                                            label544: {
                                                                                                                                                                                                                label543: {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                                var124
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                            != 51726687
                                                                                                                                                                                                                            )
                                                                                                                                                                                                                         {
                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } catch (RuntimeException var126) {
                                                                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )) {
                                                                                                                                                                                                                            case 1014903345:
                                                                                                                                                                                                                                break label544;
                                                                                                                                                                                                                            case 1460535025:
                                                                                                                                                                                                                                break label543;
                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                                                                );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }

                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        throw new RuntimeException();
                                                                                                                                                                                                                    } catch (RuntimeException var125) {
                                                                                                                                                                                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                                                                                                                            var124
                                                                                                                                                                                                                        )) {
                                                                                                                                                                                                                            case 1014903345:
                                                                                                                                                                                                                                break label544;
                                                                                                                                                                                                                            case 1460535025:
                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                throw new IllegalAccessException(
                                                                                                                                                                                                                                    "Error in hash"
                                                                                                                                                                                                                                );
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }

                                                                                                                                                                                                                var124 = m120(
                                                                                                                                                                                                                    var124,
                                                                                                                                                                                                                    2058134920
                                                                                                                                                                                                                );
                                                                                                                                                                                                                break label545;
                                                                                                                                                                                                            }

                                                                                                                                                                                                            var124 = 2009259024
                                                                                                                                                                                                                ^ var124;
                                                                                                                                                                                                        }

                                                                                                                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                                                                                                                var124
                                                                                                                                                                                                            )
                                                                                                                                                                                                            == -2107059534
                                                                                                                                                                                                            )
                                                                                                                                                                                                         {
                                                                                                                                                                                                            while (true) {
                                                                                                                                                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                                                                                                                                    var124
                                                                                                                                                                                                                )) {
                                                                                                                                                                                                                    case 194327371:
                                                                                                                                                                                                                        var124 = 410719297
                                                                                                                                                                                                                            ^ var124;
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    case 438925321:
                                                                                                                                                                                                                    default:
                                                                                                                                                                                                                        break label1123;
                                                                                                                                                                                                                    case 960161549:
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    case 1276679628:
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                        break label1164;
                                                                                                                                                                                                    }

                                                                                                                                                                                                    var124 ^= 800717817;
                                                                                                                                                                                                    break label1149;
                                                                                                                                                                                                }

                                                                                                                                                                                                var124 ^= 2060290051;
                                                                                                                                                                                                break label1149;
                                                                                                                                                                                            }

                                                                                                                                                                                            var124 ^= 1253605144;
                                                                                                                                                                                            break label1149;
                                                                                                                                                                                        }

                                                                                                                                                                                        var124 ^= 595101074;
                                                                                                                                                                                        break label1149;
                                                                                                                                                                                    }

                                                                                                                                                                                    var124 ^= 1888884561;
                                                                                                                                                                                    break label1149;
                                                                                                                                                                                }

                                                                                                                                                                                var124 ^= 1526931272;
                                                                                                                                                                                break label1149;
                                                                                                                                                                            }

                                                                                                                                                                            var124 ^= 252655023;
                                                                                                                                                                            break label1149;
                                                                                                                                                                        }

                                                                                                                                                                        var124 ^= 2109825513;
                                                                                                                                                                        break label1149;
                                                                                                                                                                    }

                                                                                                                                                                    var124 ^= 1385313587;
                                                                                                                                                                    break label1149;
                                                                                                                                                                }

                                                                                                                                                                var124 = m120(
                                                                                                                                                                    var124,
                                                                                                                                                                    1879336831
                                                                                                                                                                );
                                                                                                                                                                break label1149;
                                                                                                                                                            }

                                                                                                                                                            var124 ^= 2045324754;
                                                                                                                                                            break label1149;
                                                                                                                                                        }

                                                                                                                                                        var124 ^= 849564771;
                                                                                                                                                        break label1149;
                                                                                                                                                    }

                                                                                                                                                    var124 = m120(
                                                                                                                                                        var124,
                                                                                                                                                        973184477
                                                                                                                                                    );
                                                                                                                                                    break label1149;
                                                                                                                                                }

                                                                                                                                                var124 = m120(
                                                                                                                                                    var124,
                                                                                                                                                    49778411
                                                                                                                                                );
                                                                                                                                                break label1149;
                                                                                                                                            }

                                                                                                                                            var124 ^= 1151187905;
                                                                                                                                            break label1149;
                                                                                                                                        }

                                                                                                                                        var124 ^= 34583447;
                                                                                                                                        break label1149;
                                                                                                                                    }

                                                                                                                                    var124 ^= 53381114;
                                                                                                                                    break label1149;
                                                                                                                                }

                                                                                                                                var124 ^= 1717385241;
                                                                                                                                break label1149;
                                                                                                                            }

                                                                                                                            var124 = m120(
                                                                                                                                var124,
                                                                                                                                997993622
                                                                                                                            );
                                                                                                                            break label1149;
                                                                                                                        }

                                                                                                                        var124 ^= 251637748;
                                                                                                                        break label1149;
                                                                                                                    }

                                                                                                                    var124 ^= 1845396306;
                                                                                                                    break label1149;
                                                                                                                }

                                                                                                                var124 ^= 162427239;
                                                                                                                break label1149;
                                                                                                            }

                                                                                                            var124 = m120(
                                                                                                                var124,
                                                                                                                1295636844
                                                                                                            );
                                                                                                            break label1149;
                                                                                                        }

                                                                                                        var124 ^= 552634170;
                                                                                                    }

                                                                                                    Throwable var25;
                                                                                                    while (true) {
                                                                                                        try {
                                                                                                            Throwable var44 = var10000;
                                                                                                            var25 = var44;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var124
                                                                                                                )
                                                                                                                != 1419468995
                                                                                                                )
                                                                                                             {
                                                                                                                break label1200;
                                                                                                            }

                                                                                                            var124 ^= 1410626297;
                                                                                                            break;
                                                                                                        } catch (Throwable var131) {
                                                                                                            var10000 = var131;
                                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                                var124
                                                                                                            )) {
                                                                                                                case 1419468995:
                                                                                                                    var124 = m120(
                                                                                                                        var124,
                                                                                                                        0
                                                                                                                    );
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    throw new IOException(
                                                                                                                        "Error in hash"
                                                                                                                    );
                                                                                                            }
                                                                                                        }
                                                                                                    }

                                                                                                    CloudDataManager var45 = this;
                                                                                                    byte var96 = (byte)(
                                                                                                        1049042657
                                                                                                            ^ var124
                                                                                                    );
                                                                                                    var45.f104 = (var96 != 0);
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        == -197593335) {
                                                                                                        var124 = 703407959
                                                                                                            ^ var124;
                                                                                                        Throwable var46 = var25;
                                                                                                        throw var46;
                                                                                                    }
                                                                                                    break label1130;
                                                                                                }

                                                                                                while (true) {
                                                                                                    while (
                                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var124
                                                                                                            )
                                                                                                            != 1718788104
                                                                                                    ) {
                                                                                                    }

                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        == (
                                                                                                            1457169341
                                                                                                                ^ var124
                                                                                                        )) {
                                                                                                        int var192 = 1682755243
                                                                                                            ^ var124;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var124
                                                                                                                )
                                                                                                                == 1130957410
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var124
                                                                                                                )
                                                                                                                == (
                                                                                                                    919796016
                                                                                                                        ^ var124
                                                                                                                )) {
                                                                                                            var192 = 1433583498
                                                                                                                ^ var124;
                                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var124
                                                                                                                    )
                                                                                                                    == 22583297
                                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                        var124
                                                                                                                    )
                                                                                                                    == (
                                                                                                                        1097740441
                                                                                                                            ^ var124
                                                                                                                    )) {
                                                                                                                var192 = 59818760
                                                                                                                    ^ var124;
                                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var124
                                                                                                                        )
                                                                                                                        == -848506590
                                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                            var124
                                                                                                                        )
                                                                                                                        == (
                                                                                                                            1414174172
                                                                                                                                ^ var124
                                                                                                                        )
                                                                                                                    )
                                                                                                                 {
                                                                                                                    var192 = 1455963387
                                                                                                                        ^ var124;
                                                                                                                    throw new IllegalAccessException(
                                                                                                                        "double"
                                                                                                                    );
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }

                                                                                            while (true) {
                                                                                                while (
                                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        != -322518663
                                                                                                ) {
                                                                                                }

                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var124
                                                                                                    )
                                                                                                    == (
                                                                                                        787949812
                                                                                                            ^ var124
                                                                                                    )) {
                                                                                                    int var199 = 430856181
                                                                                                        ^ var124;
                                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var124
                                                                                                            )
                                                                                                            == -1164939384
                                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                var124
                                                                                                            )
                                                                                                            == (
                                                                                                                1313427789
                                                                                                                    ^ var124
                                                                                                            )) {
                                                                                                        var199 = 484390949
                                                                                                            ^ var124;
                                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var124
                                                                                                                )
                                                                                                                == -2107059534
                                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                                    var124
                                                                                                                )
                                                                                                                == (
                                                                                                                    408681867
                                                                                                                        ^ var124
                                                                                                                )) {
                                                                                                            var199 = 1873052868
                                                                                                                ^ var124;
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
                                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var124
                                                                                                    )
                                                                                                    != 1336729329
                                                                                            ) {
                                                                                            }

                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var124
                                                                                                )
                                                                                                == (1141884765 ^ var124)
                                                                                                )
                                                                                             {
                                                                                                int var197 = 1828948205
                                                                                                    ^ var124;
                                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        == -4720160
                                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                            var124
                                                                                                        )
                                                                                                        == (
                                                                                                            1460055950
                                                                                                                ^ var124
                                                                                                        )) {
                                                                                                    var197 = 1345136431
                                                                                                        ^ var124;
                                                                                                    throw new IllegalAccessException(
                                                                                                        "double"
                                                                                                    );
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    do {
                                                                                        while (
                                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var124
                                                                                                )
                                                                                                != -817498917
                                                                                        ) {
                                                                                        }
                                                                                    } while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            != (433013517 ^ var124)
                                                                                    );

                                                                                    int var196 = 265065381 ^ var124;
                                                                                    throw new IllegalAccessException(
                                                                                        "double"
                                                                                    );
                                                                                }

                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            != -1921948270
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var124
                                                                                        )
                                                                                        != (175450390 ^ var124)
                                                                                );

                                                                                int var191 = 1978151402 ^ var124;
                                                                                throw new IOException("double");
                                                                            }

                                                                            while (true) {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var124
                                                                                        )
                                                                                        != 434695163
                                                                                ) {
                                                                                }

                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    == (940236245 ^ var124)) {
                                                                                    int var188 = 107063409 ^ var124;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            == -2068491111
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            == (99796877 ^ var124)) {
                                                                                        var188 = 227508134 ^ var124;
                                                                                        throw new IOException("double");
                                                                                    }
                                                                                }
                                                                            }
                                                                        }

                                                                        do {
                                                                            while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    != -758203350
                                                                            ) {
                                                                            }
                                                                        } while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                != (1971436874 ^ var124)
                                                                        );

                                                                        int var169 = 426538552 ^ var124;
                                                                        throw new IOException("double");
                                                                    }

                                                                    CloudDataManager var93 = this;
                                                                    byte var113 = (byte)(223522843 ^ var124);
                                                                    var93.f104 = (var113 != 0);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        == 1788182744) {
                                                                        var124 = 669767561 ^ var124;
                                                                        return;
                                                                    }

                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                != 1788182744
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            != (1433973029 ^ var124)
                                                                    );

                                                                    int var151 = 1487445060 ^ var124;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            != 1931211736
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        != (1272333973 ^ var124)
                                                                );

                                                                int var190 = 787365057 ^ var124;
                                                                throw new RuntimeException("double");
                                                            }

                                                            while (true) {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        != 1944629888
                                                                ) {
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                    == (988864293 ^ var124)) {
                                                                    int var174 = 560693400 ^ var124;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            == -1937532287
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            == (1657357173 ^ var124)) {
                                                                        var174 = 585903631 ^ var124;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                == 131727160
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                == (2099256721 ^ var124)) {
                                                                            var174 = 44374910 ^ var124;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    == -2097733416
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    == (415010532 ^ var124)) {
                                                                                var174 = 581665378 ^ var124;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var124
                                                                                        )
                                                                                        == 1226138099
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var124
                                                                                        )
                                                                                        == (559540020 ^ var124)) {
                                                                                    var174 = 405808787 ^ var124;
                                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            == 466923242
                                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var124
                                                                                            )
                                                                                            == (1367766969 ^ var124)) {
                                                                                        var174 = 665070144 ^ var124;
                                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var124
                                                                                                )
                                                                                                == 1460535025
                                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                    var124
                                                                                                )
                                                                                                == (930833119 ^ var124)
                                                                                            )
                                                                                         {
                                                                                            var174 = 179202627 ^ var124;
                                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var124
                                                                                                    )
                                                                                                    == -142155869
                                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                        var124
                                                                                                    )
                                                                                                    == (
                                                                                                        129368614
                                                                                                            ^ var124
                                                                                                    )) {
                                                                                                var174 = 165101009
                                                                                                    ^ var124;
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
                                                        }

                                                        while (true) {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 312801290
                                                            ) {
                                                            }

                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                == (1781508077 ^ var124)) {
                                                                int var183 = 1287175858 ^ var124;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        == -1680732592
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        == (49981639 ^ var124)) {
                                                                    var183 = 1750365187 ^ var124;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            == 1155988603
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                            == (115082105 ^ var124)) {
                                                                        var183 = 1553407135 ^ var124;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                == -1073034919
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                                == (991762966 ^ var124)) {
                                                                            var183 = 1799499171 ^ var124;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    == 1394563346
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var124
                                                                                    )
                                                                                    == (1786290162 ^ var124)) {
                                                                                var183 = 1139262921 ^ var124;
                                                                                throw new IllegalAccessException(
                                                                                    "double"
                                                                                );
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }

                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 593895267) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                            != (359633513 ^ var124)
                                                    );

                                                    int var182 = 1226939194 ^ var124;
                                                    throw new RuntimeException("double");
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1331645522) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                        == (697083531 ^ var124)) {
                                                        int var170 = 1226843616 ^ var124;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == -802432440
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                == (1876089962 ^ var124)) {
                                                            var170 = 2010127595 ^ var124;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 1600696609
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                    == (636547870 ^ var124)) {
                                                                var170 = 319217218 ^ var124;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        == 1014903345
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                                        == (1023476566 ^ var124)) {
                                                                    var170 = 547806113 ^ var124;
                                                                    throw new IOException("double");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != -197593335) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (804293698 ^ var124)) {
                                                    int var166 = 396590052 ^ var124;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 997161552
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                            == (1957792415 ^ var124)) {
                                                        var166 = 2082704790 ^ var124;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != -726115528) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1736840821 ^ var124)) {
                                                int var164 = 619622893 ^ var124;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 1126635419
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                        == (1249506880 ^ var124)) {
                                                    var164 = 1552326886 ^ var124;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }

                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1886830281) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != (1672586634 ^ var124));

                                    int var163 = 408474285 ^ var124;
                                    throw new IllegalAccessException("double");
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 452162225) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1533779194 ^ var124)) {
                                        int var159 = 1119457156 ^ var124;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 764240163
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (2137081822 ^ var124)) {
                                            var159 = 1254813046 ^ var124;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == -1048460326
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1992763211 ^ var124)) {
                                                var159 = 227018078 ^ var124;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == -1887828878
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124)
                                                        == (1719862508 ^ var124)) {
                                                    var159 = 375203447 ^ var124;
                                                    throw new RuntimeException("double");
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1307533075) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != (1351652432 ^ var124));

                            int var158 = 1970722166 ^ var124;
                            throw new IOException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != -1152266832) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1128087369 ^ var124)) {
                                int var156 = 120040412 ^ var124;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 693419786
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1870097956 ^ var124)) {
                                    var156 = 1789105529 ^ var124;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1029024673) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != (543009485 ^ var124));

                    int var152 = 970809590 ^ var124;
                    throw new RuntimeException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1439382673) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (1643068202 ^ var124)) {
                        int var154 = 2105839434 ^ var124;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == 753061307
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) == (601106558 ^ var124)) {
                            var154 = 198009113 ^ var124;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != -2070442454) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != (2082862762 ^ var124));

            int var153 = 1066510689 ^ var124;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != 1419468995) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var124) != (606406307 ^ var124));

        int var168 = 1525025986 ^ var124;
        throw new IllegalAccessException("double");
    }

    public void refreshVotes() {
        int var63;
        label301: {
            label335: {
                label343: {
                    label297: {
                        label336: {
                            var63 = 1908749963 ^ 1919018889 ^ 175368455;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1320796200) {
                                var63 = 1433256215 ^ var63;
                                JsonObject var1 = CloudDataAPI.getVoteData();
                                JsonObject var5 = var1;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -438843246) {
                                    break label336;
                                }

                                var63 ^= 1035072318;
                                JsonObject var9 = var5;
                                if (var9 == null) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 140005731) {
                                        var63 = 1721371753 ^ var63;
                                        PrintStream var10 = System.err;
                                        String var2 = dqbdudrtxe(m116(), var63);
                                        var10.println(var2);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 1015558696) {
                                            var63 = 1085371285 ^ var63;
                                            NotificationType var11 = NotificationType.DISABLE;
                                            String var42 = dqbdudrtxe(m118(), var63);
                                            String var3 = dqbdudrtxe(m119(), var63);
                                            NotificationManager.post(var11, var42, var3);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 956542594) {
                                                var63 = 1676041136 ^ var63;
                                                CloudDataManager var12 = this;
                                                byte var43 = (byte)(616967776 ^ var63);
                                                var12.f107 = (var43 != 0);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 640774913) {
                                                    var63 = 592009921 ^ var63;
                                                    return;
                                                }

                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 640774913) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1604260694 ^ var63)
                                                );

                                                int var94 = 706790400 ^ var63;
                                                throw new RuntimeException("double");
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 956542594) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (774299121 ^ var63));

                                            int var93 = 979152147 ^ var63;
                                            throw new RuntimeException("double");
                                        }
                                        break label335;
                                    }
                                    break label336;
                                }

                                var63 = 961267346 ^ var63;
                                CloudDataManager var13 = this;
                                Map var14 = var13.f105;
                                var14.clear();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1039768078) {
                                    break label297;
                                }

                                var63 = 2106553666 ^ var63;
                                CloudDataManager var15 = this;
                                Map var16 = var15.f106;
                                var16.clear();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 779997153) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1014736136) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1143897793 ^ var63)) {
                                            int var84 = 1708495460 ^ var63;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 779997153
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1680344887 ^ var63)) {
                                                var84 = 1173253336 ^ var63;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var63 = 1505279150 ^ var63;
                                JsonObject var17 = var5;
                                String var44 = dqbdudrtxe(m111(), var63);
                                byte var18 = (byte)((var17.has(var44)) ? 1 : 0);
                                if (var18 == (2088174930 ^ var63)) {
                                    var63 ^= 52163926;
                                    break label343;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -474469741) {
                                    break label297;
                                }

                                var63 = 422425875 ^ var63;
                                JsonObject var19 = var5;
                                String var45 = dqbdudrtxe(m112(), var63);
                                JsonElement var20 = var19.get(var45);
                                String var21 = var20.toString();
                                String var46 = dqbdudrtxe(m113(), var63);
                                byte var22 = (byte)((var21.equals(var46)) ? 1 : 0);
                                if (var22 != (1700442177 ^ var63)) {
                                    var63 = m120(var63, 439763013);
                                    break label343;
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 718635531) {
                                    break label336;
                                }

                                var63 = 1807334159 ^ var63;
                                JsonObject var23 = var5;
                                String var47 = dqbdudrtxe(m117(), var63);
                                JsonObject var24 = var23.getAsJsonObject(var47);
                                Set var25 = var24.entrySet();
                                CloudDataManager var48 = this;
                                Consumer var49 = par0 -> {
                                    int var23x = 1088402836 ^ 2125642919 ^ 175368455;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) == -1594424927) {
                                        var23x = 1097870265 ^ var23x;
                                        Entry var2x = par0;
                                        Object var9x = var2x.getValue();
                                        JsonElement var10x = (JsonElement)var9x;
                                        JsonObject var11x = var10x.getAsJsonObject();
                                        JsonObject var8x = var11x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) != -1418306453) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) != -1418306453) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) != (600641228 ^ var23x));

                                            int var27x = 809107343 ^ var23x;
                                            throw new IOException("double");
                                        }

                                        var23x = 1813264216 ^ var23x;
                                        CloudDataManager var12x = this;
                                        Map var13x = var12x.f105;
                                        Entry var3x = par0;
                                        Object var15x = var3x.getKey();
                                        JsonObject var5x = var8x;
                                        String var6x = dqbdudrtxe(m95(), var23x);
                                        JsonElement var16x = var5x.get(var6x);
                                        int var17x = var16x.getAsInt();
                                        JsonObject var18x = var8x;
                                        String var7x = dqbdudrtxe(m96(), var23x);
                                        JsonElement var19x = var18x.get(var7x);
                                        int var20x = var19x.getAsInt();
                                        Votes var4x = new Votes(var17x, var20x);
                                        Object var14x = var13x.put(var15x, var4x);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) == -875043160) {
                                            var23x = 785314220 ^ var23x;
                                            return;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) != -1594424927) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) == (491805979 ^ var23x)) {
                                            int var10000x = 1666369271 ^ var23x;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) == -875043160
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var23x) == (1288601615 ^ var23x)) {
                                                var10000x = 1990763323 ^ var23x;
                                                throw new IllegalAccessException();
                                            }
                                        }
                                    }
                                };
                                var25.forEach(var49);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1998084720) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1998084720) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (556399803 ^ var63));

                                    int var82 = 2099629613 ^ var63;
                                    throw new IOException("double");
                                }

                                var63 = 1338531921 ^ var63;
                                JsonObject var26 = var5;
                                String var50 = dqbdudrtxe(m115(), var63);
                                byte var27 = (byte)((var26.has(var50)) ? 1 : 0);
                                if (var27 != (1093364511 ^ var63)) {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 156981498) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 156981498) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (637354296 ^ var63));

                                        int var81 = 1575354787 ^ var63;
                                        throw new IllegalAccessException("double");
                                    }

                                    var63 = 773095066 ^ var63;
                                    JsonObject var28 = var5;
                                    String var51 = dqbdudrtxe(m114(), var63);
                                    JsonArray var29 = var28.getAsJsonArray(var51);
                                    Iterator var30 = var29.iterator();
                                    Iterator var6 = var30;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 2046340139) {
                                        break label335;
                                    }

                                    var63 = 2143757074 ^ var63;

                                    while (true) {
                                        Iterator var31 = var6;
                                        byte var32 = (byte)((var31.hasNext()) ? 1 : 0);
                                        if (var32 == (284702359 ^ var63)) {
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var63)) {
                                                    case 14743868:
                                                        var63 ^= 1872021139;
                                                    case 652476366:
                                                        break label343;
                                                    case 712088028:
                                                        break;
                                                    case 1505459506:
                                                    default:
                                                        break label297;
                                                }
                                            }
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -2017348424) {
                                            break label301;
                                        }

                                        var63 = 1700513741 ^ var63;
                                        Iterator var33 = var6;
                                        Object var34 = var33.next();
                                        JsonElement var35 = (JsonElement)var34;
                                        JsonElement var7 = var35;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1390441773) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1390441773) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (346969905 ^ var63));

                                            int var77 = 1302020709 ^ var63;
                                            throw new RuntimeException("double");
                                        }

                                        var63 = 1423014129 ^ var63;
                                        JsonElement var36 = var7;
                                        JsonObject var37 = var36.getAsJsonObject();
                                        JsonObject var8 = var37;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 194268505) {
                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 194268505) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1943542180 ^ var63));

                                            int var76 = 1488635018 ^ var63;
                                            throw new RuntimeException("double");
                                        }

                                        var63 = 2032641590 ^ var63;
                                        CloudDataManager var38 = this;
                                        Map var39 = var38.f106;
                                        JsonObject var52 = var8;
                                        String var56 = dqbdudrtxe(m109(), var63);
                                        JsonElement var53 = var52.get(var56);
                                        String var54 = var53.getAsString();
                                        JsonObject var57 = var8;
                                        String var4 = dqbdudrtxe(m110(), var63);
                                        JsonElement var58 = var57.get(var4);
                                        boolean var59 = var58.getAsBoolean();
                                        Boolean var60 = var59;
                                        Object var40 = var39.put(var54, var60);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1029079830) {
                                            break label297;
                                        }

                                        var63 ^= 1021990241;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 637261795) {
                                            break label297;
                                        }

                                        var63 = 657256132 ^ var63;

                                        try {
                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var63) != 49130687) {
                                                throw null;
                                            }

                                            throw new RuntimeException();
                                        } catch (RuntimeException var64) {
                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var63)) {
                                                case -924207765:
                                                    var63 = 252257186 ^ var63;
                                                    break;
                                                case 480027074:
                                                    var63 = m120(var63, 898072887);
                                                    break;
                                                default:
                                                    throw new RuntimeException("Error in hash");
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1331648389) {
                                                break label301;
                                            }

                                            var63 ^= 1726751640;
                                        }
                                    }
                                }

                                label294:
                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var63)) {
                                        case 134870576:
                                            break label343;
                                        case 239361703:
                                            var63 ^= 1044880155;
                                            break label343;
                                        case 715042840:
                                        default:
                                            break label294;
                                        case 1855252832:
                                    }
                                }
                            }

                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1320796200) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (1233843705 ^ var63));

                            int var10000 = 1022116888 ^ var63;
                            throw new IllegalAccessException("double");
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 140005731) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1509392390 ^ var63)) {
                                int var95 = 1110103915 ^ var63;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -438843246
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1244302239 ^ var63)) {
                                    var95 = 1440191095 ^ var63;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 718635531
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (488115502 ^ var63)) {
                                        var95 = 1066910011 ^ var63;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 480027074
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1675068206 ^ var63)) {
                                            var95 = 292661206 ^ var63;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 637261795) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (323656484 ^ var63)) {
                            int var86 = 1743386063 ^ var63;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -800623693
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1520299481 ^ var63)) {
                                var86 = 179228192 ^ var63;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -474469741
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1761684175 ^ var63)) {
                                    var86 = 833795303 ^ var63;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -1029079830
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1155289622 ^ var63)) {
                                        var86 = 20401198 ^ var63;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -1039768078
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1306025103 ^ var63)) {
                                            var86 = 1598158916 ^ var63;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                CloudDataManager var41 = this;
                byte var55 = (byte)(2137845765 ^ var63);
                var41.f107 = (var55 != 0);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -77103069) {
                    var63 = 90447474 ^ var63;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -77103069) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != (245694442 ^ var63));

                int var83 = 1482073999 ^ var63;
                throw new IOException("double");
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != 1015558696) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1340204913 ^ var63)) {
                    int var91 = 1964072776 ^ var63;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == 2046340139
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (337328045 ^ var63)) {
                        var91 = 926114824 ^ var63;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) != -1331648389) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (319926512 ^ var63)) {
                int var78 = 1954201009 ^ var63;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -2017348424
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1291986210 ^ var63)) {
                    var78 = 1063972497 ^ var63;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == -924207765
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var63) == (1563089213 ^ var63)) {
                        var78 = 1094642458 ^ var63;
                        throw new IOException("double");
                    }
                }
            }
        }
    }

    public void applyVotes() {
        int var15 = 1534633662 ^ 359350599 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 587233266) {
            var15 = 1336708425 ^ var15;
            CloudDataManager var1 = this;
            byte var3 = (byte)((var1.f107) ? 1 : 0);
            if (var3 != (197952439 ^ var15)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1583619512) {
                    var15 = 1089160041 ^ var15;
                    CloudDataManager var4 = this;
                    List var5 = var4.f102;
                    CloudDataManager var2 = this;
                    Consumer var9 = par0 -> {
                        int var31;
                        label186: {
                            label173: {
                                var31 = 464311728 ^ 2080599154 ^ 175368455;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1860339243) {
                                    var31 ^= 740268763;
                                    ConfigCloudData var2x = par0;
                                    String var9x = var2x.getShareCode();
                                    String var7x = var9x;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 236867826) {
                                        var31 ^= 1809294303;
                                        CloudDataManager var10x = this;
                                        Map var11x = var10x.f105;
                                        String var3x = var7x;
                                        Object var12x = var11x.get(var3x);
                                        Votes var13 = (Votes)var12x;
                                        Votes var8x = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1352879625) {
                                            break label173;
                                        }

                                        var31 ^= 1615166485;
                                        Votes var14 = var8x;
                                        if (var14 != null) {
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1384689314) {
                                                var31 ^= 173193000;
                                                ConfigCloudData var15x = par0;
                                                Votes var21x = var8x;
                                                var15x.setVotes(var21x);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1906658) {
                                                    var31 ^= 151300516;
                                                    CloudDataManager var16x = this;
                                                    Map var17x = var16x.f106;
                                                    String var22x = var7x;
                                                    byte var18x = (byte)((var17x.containsKey(var22x)) ? 1 : 0);
                                                    if (var18x == (1225198424 ^ var31)) {
                                                        while (true) {
                                                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                                case 226356477:
                                                                    var31 = 323455263 ^ var31;
                                                                    return;
                                                                case 559803595:
                                                                    return;
                                                                case 1562279672:
                                                                default:
                                                                    break label173;
                                                                case 1857523374:
                                                            }
                                                        }
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1211652802) {
                                                        var31 ^= 1479607878;
                                                        ConfigCloudData var19x = par0;
                                                        CloudDataManager var23x = this;
                                                        Map var24 = var23x.f106;
                                                        String var4x = var7x;
                                                        Object var25 = var24.get(var4x);
                                                        Boolean var26 = (Boolean)var25;
                                                        boolean var27 = var26;
                                                        var19x.forceSet(var27);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1984927504) {
                                                            var31 = m120(var31, 443298556);

                                                            try {
                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)
                                                                    != 100585631) {
                                                                    throw null;
                                                                }

                                                                throw new RuntimeException();
                                                            } catch (RuntimeException var32) {
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var31)) {
                                                                    case -1845789350:
                                                                        var31 = m120(var31, 360943039);
                                                                        break;
                                                                    case 1523711760:
                                                                        var31 = 1290198518 ^ var31;
                                                                        break;
                                                                    default:
                                                                        throw new IllegalAccessException(
                                                                            "Error in hash"
                                                                        );
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                    != 1038553250) {
                                                                    while (true) {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                                != -771485126
                                                                        ) {
                                                                        }

                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                            == (1113082619 ^ var31)) {
                                                                            int var45 = 866905781 ^ var31;
                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                                    == 1523711760
                                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                        var31
                                                                                    )
                                                                                    == (1177243213 ^ var31)) {
                                                                                var45 = 226718567 ^ var31;
                                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var31
                                                                                        )
                                                                                        == 1038553250
                                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var31
                                                                                        )
                                                                                        == (1237915254 ^ var31)) {
                                                                                    var45 = 1378614824 ^ var31;
                                                                                    throw new RuntimeException("double");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                                        case 184398266:
                                                                            var31 = 503078995 ^ var31;
                                                                            return;
                                                                        case 501678516:
                                                                            return;
                                                                        case 781096812:
                                                                        default:
                                                                            do {
                                                                                while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var31
                                                                                        )
                                                                                        != -1845789350
                                                                                ) {
                                                                                }
                                                                            } while (
                                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                                    != (1426505434 ^ var31)
                                                                            );

                                                                            int var44 = 15918450 ^ var31;
                                                                            throw new IOException("double");
                                                                        case 975137685:
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            label160:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var31)) {
                                                    case 245321853:
                                                        break label186;
                                                    case 268259355:
                                                        var31 ^= 1545036225;
                                                        break label186;
                                                    case 1440919541:
                                                        break;
                                                    case 1527368220:
                                                    default:
                                                        break label160;
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 236867826) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (613221749 ^ var31)) {
                                        int var38 = 863382136 ^ var31;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1384689314
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1471318244 ^ var31)) {
                                            var38 = 519843148 ^ var31;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1906658
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (388347708 ^ var31)) {
                                                var38 = 1566737290 ^ var31;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1211652802
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == (1208717440 ^ var31)
                                                    )
                                                 {
                                                    var38 = 783455747 ^ var31;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == 1860339243
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                            == (590744559 ^ var31)) {
                                                        var38 = 1294023149 ^ var31;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) == -1984927504
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var31)
                                                                == (750739800 ^ var31)) {
                                                            var38 = 643451648 ^ var31;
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
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != 1352879625) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1492787656 ^ var31));

                            int var48 = 1887626209 ^ var31;
                            throw new IOException("double");
                        }

                        ConfigCloudData var20x = par0;
                        byte var5x = (byte)(373715989 ^ var31);
                        byte var6x = (byte)(373715989 ^ var31);
                        Votes var28 = new Votes(var5x, var6x);
                        var20x.setVotes(var28);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1305239384) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != -1305239384) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var31) != (1156573604 ^ var31));

                            int var10000x = 2135789785 ^ var31;
                            throw new IOException("double");
                        } else {
                            var31 = 1275524690 ^ var31;
                        }
                    };
                    var5.forEach(var9);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1497237234) {
                        var15 ^= 170246799;
                        CloudDataManager var6 = this;
                        List var7 = var6.f103;
                        CloudDataManager var10 = this;
                        Consumer var11 = par0 -> {
                            int var34;
                            label154: {
                                label161: {
                                    var34 = 1919229207 ^ 983996725 ^ 175368455;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 360933674) {
                                        var34 = 28048893 ^ var34;
                                        ScriptCloudData var2x = par0;
                                        String var9x = var2x.getShareCode();
                                        String var7x = var9x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 417105602) {
                                            break label161;
                                        }

                                        var34 = 250294365 ^ var34;
                                        CloudDataManager var10x = this;
                                        Map var11x = var10x.f105;
                                        String var3x = var7x;
                                        Object var12x = var11x.get(var3x);
                                        Votes var13 = (Votes)var12x;
                                        Votes var8x = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1870988330) {
                                            var34 = 2055643540 ^ var34;
                                            Votes var14 = var8x;
                                            if (var14 == null) {
                                                var34 = m120(var34, 1044371378);
                                                ScriptCloudData var20x = par0;
                                                byte var5x = (byte)(155834019 ^ var34);
                                                byte var6x = (byte)(155834019 ^ var34);
                                                Votes var28 = new Votes(var5x, var6x);
                                                var20x.setVotes(var28);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1246672152) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1246672152) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                            != (1562223257 ^ var34)
                                                    );

                                                    int var47 = 340748610 ^ var34;
                                                    throw new IOException("double");
                                                }

                                                var34 = 173669141 ^ var34;
                                                return;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -1146091383) {
                                                break label154;
                                            }

                                            var34 = 1983160027 ^ var34;
                                            ScriptCloudData var15x = par0;
                                            Votes var21x = var8x;
                                            var15x.setVotes(var21x);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 169147986) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 169147986) {
                                                    }
                                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != (90255039 ^ var34));

                                                int var44 = 403235978 ^ var34;
                                                throw new IOException("double");
                                            }

                                            var34 = 2139119861 ^ var34;
                                            CloudDataManager var16x = this;
                                            Map var17x = var16x.f106;
                                            String var22x = var7x;
                                            byte var18x = (byte)((var17x.containsKey(var22x)) ? 1 : 0);
                                            if (var18x != (1052966719 ^ var34)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -166200839) {
                                                    while (true) {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 411135408) {
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                            == (887808871 ^ var34)) {
                                                            int var42 = 1031879773 ^ var34;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -166200839
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34)
                                                                    == (1123777651 ^ var34)) {
                                                                var42 = 553981558 ^ var34;
                                                                throw new IllegalAccessException("double");
                                                            }
                                                        }
                                                    }
                                                }

                                                var34 = 1707218885 ^ var34;
                                                ScriptCloudData var19x = par0;
                                                CloudDataManager var23x = this;
                                                Map var24 = var23x.f106;
                                                String var4x = var7x;
                                                Object var25 = var24.get(var4x);
                                                Boolean var26 = (Boolean)var25;
                                                boolean var27 = var26;
                                                var19x.forceSet(var27);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -670611502) {
                                                    break label154;
                                                }

                                                var34 = 534426206 ^ var34;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var34) != 90655559) {
                                                        throw null;
                                                    }

                                                    throw new IOException();
                                                } catch (IOException var32) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var34)) {
                                                        case 628226666:
                                                            var34 = 1209839374 ^ var34;
                                                            break;
                                                        case 651351330:
                                                            var34 = m120(var34, 1214827239);
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1704231448) {
                                                    var34 = 262323701 ^ var34;
                                                    return;
                                                }
                                                break label161;
                                            }

                                            label151:
                                            while (true) {
                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var34)) {
                                                    case 161083464:
                                                        var34 = 1037226633 ^ var34;
                                                        return;
                                                    case 1087051914:
                                                    default:
                                                        break label151;
                                                    case 1608164409:
                                                        break;
                                                    case 2092799293:
                                                        return;
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 360933674) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1603084949 ^ var34)) {
                                            int var10000x = 1936690363 ^ var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 1870988330
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1818496427 ^ var34)) {
                                                var10000x = 1660828570 ^ var34;
                                                throw new IllegalAccessException("double");
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != 1704231448) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1908673467 ^ var34)) {
                                        int var48 = 2008057052 ^ var34;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 628226666
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1060779251 ^ var34)) {
                                            var48 = 1823372200 ^ var34;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 651351330
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (1025689196 ^ var34)) {
                                                var48 = 1847646897 ^ var34;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == 417105602
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (293497219 ^ var34)) {
                                                    var48 = 1036809983 ^ var34;
                                                    throw new IllegalAccessException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) != -670611502) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (471886099 ^ var34)) {
                                    int var45 = 1520011527 ^ var34;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == -1146091383
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var34) == (882981375 ^ var34)) {
                                        var45 = 1166646270 ^ var34;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        };
                        var7.forEach(var11);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 135271050) {
                            var15 ^= 56736417;
                            CloudDataManager var8 = this;
                            byte var12 = (byte)(1113831664 ^ var15);
                            var8.f107 = (var12 != 0);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 320718722) {
                                var15 = 1927816849 ^ var15;
                                return;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 135271050) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (2040963626 ^ var15)) {
                            int var21 = 1372944039 ^ var15;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 1497237234
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1515488205 ^ var15)) {
                                var21 = 1812168 ^ var15;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == 320718722
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) == (1172106270 ^ var15)) {
                                    var21 = 1417646544 ^ var15;
                                    throw new IllegalAccessException();
                                }
                            }
                        }
                    }
                }
            } else {
                label62:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var15)) {
                        case 115094782:
                            var15 = 994516438 ^ var15;
                            return;
                        case 404989538:
                            break;
                        case 1281185778:
                        default:
                            break label62;
                        case 2049501945:
                            return;
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 1583619512) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (725953003 ^ var15));

            int var20 = 1921632718 ^ var15;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != 587233266) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var15) != (478351794 ^ var15));

            int var10000 = 1787937010 ^ var15;
            throw new RuntimeException("double");
        }
    }

    public List<ConfigCloudData> getCloudConfigs() {
        int var5 = 768445072 ^ 1132142374 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 640411019) {
            var5 = 2117555028 ^ var5;
            CloudDataManager var1 = this;
            return var1.f102;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -678330584) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1075820937 ^ var5)) {
                int var10000 = 304926524 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 640411019
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (961803831 ^ var5)) {
                    var10000 = 760950454 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public List<ScriptCloudData> getCloudScripts() {
        int var5 = 812897037 ^ 1109217548 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1058318285) {
            var5 = 2062775879 ^ var5;
            CloudDataManager var1 = this;
            return var1.f103;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 393275912) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (877322645 ^ var5)) {
                int var10000 = 2098253355 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1058318285
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (940057220 ^ var5)) {
                    var10000 = 1674735158 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public boolean isRefreshing() {
        int var5 = 352280420 ^ 1257539255 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1547598174) {
            var5 = 1134800924 ^ var5;
            CloudDataManager var1 = this;
            return var1.f104;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1092876736) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1842921066 ^ var5)) {
                int var10000 = 51715691 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1547598174
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (283774015 ^ var5)) {
                    var10000 = 1126975891 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    public Map<String, Votes> getVoteMap() {
        int var5 = 1394627106 ^ 367646941 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1708335042) {
            var5 = 1848242642 ^ var5;
            CloudDataManager var1 = this;
            return var1.f105;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 345805137) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (999508001 ^ var5)) {
                int var10000 = 1949101916 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1708335042
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1797205362 ^ var5)) {
                    var10000 = 932029955 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public Map<String, Boolean> getUserVoteMap() {
        int var5 = 1639744254 ^ 47510817 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1222440643) {
            var5 = 1611579093 ^ var5;
            CloudDataManager var1 = this;
            return var1.f106;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1219035240) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1204418900 ^ var5)) {
                int var10000 = 331864518 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1222440643
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (461765724 ^ var5)) {
                    var10000 = 467362753 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public boolean isRefreshedVotes() {
        int var5 = 1154440031 ^ 836115497 ^ 175368455;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -78285941) {
            var5 = 1626527294 ^ var5;
            CloudDataManager var1 = this;
            return var1.f107;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -78285941) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1663290450 ^ var5)) {
                int var10000 = 329257864 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -54279560
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (603408165 ^ var5)) {
                    var10000 = 418034973 ^ var5;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    static {
        f111[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f111[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f111[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f111[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f111[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f111[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f111[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f111[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f111[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f111[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f111[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f111[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f111[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-3396725090026887144L).nextInt();
        f108 = 1696147243 ^ var3;
    }

    public static String dqbdudrtxe(byte[] par0, int par1) {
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
            byte[] var27 = f110;
            int var31 = var7;
            byte[] var34 = f110;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m94() {
        return new byte[]{42, 107, 37, 46};
    }

    private static byte[] m95() {
        return new byte[]{-32, -90, 18, 111, 19, 43, 16, 105, 29, 48, 23, 109, 30, 55, 21, 104};
    }

    private static byte[] m96() {
        return new byte[]{-32, -90, 18, 126, 19, 52, 16, 104, 29, 49, 23, 111, 30, 61, 21, 111, 27, 57, 17, 111};
    }

    private static byte[] m97() {
        return new byte[]{-26, -93, 17, 107, 31, 58, 23, 111, 31, 47, 18, 127, 28, 44};
    }

    private static byte[] m98() {
        return new byte[]{
            -31,
            -89,
            28,
            121,
            19,
            45,
            29,
            104,
            30,
            54,
            22,
            120,
            28,
            32,
            22,
            73,
            24,
            42,
            16,
            110,
            19,
            56,
            28,
            111,
            18,
            55,
            17,
            122,
            25,
            63,
            19,
            114
        };
    }

    private static byte[] m99() {
        return new byte[]{-27, -89, 18, 119, 28, 49, 17, 113, 24, 56};
    }

    private static byte[] m100() {
        return new byte[]{
            -27, -90, 17, 124, 30, 59, 20, 100, 30, 57, 23, 104, 28, 54, 16, 111, 19, 43, 20, 117, 30, 50, 17, 117
        };
    }

    private static byte[] m101() {
        return new byte[]{
            -27,
            -95,
            20,
            88,
            18,
            52,
            18,
            114,
            27,
            41,
            20,
            127,
            27,
            126,
            29,
            94,
            29,
            55,
            20,
            119,
            27,
            56,
            20,
            114,
            18,
            63,
            18,
            110
        };
    }

    private static byte[] m102() {
        return new byte[]{
            -27,
            -95,
            20,
            93,
            18,
            57,
            18,
            116,
            27,
            48,
            20,
            126,
            27,
            58,
            29,
            61,
            29,
            44,
            20,
            118,
            27,
            126,
            20,
            105,
            18,
            61,
            18,
            105,
            27,
            46,
            20,
            114,
            27,
            59,
            29,
            107,
            29,
            61,
            20,
            57,
            27,
            61,
            20,
            116,
            18,
            54,
            18,
            123,
            27,
            53,
            20,
            124,
            27,
            126,
            29,
            121,
            29,
            57,
            20,
            109,
            27,
            63
        };
    }

    private static byte[] m103() {
        return new byte[]{
            -20,
            -91,
            16,
            81,
            18,
            46,
            17,
            113,
            31,
            63,
            20,
            59,
            27,
            60,
            21,
            104,
            25,
            126,
            29,
            113,
            31,
            53,
            29,
            62,
            30,
            60,
            16,
            119,
            27,
            42,
            20,
            119,
            26,
            127,
            22,
            125,
            18,
            53,
            16,
            106,
            18,
            53,
            17,
            121,
            31,
            115,
            20,
            114,
            27,
            61,
            21,
            58,
            25,
            61,
            29,
            115,
            31,
            53,
            29,
            107,
            30,
            60
        };
    }

    private static byte[] m104() {
        return new byte[]{-27, -93, 16, 117, 27, 59, 20, 112, 27, 63};
    }

    private static byte[] m105() {
        return new byte[]{-27, -90, 17, 115, 27, 55, 18, 111, 27, 62};
    }

    private static byte[] m106() {
        return new byte[]{-27, -90, 17, 36};
    }

    private static byte[] m107() {
        return new byte[]{-32, -96, 19, 108, 26, 53, 17, 120, 27, 45, 17, 125, 27, 4, 19, 121, 29, 53, 17, 126, 28, 63};
    }

    private static byte[] m108() {
        return new byte[]{-29, -93, 23, 124, 24, 59, 19, 126, 29, 40, 18, 67, 29, 60, 17, 104, 19, 51, 18, 122, 24, 52};
    }

    private static byte[] m109() {
        return new byte[]{-27, -96, 29, 108, 19, 52, 18, 120, 31, 46, 20, 127, 18, 5, 28, 122, 29, 51, 16, 125, 27, 58};
    }

    private static byte[] m110() {
        return new byte[]{-27, -96, 29, 106, 19, 44, 18, 111, 31, 51, 20, 110, 18, 63};
    }

    private static byte[] m111() {
        return new byte[]{-26, -92, 29, 117, 27, 51, 17, 121, 25, 61, 23, 119, 18, 52, 20, 106};
    }

    private static byte[] m112() {
        return new byte[]{-27, -93, 21, 125, 30, 48, 23, 113, 29, 58, 20, 112, 26, 60, 17, 105};
    }

    private static byte[] m113() {
        return new byte[]{-27, -93, 21, 69, 30, 2};
    }

    private static byte[] m114() {
        return new byte[]{-27, -84, 19, 110, 30, 52, 16, 104, 31, 61, 20, 114};
    }

    private static byte[] m115() {
        return new byte[]{-27, -92, 28, 107, 25, 50, 17, 111, 27, 63, 20, 122};
    }

    private static byte[] m116() {
        return new byte[]{
            -27,
            -90,
            19,
            81,
            30,
            62,
            29,
            116,
            29,
            54,
            23,
            125,
            19,
            59,
            17,
            54,
            25,
            40,
            20,
            115,
            28,
            114,
            17,
            104,
            18,
            61,
            18,
            107,
            24,
            47,
            28,
            115,
            30,
            54,
            22,
            111,
            27,
            60,
            19,
            55,
            30,
            41,
            29,
            114,
            29,
            46,
            23,
            113,
            19,
            49,
            17,
            113,
            25,
            124,
            20,
            120,
            28,
            51,
            17,
            110,
            18,
            57
        };
    }

    private static byte[] m117() {
        return new byte[]{-26, -96, 28, 122, 28, 52, 16, 121, 26, 63, 17, 126, 29, 58, 21, 104};
    }

    private static byte[] m118() {
        return new byte[]{
            -27,
            -91,
            28,
            94,
            25,
            55,
            28,
            119,
            30,
            38,
            20,
            123,
            19,
            120,
            22,
            93,
            19,
            50,
            17,
            120,
            27,
            60,
            28,
            116,
            25,
            60,
            28,
            107
        };
    }

    private static byte[] m119() {
        return new byte[]{
            -27,
            -91,
            28,
            91,
            25,
            58,
            28,
            113,
            30,
            63,
            20,
            122,
            19,
            60,
            22,
            62,
            19,
            41,
            17,
            121,
            27,
            122,
            28,
            111,
            25,
            62,
            28,
            108,
            30,
            33,
            20,
            118,
            19,
            61,
            22,
            104,
            19,
            56,
            17,
            54,
            27,
            44,
            28,
            114,
            25,
            47,
            28,
            113,
            30,
            61,
            20,
            120,
            19,
            120,
            22,
            122,
            19,
            60,
            17,
            98,
            27,
            59
        };
    }

    private static int m120(int par0, int par1) {
        return par0 ^ par1;
    }
}
