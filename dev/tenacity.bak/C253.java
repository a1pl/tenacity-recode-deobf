package dev.tenacity;

import java.awt.Desktop;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C253 {
    private static int f1531;
    private transient int f1532;
    private static byte[] f1533 = m1306();
    private static String[] f1534 = new String[13];

    public C253() {
        super();
        int var4 = 2052664371 ^ 1950787451;
        
        
        var4 = m1317(var4, 949664692);
        var4 = 1311555008 ^ 309248314 ^ Integer.parseInt("1791446022");
        this.f1532 = 719436172 ^ f1531;

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 161626221:
                    var4 = 1029359238 ^ var4;
                case 870898221:
                    return;
                case 453018325:
                default:
                    throw new IllegalAccessException();
                case 1702401392:
            }
        }
    }

    public static void copy(String par0) {
        int var8 = 1395378187 ^ 1317700536 ^ 1714322567;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -596002397) {
            var8 ^= 2145475802;
            Toolkit var1 = Toolkit.getDefaultToolkit();
            Clipboard var4 = var1.getSystemClipboard();
            String var3 = par0;
            StringSelection var2 = new StringSelection(var3);
            Object var5 = null;
            var4.setContents(var2, (ClipboardOwner)var5);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == 594763632) {
                var8 = 1714856392 ^ var8;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != 594763632) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (795917590 ^ var8)) {
                int var10000 = 1290530379 ^ var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -596002397
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (1823885429 ^ var8)) {
                    var10000 = 1880658088 ^ var8;
                    throw new IOException();
                }
            }
        }
    }

    public static String getClipboardString() {
        int var22 = 1500792820 ^ 1671116299 ^ 1714322567;
        var22 = 731897923 ^ var22;
        Toolkit var0 = Toolkit.getDefaultToolkit();
        Clipboard var5 = var0.getSystemClipboard();
        Clipboard var2 = var5;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1158190629) {
            var22 ^= 452728664;
            Clipboard var6 = var2;
            Object var1 = null;
            Transferable var7 = var6.getContents(var1);
            Transferable var3 = var7;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1830277915) {
                var22 ^= 1091047392;
                Transferable var8 = var3;
                if (var8 == null) {
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                            case 109778695:
                                var22 ^= 403382856;
                                return lyfbnpvkhk(m1308(), var22);
                            case 1031247163:
                                return lyfbnpvkhk(m1308(), var22);
                            case 1420989700:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -707173782) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1071421899 ^ var22));

                                int var36 = 47809303 ^ var22;
                                throw new IOException("double");
                            case 2018954300:
                        }
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1700244505) {
                    var22 ^= 263764758;
                    Transferable var9 = var3;
                    DataFlavor var18 = DataFlavor.stringFlavor;
                    byte var10 = var9.isDataFlavorSupported(var18);
                    if (var10 == (588402325 ^ var22)) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 412251305) {
                            var22 ^= 397646174;
                            return lyfbnpvkhk(m1308(), var22);
                        }
                    } else {
                        label124: {
                            var22 = 1117514688 ^ var22;

                            try {
                                Transferable var12 = var3;
                                DataFlavor var19 = DataFlavor.stringFlavor;
                                Object var13 = var12.getTransferData(var19);
                                String var14 = (String)var13;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 206383787) {
                                    var22 ^= 993167640;
                                    return var14;
                                }
                            } catch (Exception var23) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                    case 206383787:
                                        var22 = 2034038444 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -978673720) {
                                            var22 = 658136608 ^ var22;
                                            var23.printStackTrace();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -59216183) {
                                                var22 = 1857554512 ^ var22;
                                                return lyfbnpvkhk(m1307(), var22);
                                            }

                                            do {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -59216183) {
                                                }
                                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1801091277 ^ var22));

                                            int var33 = 853810131 ^ var22;
                                            throw new RuntimeException("double");
                                        }
                                        break label124;
                                    default:
                                        throw new IllegalAccessException("Error in hash");
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 206383787) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (871676993 ^ var22)) {
                                    int var34 = 570391965 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1525760423
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1174466340 ^ var22)) {
                                        var34 = 1241731084 ^ var22;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1158190629) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (393942806 ^ var22)) {
                int var10000 = 1966837462 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 412251305
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1483717064 ^ var22)) {
                    var10000 = 123650231 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -978673720
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (934020300 ^ var22)) {
                        var10000 = 484935898 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1830277915
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (54414868 ^ var22)) {
                            var10000 = 86797789 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1984418742
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (203614580 ^ var22)) {
                                var10000 = 1592689554 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1700244505
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (704239427 ^ var22)) {
                                    var10000 = 1904836000 ^ var22;
                                    throw new RuntimeException();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void openLink(String par0) {
        int var9;
        var9 = 402972578 ^ 284823681 ^ 1714322567;
        label135:
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1988468003) {
            var9 = 496154461 ^ var9;

            label138: {
                try {
                    Desktop var1 = Desktop.getDesktop();
                    String var2 = par0;
                    URI var6 = URI.create(var2);
                    var1.browse(var6);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1710217269) {
                        break label138;
                    }

                    var9 ^= 450793335;
                } catch (IOException var11) {
                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                        case -1710217269:
                            var9 = 487191549 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1918875683) {
                                break label135;
                            }

                            var9 ^= 1217864475;
                            var11.printStackTrace();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 921084153) {
                                break label135;
                            }

                            var9 = 748138016 ^ var9;
                            return;
                        default:
                            throw new RuntimeException("Error in hash");
                    }
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1290034291) {
                    label126:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                            case 211757055:
                                var9 ^= 774117348;
                                break label126;
                            case 367732273:
                                break;
                            case 949498099:
                                break label126;
                            case 1968361601:
                            default:
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 1381749240) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != (1239130088 ^ var9));

                                int var18 = 1539870767 ^ var9;
                                throw new RuntimeException("double");
                        }
                    }

                    try {
                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var9) != 183888053) {
                            throw null;
                        }

                        throw new RuntimeException();
                    } catch (RuntimeException var10) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var9)) {
                            case -372207469:
                                var9 = m1317(var9, 1541770267);
                                break;
                            case 1036313426:
                                var9 = m1317(var9, 1634140771);
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 922546249) {
                        label119:
                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                                case 189883630:
                                    var9 = 747955254 ^ var9;
                                    return;
                                case 372664639:
                                default:
                                    break label119;
                                case 1343435291:
                                    break;
                                case 1942800632:
                                    return;
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != -1710217269) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (164823387 ^ var9)) {
                    int var19 = 1316671938 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 922546249
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (802820829 ^ var9)) {
                        var19 = 1936162645 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1290034291
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (516140120 ^ var9)) {
                            var19 = 1898389868 ^ var9;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1036313426
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (887876768 ^ var9)) {
                                var19 = 1502592522 ^ var9;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) != 921084153) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (987861610 ^ var9)) {
                int var10000 = 491910368 ^ var9;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1918875683
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (135300138 ^ var9)) {
                    var10000 = 71477081 ^ var9;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == 1988468003
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1693178193 ^ var9)) {
                        var10000 = 2053477532 ^ var9;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == -372207469
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var9) == (1355004066 ^ var9)) {
                            var10000 = 2020225633 ^ var9;
                            throw new IOException("double");
                        }
                    }
                }
            }
        }
    }

    public static void openFolder(File par0) {
        int var16;
        label142: {
            var16 = 967323212 ^ 109942544 ^ 1714322567;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -933351718) {
                var16 ^= 775445410;
                File var1 = par0;
                byte var5 = var1.exists();
                if (var5 == (1999871609 ^ var16)) {
                    var16 = 1862179520 ^ var16;
                    C134 var9 = C134.WARNING;
                    String var12 = lyfbnpvkhk(m1309(), var16);
                    String var13 = lyfbnpvkhk(m1310(), var16);
                    C435.post(var9, var12, var13);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -832035384) {
                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -832035384) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != (2136031983 ^ var16));

                        int var34 = 2015551449 ^ var16;
                        throw new IllegalAccessException("double");
                    }

                    var16 = 555253962 ^ var16;
                    File var10 = par0;
                    boolean var11 = var10.mkdirs();
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -961797223) {
                        var16 = 572098293 ^ var16;
                        return;
                    }
                    break label142;
                }

                label129:
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1180896309) {
                    var16 ^= 461712572;

                    try {
                        Desktop var6 = Desktop.getDesktop();
                        File var2 = par0;
                        var6.open(var2);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1706399275) {
                            break label129;
                        }

                        var16 ^= 1189211091;
                    } catch (IOException var18) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                            case 1706399275:
                                var16 ^= 1364443025;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -282563935) {
                                    var16 = 1631758003 ^ var16;
                                    RuntimeException var8 = new RuntimeException(var18);
                                    throw var8;
                                }
                                break label142;
                            default:
                                throw new RuntimeException("Error in hash");
                        }
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1387972785) {
                        var16 = 1640297640 ^ var16;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var16) != 40790835) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var17) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var16)) {
                                case 1553821170:
                                    var16 = m1317(var16, 852798876);
                                    break;
                                case 2141391402:
                                    var16 = m1317(var16, 917725543);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -902299373) {
                            var16 = m1317(var16, 1670054564);
                            return;
                        }
                    }
                    break label142;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != 1706399275) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (301939007 ^ var16)) {
                    int var10000 = 1518628523 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -933351718
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (811057810 ^ var16)) {
                        var10000 = 1105716106 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -1180896309
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (782656112 ^ var16)) {
                            var10000 = 1520873750 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1553821170
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (151605776 ^ var16)) {
                                var10000 = 1473692029 ^ var16;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) != -902299373) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (816668679 ^ var16)) {
                int var27 = 202099166 ^ var16;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -698346448
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (939634817 ^ var16)) {
                    var27 = 464603852 ^ var16;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -282563935
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1961258581 ^ var16)) {
                        var27 = 78842876 ^ var16;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 1387972785
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (842071582 ^ var16)) {
                            var27 = 306379131 ^ var16;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -961797223
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (2049799986 ^ var16)) {
                                var27 = 31119650 ^ var16;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == 2141391402
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (485318599 ^ var16)) {
                                    var27 = 185828323 ^ var16;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == -448962758
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var16) == (1940840919 ^ var16)) {
                                        var27 = 1780318960 ^ var16;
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

    public static void deleteFile(File par0) {
        int var25;
        label347: {
            var25 = 1312057984 ^ 241844119 ^ 1714322567;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 864111745) {
                var25 ^= 1121534192;
                File var1 = par0;
                byte var7 = var1.exists();
                if (var7 != (1688824160 ^ var25)) {
                    label302: {
                        label301: {
                            label300: {
                                label332: {
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 625691395) {
                                        var25 ^= 276606998;
                                        byte var8 = (byte)(1960171894 ^ var25);
                                        byte var5 = var8;
                                        label275:
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1498494029) {
                                            var25 = 1980742069 ^ var25;

                                            label323: {
                                                try {
                                                    File var9 = par0;
                                                    byte var10 = var9.delete();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 382928408) {
                                                        break label332;
                                                    }

                                                    var25 ^= 1220555138;
                                                    var5 = var10;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1355975178) {
                                                        break label300;
                                                    }

                                                    var25 ^= 1504810922;
                                                } catch (Exception var29) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                        case 382928408:
                                                            var25 ^= 503244621;
                                                            break;
                                                        case 1355975178:
                                                            var25 ^= 1430181583;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -115065744) {
                                                        break label300;
                                                    }

                                                    var25 = 333073075 ^ var25;
                                                    var29.printStackTrace();
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1744202216) {
                                                        break label301;
                                                    }

                                                    var25 = 2099294355 ^ var25;
                                                    break label323;
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1654769832) {
                                                    break label332;
                                                }

                                                var25 = 928284853 ^ var25;

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 128892073) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var28) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                        case -1045370029:
                                                            var25 = m1317(var25, 1556458781);
                                                            break;
                                                        case 670708465:
                                                            var25 = 849449 ^ var25;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 664634297) {
                                                    break label300;
                                                }

                                                var25 = 1429065177 ^ var25;
                                            }

                                            byte var11 = var5;
                                            if (var11 != (1910406574 ^ var25)) {
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1896616589) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1896616589) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                            != (1055079028 ^ var25)
                                                    );

                                                    int var47 = 2139683320 ^ var25;
                                                    throw new IOException("double");
                                                }

                                                var25 = 909734633 ^ var25;
                                                C134 var13 = C134.SUCCESS;
                                                String var17 = lyfbnpvkhk(m1311(), var25);
                                                String var19 = lyfbnpvkhk(m1312(), var25);
                                                float var21 = 4.0F;
                                                C435.post(var13, var17, var19, var21);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1060665914) {
                                                    do {
                                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1060665914) {
                                                        }
                                                    } while (
                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                            != (2114886167 ^ var25)
                                                    );

                                                    int var46 = 1338185632 ^ var25;
                                                    throw new IOException("double");
                                                }

                                                label285:
                                                while (true) {
                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                        case 189786750:
                                                            var25 ^= 67762290;
                                                            break label285;
                                                        case 831742010:
                                                        default:
                                                            break label301;
                                                        case 1268789828:
                                                            break;
                                                        case 1867799656:
                                                            break label285;
                                                    }
                                                }

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 60734744) {
                                                        throw null;
                                                    }

                                                    throw new RuntimeException();
                                                } catch (RuntimeException var27) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                        case -569490383:
                                                            var25 = 2006701957 ^ var25;
                                                            break;
                                                        case 527940010:
                                                            var25 = 263514166 ^ var25;
                                                            break;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1657862170) {
                                                    break label275;
                                                }

                                                var25 = 1738495415 ^ var25;
                                            } else {
                                                var25 = m1317(var25, 997912436);
                                                C134 var12 = C134.WARNING;
                                                String var2 = lyfbnpvkhk(m1313(), var25);
                                                String var3 = lyfbnpvkhk(m1314(), var25);
                                                float var4 = 4.0F;
                                                C435.post(var12, var2, var3, var4);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1428461266) {
                                                    break label302;
                                                }

                                                var25 ^= 1633802350;
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1579832737) {
                                                var25 = m1317(var25, 688320302);

                                                try {
                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var25) != 43477379) {
                                                        throw null;
                                                    }

                                                    throw new IllegalAccessException();
                                                } catch (IllegalAccessException var26) {
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                        case 371010768:
                                                            var25 = 1970253360 ^ var25;
                                                            break;
                                                        case 1006679138:
                                                            var25 = 808197414 ^ var25;
                                                            break;
                                                        default:
                                                            throw new RuntimeException("Error in hash");
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1117758125) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1117758125
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                != (1309396410 ^ var25)
                                                        );

                                                        int var48 = 703168226 ^ var25;
                                                        throw new RuntimeException("double");
                                                    }

                                                    var25 = 1872425355 ^ var25;
                                                    return;
                                                }
                                            }
                                            break label302;
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 625691395) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (903851914 ^ var25)) {
                                            int var43 = 1386339179 ^ var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1498494029
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (51769287 ^ var25)) {
                                                var43 = 222356978 ^ var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1657862170
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1728851541 ^ var25)
                                                    )
                                                 {
                                                    var43 = 2069746512 ^ var25;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1654769832) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (416408345 ^ var25)) {
                                        int var58 = 1453649861 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 382928408
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1867579520 ^ var25)) {
                                            var58 = 1373253458 ^ var25;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -569490383) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (64197090 ^ var25)) {
                                    int var53 = 1129602425 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -115065744
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1028579528 ^ var25)) {
                                        var53 = 1255792693 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 664634297
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1545379949 ^ var25)) {
                                            var53 = 568060219 ^ var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 670708465
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1912018345 ^ var25)) {
                                                var53 = 796702716 ^ var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1355975178
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (423128860 ^ var25)) {
                                                    var53 = 1817864639 ^ var25;
                                                    throw new IOException();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1744202216) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (49404883 ^ var25)) {
                                int var41 = 1054116086 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1044918008
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1435353431 ^ var25)) {
                                    var41 = 2029307430 ^ var25;
                                    throw new IOException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1006679138) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1931207571 ^ var25)) {
                            int var49 = 1030802400 ^ var25;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1579832737
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (913255692 ^ var25)) {
                                var49 = 1321809639 ^ var25;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1045370029
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1749246217 ^ var25)) {
                                    var49 = 1265579578 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 1428461266
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (35123914 ^ var25)) {
                                        var49 = 1763708955 ^ var25;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                label314:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                        case 50878595:
                            var25 ^= 514795150;
                            break label347;
                        case 509855535:
                        default:
                            break label314;
                        case 1438317765:
                            break label347;
                        case 1643512131:
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 864111745) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (347168366 ^ var25));

            int var10000 = 1602965941 ^ var25;
            throw new IllegalAccessException("double");
        }

        C134 var16 = C134.WARNING;
        String var18 = lyfbnpvkhk(m1315(), var25);
        String var20 = lyfbnpvkhk(m1316(), var25);
        float var22 = 4.0F;
        C435.post(var16, var18, var20, var22);
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -801996941) {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 527940010) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1231650302 ^ var25)) {
                    int var39 = 793567428 ^ var25;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -801996941
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1904895843 ^ var25)) {
                        var39 = 755008408 ^ var25;
                        throw new IllegalAccessException("double");
                    }
                }
            }
        } else {
            var25 = 1647359439 ^ var25;
        }
    }

    static {
        f1534[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1534[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f1534[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f1534[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f1534[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f1534[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f1534[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f1534[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f1534[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f1534[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f1534[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f1534[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f1534[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(4991190366688818568L).nextInt();
        f1531 = 2111671254 ^ var3;
    }

    public static String lyfbnpvkhk(byte[] par0, int par1) {
        int var2 = par1;
        String var10 = Integer.toString(var2);
        byte[] var11 = var10.getBytes();
        byte[] var8 = var11;
        byte var12 = 0;
        int var9 = var12;

        while (true) {
            int var13 = var9;
            byte[] var3 = par0;
            int var17 = var3.length;
            if (var13 >= var17) {
                byte[] var4 = par0;
                Charset var5 = StandardCharsets.UTF_16;
                return new String(var4, var5);
            }

            byte[] var15 = par0;
            int var18 = var9;
            byte var20 = var15[var18];
            byte[] var26 = var8;
            int var6 = var9;
            byte[] var7 = var8;
            int var33 = var7.length;
            int var30 = var6 % var33;
            byte var27 = var26[var30];
            int var21 = var20 ^ var27;
            byte var22 = (byte)var21;
            var15[var18] = var22;
            byte[] var16 = par0;
            int var19 = var9;
            byte var23 = var16[var19];
            byte[] var28 = f1533;
            int var31 = var9;
            byte[] var34 = f1533;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var29 = var28[var32];
            int var24 = var23 ^ var29;
            byte var25 = (byte)var24;
            var16[var19] = var25;
            var9++;
        }
    }

    private static byte[] m1306() {
        return new byte[]{
            22,
            121,
            37,
            49,
            97,
            48,
            58,
            27,
            27,
            89,
            116,
            67,
            57,
            84,
            100,
            79,
            28,
            8,
            64,
            28,
            78,
            61,
            40,
            42,
            30,
            29,
            81,
            15,
            64,
            115,
            94,
            15,
            25,
            95,
            106,
            85,
            111,
            73,
            89,
            63,
            14,
            59,
            79,
            93,
            45,
            105,
            36,
            83,
            32,
            70,
            58,
            95,
            19,
            15,
            124,
            92,
            19,
            77,
            87,
            64,
            5,
            49,
            125,
            27,
            31,
            125,
            50,
            94,
            41,
            71,
            55,
            54,
            10,
            105,
            117,
            55,
            25,
            31,
            74,
            123,
            85,
            9,
            127,
            33,
            88,
            99,
            76,
            94,
            120,
            108,
            15,
            102,
            121,
            121
        };
    }

    private static byte[] m1307() {
        return new byte[0];
    }

    private static byte[] m1308() {
        return new byte[0];
    }

    private static byte[] m1309() {
        return new byte[]{-36, -75, 23, 76, 87, 116, 14, 81, 34, 2, 71, 3};
    }

    private static byte[] m1310() {
        return new byte[]{
            -36,
            -75,
            23,
            79,
            87,
            105,
            14,
            79,
            34,
            9,
            71,
            20,
            1,
            16,
            82,
            91,
            36,
            85,
            116,
            64,
            124,
            96,
            30,
            111,
            42,
            5,
            104,
            85,
            115,
            46,
            102,
            77,
            47,
            75,
            82,
            9,
            91,
            2,
            107,
            110,
            56,
            126,
            123,
            17,
            20,
            113,
            23,
            65,
            24,
            19,
            12,
            25,
            43,
            83,
            72,
            14,
            33,
            1,
            97,
            31,
            49,
            103,
            68,
            72,
            44,
            97,
            10,
            70,
            31,
            93
        };
    }

    private static byte[] m1311() {
        return new byte[]{-39, -76, 21, 84, 82, 119, 15, 72, 45, 9, 69, 20, 9, 17, 87, 14};
    }

    private static byte[] m1312() {
        return new byte[]{
            -39, -76, 21, 65, 82, 107, 15, 71, 45, 15, 69, 81, 9, 6, 87, 24, 41, 84, 118, 74, 127, 123, 24, 121, 45, 75
        };
    }

    private static byte[] m1313() {
        return new byte[]{-39, -76, 16, 70, 83, 123, 3, 93, 35, 4, 69, 3};
    }

    private static byte[] m1314() {
        return new byte[]{
            -39,
            -76,
            16,
            69,
            83,
            96,
            3,
            67,
            35,
            14,
            69,
            81,
            12,
            5,
            86,
            25,
            37,
            73,
            120,
            66,
            127,
            107,
            29,
            56,
            44,
            74,
            104,
            84,
            120,
            53,
            111,
            29,
            44,
            15,
            88,
            9,
            86,
            93,
            97,
            105,
            63,
            108,
            122,
            3,
            31,
            53,
            29,
            19,
            24,
            17,
            11,
            9
        };
    }

    private static byte[] m1315() {
        return new byte[]{-38, -74, 17, 67, 83, 113, 14, 89, 40, 6, 70, 1};
    }

    private static byte[] m1316() {
        return new byte[]{
            -38,
            -74,
            17,
            64,
            83,
            106,
            14,
            71,
            40,
            12,
            70,
            83,
            13,
            7,
            86,
            19,
            40,
            93,
            115,
            95,
            124,
            45,
            28,
            115,
            44,
            65,
            101,
            75,
            115,
            99,
            108,
            90,
            45,
            16,
            88,
            15,
            91,
            10,
            106,
            123
        };
    }

    private static int m1317(int par0, int par1) {
        return par0 ^ par1;
    }
}
