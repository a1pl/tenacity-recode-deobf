package dev.tenacity;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C413 {
    private static int f2599;
    private transient int f2600;
    private static String[] f2601 = new String[18];

    public C413() {
        super();
        int var4 = 555668458 ^ 2030783362;
        
        
        var4 = 1136285713 ^ var4;
        var4 = 1661357381 ^ 1601699131 ^ Integer.parseInt("668889095");
        this.f2600 = 1048758749 ^ f2599;
        var4 = m2706(var4, 1330653622);
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public static String readFile(File par0) {
        StringBuilder var4;
        label327: {
            int var25;
            label328: {
                label329: {
                    label330: {
                        label299: {
                            label314: {
                                var25 = 1049547835 ^ 1782699770 ^ 1903769932;
                                label228:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 766631017) {
                                    var25 ^= 959507330;
                                    StringBuilder var1 = new StringBuilder();
                                    var4 = var1;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -466190216) {
                                        break label314;
                                    }

                                    var25 ^= 1591704574;

                                    Exception var10000;
                                    label295: {
                                        label294: {
                                            label293: {
                                                label292: {
                                                    label291: {
                                                        label308: {
                                                            BufferedReader var6;
                                                            try {
                                                                File var2 = par0;
                                                                FileInputStream var8 = new FileInputStream(var2);
                                                                FileInputStream var5 = var8;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                    != 315449226) {
                                                                    break label299;
                                                                }

                                                                var25 ^= 499122988;
                                                                FileInputStream var3 = var5;
                                                                InputStreamReader var21 = new InputStreamReader(var3);
                                                                BufferedReader var9 = new BufferedReader(var21);
                                                                var6 = var9;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                    != -53655830) {
                                                                    break label228;
                                                                }

                                                                var25 ^= 223530890;
                                                            } catch (Exception var31) {
                                                                var10000 = var31;
                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                                    case -1772406086:
                                                                        break label308;
                                                                    case -53655830:
                                                                        break label292;
                                                                    case 30035227:
                                                                        break label293;
                                                                    case 315449226:
                                                                        break label291;
                                                                    case 1605143050:
                                                                        break label294;
                                                                    default:
                                                                        throw new RuntimeException("Error in hash");
                                                                }
                                                            }

                                                            label286:
                                                            while (true) {
                                                                try {
                                                                    BufferedReader var10 = var6;
                                                                    String var11 = var10.readLine();
                                                                    String var7 = var11;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                        != -1772406086) {
                                                                        break label330;
                                                                    }

                                                                    var25 ^= 423556630;
                                                                    if (var11 == null) {
                                                                        break;
                                                                    }

                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                        != 1605143050) {
                                                                        break label329;
                                                                    }

                                                                    var25 ^= 734845154;
                                                                    StringBuilder var14 = var4;
                                                                    String var19 = var7;
                                                                    StringBuilder var15 = var14.append(var19);
                                                                    byte var20 = (byte)(1614367145 ^ var25);
                                                                    StringBuilder var16 = var15.append((char)var20);
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                        != 30035227) {
                                                                        break label228;
                                                                    }
                                                                } catch (Exception var30) {
                                                                    var10000 = var30;
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var25)) {
                                                                        case -1772406086:
                                                                            break label308;
                                                                        case -53655830:
                                                                            break label292;
                                                                        case 30035227:
                                                                            break label293;
                                                                        case 315449226:
                                                                            break label291;
                                                                        case 1605143050:
                                                                            break label294;
                                                                        default:
                                                                            throw new RuntimeException("Error in hash");
                                                                    }
                                                                }

                                                                var25 = 376022403 ^ var25;

                                                                label277: {
                                                                    label276: {
                                                                        label275: {
                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var25
                                                                                    )
                                                                                    != 87867182) {
                                                                                    throw null;
                                                                                }
                                                                            } catch (IOException var29) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var25
                                                                                )) {
                                                                                    case -1299750653:
                                                                                        break label276;
                                                                                    case 1292566152:
                                                                                        break label275;
                                                                                    default:
                                                                                        throw new RuntimeException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            try {
                                                                                throw new IOException();
                                                                            } catch (IOException var28) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var25
                                                                                )) {
                                                                                    case -1299750653:
                                                                                        break label276;
                                                                                    case 1292566152:
                                                                                        break;
                                                                                    default:
                                                                                        throw new RuntimeException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }
                                                                        }

                                                                        var25 = 1942860633 ^ var25;
                                                                        break label277;
                                                                    }

                                                                    var25 = 205258920 ^ var25;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                    != -748198845) {
                                                                    break label228;
                                                                }

                                                                while (true) {
                                                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                                        case 221474859:
                                                                            var25 ^= 682068959;
                                                                            continue label286;
                                                                        case 302800438:
                                                                            break;
                                                                        case 1606907363:
                                                                        default:
                                                                            break label328;
                                                                        case 1785137571:
                                                                            continue label286;
                                                                    }
                                                                }
                                                            }

                                                            while (true) {
                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var25)) {
                                                                    case 53183128:
                                                                        var25 ^= 1041862199;
                                                                    case 1507183710:
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                            == -1352598605) {
                                                                            var25 = m2706(var25, 429875547);

                                                                            label185: {
                                                                                label184: {
                                                                                    label183: {
                                                                                        try {
                                                                                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                                    var25
                                                                                                )
                                                                                                != 35629060) {
                                                                                                throw null;
                                                                                            }
                                                                                        } catch (IllegalAccessException var27) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case 1671164267:
                                                                                                    break label184;
                                                                                                case 1828886563:
                                                                                                    break label183;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }

                                                                                        try {
                                                                                            throw new IllegalAccessException();
                                                                                        } catch (IllegalAccessException var26) {
                                                                                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                                var25
                                                                                            )) {
                                                                                                case 1671164267:
                                                                                                    break label184;
                                                                                                case 1828886563:
                                                                                                    break;
                                                                                                default:
                                                                                                    throw new IllegalAccessException(
                                                                                                        "Error in hash"
                                                                                                    );
                                                                                            }
                                                                                        }
                                                                                    }

                                                                                    var25 = 2108770389 ^ var25;
                                                                                    break label185;
                                                                                }

                                                                                var25 = m2706(var25, 2086823292);
                                                                            }

                                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                                                != -2138514808) {
                                                                                do {
                                                                                    while (
                                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                                var25
                                                                                            )
                                                                                            != -2138514808
                                                                                    ) {
                                                                                    }
                                                                                } while (
                                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(
                                                                                            var25
                                                                                        )
                                                                                        != (1250636680 ^ var25)
                                                                                );

                                                                                int var38 = 1422181795 ^ var25;
                                                                                throw new RuntimeException("double");
                                                                            }

                                                                            while (true) {
                                                                                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                    var25
                                                                                )) {
                                                                                    case 253834493:
                                                                                        var25 = 236026674 ^ var25;
                                                                                    case 478785124:
                                                                                        break label327;
                                                                                    case 958058267:
                                                                                    default:
                                                                                        break label330;
                                                                                    case 1988032382:
                                                                                }
                                                                            }
                                                                        }
                                                                        break label314;
                                                                    case 942755198:
                                                                        break;
                                                                    case 1218209438:
                                                                    default:
                                                                        break label314;
                                                                }
                                                            }
                                                        }

                                                        var25 = m2706(var25, 709021245);
                                                        break label295;
                                                    }

                                                    var25 = m2706(var25, 986710683);
                                                    break label295;
                                                }

                                                var25 ^= 655360439;
                                                break label295;
                                            }

                                            var25 = m2706(var25, 414245065);
                                            break label295;
                                        }

                                        var25 ^= 863778859;
                                    }

                                    Exception var17 = var10000;
                                    Exception var22 = var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1001567405) {
                                        break label328;
                                    }

                                    var25 ^= 1236993505;
                                    Exception var18 = var22;
                                    var18.printStackTrace();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1986698151) {
                                        var25 = 791858408 ^ var25;
                                        break label327;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1986698151) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (180223103 ^ var25)) {
                                        int var40 = 266523715 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -53655830
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (2008144782 ^ var25)) {
                                            var40 = 716705320 ^ var25;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 766631017
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1732408144 ^ var25)) {
                                                var40 = 1216924761 ^ var25;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == 30035227
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1109712716 ^ var25)
                                                    )
                                                 {
                                                    var40 = 2147124908 ^ var25;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -748198845
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25)
                                                            == (1083605311 ^ var25)) {
                                                        var40 = 230714614 ^ var25;
                                                        throw new RuntimeException();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -268238056) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1701105587 ^ var25)) {
                                    int var46 = 149561359 ^ var25;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -466190216
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1939281907 ^ var25)) {
                                        var46 = 783110217 ^ var25;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == -1352598605
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) == (1089497506 ^ var25)) {
                                            var46 = 1126562459 ^ var25;
                                            throw new RuntimeException("double");
                                        }
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 315449226) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1224161310 ^ var25));

                        int var45 = 1060234723 ^ var25;
                        throw new IllegalAccessException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1772406086) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (737571922 ^ var25));

                    int var39 = 1108312015 ^ var25;
                    throw new IllegalAccessException("double");
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != 1605143050) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (1298417264 ^ var25));

                int var37 = 1043645014 ^ var25;
                throw new IllegalAccessException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != -1001567405) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var25) != (475125379 ^ var25));

            int var36 = 1890622239 ^ var25;
            throw new IllegalAccessException("double");
        }

        StringBuilder var12 = var4;
        return var12.toString();
    }

    public static void writeFile(File par0, String par1) {
        int var17;
        label192: {
            label193: {
                label178: {
                    var17 = 903030448 ^ 113122052 ^ 1903769932;
                    label167:
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 278931394) {
                        var17 ^= 1835034318;

                        try {
                            File var3 = par0;
                            FileWriter var2 = new FileWriter(var3);
                            FileWriter var4 = var2;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 2074284465) {
                                break label167;
                            }

                            var17 ^= 1332067715;
                            FileWriter var5 = var4;
                            String var10 = par1;
                            var5.write(var10);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 9371051) {
                                break label178;
                            }

                            var17 ^= 226977949;
                            FileWriter var6 = var4;
                            var6.flush();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1823848771) {
                                break label193;
                            }

                            var17 ^= 568249422;
                            FileWriter var7 = var4;
                            var7.close();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1648614194) {
                                break label167;
                            }

                            var17 ^= 1740597916;
                        } catch (IOException var16) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                                case 9371051:
                                    var17 = 1854281529 ^ var17;
                                    break;
                                case 1648614194:
                                    var17 = 1121956842 ^ var17;
                                    break;
                                case 1823848771:
                                    var17 = 1661042596 ^ var17;
                                    break;
                                case 2074284465:
                                    var17 = m2706(var17, 568568506);
                                    break;
                                default:
                                    throw new RuntimeException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1958626400) {
                                var17 = 744508220 ^ var17;
                                var16.printStackTrace();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 398204289) {
                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1153208439) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (93460687 ^ var17)) {
                                            int var10000 = 631255924 ^ var17;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 398204289
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (2110618632 ^ var17)) {
                                                var10000 = 364804761 ^ var17;
                                                throw new RuntimeException("double");
                                            }
                                        }
                                    }
                                }

                                var17 = 362802753 ^ var17;
                                return;
                            }
                            break label192;
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1605930961) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1605930961) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1007357973 ^ var17));

                            int var25 = 385584056 ^ var17;
                            throw new IOException("double");
                        }

                        var17 = 780710290 ^ var17;

                        try {
                            if (xrwijzytesdfpioq.yepwdmrfzvverunt(var17) != 86483742) {
                                throw null;
                            }

                            throw new IllegalAccessException();
                        } catch (IllegalAccessException var15) {
                            switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var17)) {
                                case -1157973373:
                                    var17 = 1198656583 ^ var17;
                                    break;
                                case 738001728:
                                    var17 = m2706(var17, 894630783);
                                    break;
                                default:
                                    throw new IOException("Error in hash");
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -2123704135) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -2123704135) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (1858204687 ^ var17));

                                int var24 = 1459964407 ^ var17;
                                throw new IllegalAccessException("double");
                            }
                        }

                        while (true) {
                            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                                case 223858769:
                                    var17 = 121976550 ^ var17;
                                    return;
                                case 816214351:
                                    return;
                                case 1130704803:
                                    break;
                                case 1395784501:
                                default:
                                    break label192;
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != -1157973373) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1608423701 ^ var17)) {
                            int var28 = 1049441121 ^ var17;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 2074284465
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (1087311957 ^ var17)) {
                                var28 = 71418352 ^ var17;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 278931394
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (686543234 ^ var17)) {
                                    var28 = 427390108 ^ var17;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == 1648614194
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) == (907821454 ^ var17)) {
                                        var28 = 724875717 ^ var17;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 9371051) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (889827138 ^ var17));

                int var27 = 316266519 ^ var17;
                throw new IOException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1823848771) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (530166066 ^ var17));

            int var26 = 720272119 ^ var17;
            throw new IllegalAccessException("double");
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != 1958626400) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var17) != (2100701232 ^ var17));

        int var23 = 814654177 ^ var17;
        throw new IllegalAccessException("double");
    }

    // $VF: Handled exception range with multiple entry points by splitting it
    // $VF: Duplicated exception handlers to handle obfuscated exceptions
    public static String readInputStream(InputStream par0) {
        StringBuilder var4;
        label310: {
            int var22;
            label282: {
                label314: {
                    label293: {
                        var22 = 1140889284 ^ 1547131621 ^ 1903769932;
                        label220:
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1249356651) {
                            var22 = 1819323737 ^ var22;
                            StringBuilder var1 = new StringBuilder();
                            var4 = var1;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 703775136) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 703775136) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (963425297 ^ var22));

                                int var48 = 932817298 ^ var22;
                                throw new IOException("double");
                            }

                            var22 = 889007320 ^ var22;

                            Exception var10000;
                            label276: {
                                label275: {
                                    label274: {
                                        label273: {
                                            label288: {
                                                BufferedReader var5;
                                                try {
                                                    InputStream var3 = par0;
                                                    InputStreamReader var2 = new InputStreamReader(var3);
                                                    BufferedReader var7 = new BufferedReader(var2);
                                                    var5 = var7;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1910790303) {
                                                        break label293;
                                                    }

                                                    var22 ^= 1874342179;
                                                } catch (Exception var28) {
                                                    var10000 = var28;
                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                        case -1910790303:
                                                            break label273;
                                                        case -203805062:
                                                            break label288;
                                                        case 364116267:
                                                            break label275;
                                                        case 928570755:
                                                            break label274;
                                                        default:
                                                            throw new IllegalAccessException("Error in hash");
                                                    }
                                                }

                                                while (true) {
                                                    try {
                                                        BufferedReader var8 = var5;
                                                        String var9 = var8.readLine();
                                                        String var6 = var9;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -203805062) {
                                                            break label314;
                                                        }

                                                        var22 ^= 1020082922;
                                                        if (var9 == null) {
                                                            break;
                                                        }

                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 364116267) {
                                                            break label282;
                                                        }

                                                        var22 ^= 73229461;
                                                        StringBuilder var10 = var4;
                                                        String var17 = var6;
                                                        StringBuilder var11 = var10.append(var17);
                                                        byte var18 = (byte)(1726684090 ^ var22);
                                                        StringBuilder var12 = var11.append((char)var18);
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 928570755) {
                                                            break label220;
                                                        }
                                                    } catch (Exception var27) {
                                                        var10000 = var27;
                                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                            case -1910790303:
                                                                break label273;
                                                            case -203805062:
                                                                break label288;
                                                            case 364116267:
                                                                break label275;
                                                            case 928570755:
                                                                break label274;
                                                            default:
                                                                throw new IllegalAccessException("Error in hash");
                                                        }
                                                    }

                                                    var22 = 682242062 ^ var22;

                                                    label259: {
                                                        label258: {
                                                            label257: {
                                                                try {
                                                                    if (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)
                                                                        != 127797889) {
                                                                        throw null;
                                                                    }
                                                                } catch (IllegalAccessException var26) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                                        case 679926344:
                                                                            break label257;
                                                                        case 1913216498:
                                                                            break label258;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }

                                                                try {
                                                                    throw new IllegalAccessException();
                                                                } catch (IllegalAccessException var25) {
                                                                    switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                                                                        case 679926344:
                                                                            break;
                                                                        case 1913216498:
                                                                            break label258;
                                                                        default:
                                                                            throw new IllegalAccessException(
                                                                                "Error in hash"
                                                                            );
                                                                    }
                                                                }
                                                            }

                                                            var22 = 400824984 ^ var22;
                                                            break label259;
                                                        }

                                                        var22 = 1555425903 ^ var22;
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1750724984) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1750724984
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                != (1753317057 ^ var22)
                                                        );

                                                        int var37 = 1629320954 ^ var22;
                                                        throw new IOException("double");
                                                    }

                                                    var22 = m2706(var22, 1284473886);
                                                }

                                                var22 ^= 622206297;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1023611874) {
                                                    while (true) {
                                                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var22)) {
                                                            case 180812144:
                                                                var22 ^= 6923105;
                                                            case 1982655662:
                                                                label193: {
                                                                    label192: {
                                                                        label191: {
                                                                            try {
                                                                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(
                                                                                        var22
                                                                                    )
                                                                                    != 186032609) {
                                                                                    throw null;
                                                                                }
                                                                            } catch (IOException var24) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var22
                                                                                )) {
                                                                                    case 104912939:
                                                                                        break label192;
                                                                                    case 1045301482:
                                                                                        break label191;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }

                                                                            try {
                                                                                throw new IOException();
                                                                            } catch (IOException var23) {
                                                                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(
                                                                                    var22
                                                                                )) {
                                                                                    case 104912939:
                                                                                        break label192;
                                                                                    case 1045301482:
                                                                                        break;
                                                                                    default:
                                                                                        throw new IllegalAccessException(
                                                                                            "Error in hash"
                                                                                        );
                                                                                }
                                                                            }
                                                                        }

                                                                        var22 = 955621100 ^ var22;
                                                                        break label193;
                                                                    }

                                                                    var22 = 536102132 ^ var22;
                                                                }

                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                    != -102563957) {
                                                                    do {
                                                                        while (
                                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                                != -102563957
                                                                        ) {
                                                                        }
                                                                    } while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                            != (1192132285 ^ var22)
                                                                    );

                                                                    int var44 = 578891023 ^ var22;
                                                                    throw new RuntimeException("double");
                                                                }

                                                                var22 = 1850216974 ^ var22;
                                                                break label310;
                                                            case 715807810:
                                                            default:
                                                                do {
                                                                    while (
                                                                        xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                            != 104912939
                                                                    ) {
                                                                    }
                                                                } while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var22)
                                                                        != (1854802451 ^ var22)
                                                                );

                                                                int var43 = 609399938 ^ var22;
                                                                throw new RuntimeException("double");
                                                            case 2045786817:
                                                        }
                                                    }
                                                }
                                                break label220;
                                            }

                                            var22 = 1083650443 ^ var22;
                                            break label276;
                                        }

                                        var22 = m2706(var22, 791609512);
                                        break label276;
                                    }

                                    var22 = 2013753332 ^ var22;
                                    break label276;
                                }

                                var22 = 2086275937 ^ var22;
                            }

                            Exception var13 = var10000;
                            Exception var19 = var13;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -144465376) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -144465376) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (737097898 ^ var22));

                                int var36 = 1152803755 ^ var22;
                                throw new IOException("double");
                            }

                            var22 = 1810033526 ^ var22;
                            Exception var14 = var19;
                            var14.printStackTrace();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1468728941) {
                                var22 = 1685770957 ^ var22;
                                break label310;
                            }
                            break label314;
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1023611874) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (153735785 ^ var22)) {
                                int var39 = 276207813 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1249356651
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (711368979 ^ var22)) {
                                    var39 = 902564353 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1913216498
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (595077580 ^ var22)) {
                                        var39 = 1923597795 ^ var22;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 928570755
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (779301827 ^ var22)) {
                                            var39 = 1063239294 ^ var22;
                                            throw new IOException();
                                        }
                                    }
                                }
                            }
                        }
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1910790303) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (67612737 ^ var22));

                    int var47 = 1468801924 ^ var22;
                    throw new IllegalAccessException("double");
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1468728941) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1218443987 ^ var22)) {
                        int var45 = 1462387051 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -203805062
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (669100285 ^ var22)) {
                            var45 = 2095195743 ^ var22;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 364116267) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1088785292 ^ var22));

            int var38 = 1782913158 ^ var22;
            throw new IOException("double");
        }

        StringBuilder var15 = var4;
        return var15.toString();
    }

    static {
        f2601[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f2601[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(4241430291955165517L).nextInt();
        f2599 = -1788523075 ^ var3;
    }

    public static String zsyhcjxwfv(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2705() {
        return new byte[]{
            1,
            42,
            69,
            47,
            100,
            50,
            5,
            82,
            57,
            42,
            53,
            28,
            90,
            110,
            102,
            61,
            31,
            89,
            13,
            98,
            32,
            25,
            109,
            31,
            71,
            37,
            95,
            21,
            123,
            26,
            8,
            77,
            122,
            2,
            1,
            17,
            124,
            91,
            10,
            19,
            87,
            83,
            39,
            67,
            30,
            30,
            13,
            97,
            6,
            33,
            26,
            82,
            100,
            97,
            51,
            127,
            19,
            7,
            1,
            17,
            2,
            58,
            124,
            38,
            9,
            13,
            97,
            113,
            83,
            110,
            42,
            49,
            75,
            87,
            47,
            29,
            9,
            125,
            75,
            33,
            105,
            97,
            116,
            101,
            88,
            81,
            15,
            91,
            117,
            50,
            123,
            35,
            60,
            77,
            45,
            19,
            79,
            122,
            49,
            17,
            32,
            89,
            93,
            97,
            33,
            65,
            82
        };
    }

    private static int m2706(int par0, int par1) {
        return par1 ^ par0;
    }
}
