package dev.tenacity;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.Control;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C48 implements C389 {
    private static int f262;
    private transient int f263;
    private static String[] f264 = new String[19];

    public C48() {
        super();
        int var4 = 830392276 ^ 1427848386;
        
        
        var4 = 812201919 ^ var4;
        var4 = 749027733 ^ 1458189819 ^ Integer.parseInt("776190151");
        this.f263 = 1943520567 ^ f262;
        var4 = m190(var4, 904733597);
    }

    public static void playSound(ResourceLocation par0, float par1) {
        int var7 = 1178239753 ^ 1132791486 ^ 124948254;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 375936328) {
            var7 ^= 1270798125;
            ResourceLocation var2 = par0;
            float var3 = par1;
            Runnable var4 = () -> {
                int var42;
                label199: {
                    label217: {
                        label197: {
                            label206: {
                                var42 = 541277319 ^ 227891146 ^ 124948254;
                                label187:
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1428628121) {
                                    var42 ^= 1061135436;

                                    try {
                                        Minecraft var3x = mc;
                                        IResourceManager var36 = var3x.getResourceManager();
                                        ResourceLocation var4x = var2;
                                        IResource var37 = var36.getResource(var4x);
                                        InputStream var38 = var37.getInputStream();
                                        BufferedInputStream var2x = new BufferedInputStream(var38);
                                        BufferedInputStream var5 = var2x;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1394999048) {
                                            break label187;
                                        }

                                        var42 ^= 1899074205;
                                        BufferedInputStream var11 = var5;
                                        AudioInputStream var12 = AudioSystem.getAudioInputStream(var11);
                                        AudioInputStream var6 = var12;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 626430995) {
                                            break label206;
                                        }

                                        var42 ^= 1690458885;
                                        Clip var13 = AudioSystem.getClip();
                                        Clip var7x = var13;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 54807608) {
                                            break label187;
                                        }

                                        var42 ^= 1955372122;
                                        Clip var14 = var7x;
                                        AudioInputStream var28 = var6;
                                        var14.open(var28);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1491030293) {
                                            break label197;
                                        }

                                        var42 ^= 1071950067;
                                        Clip var15 = var7x;
                                        Type var29 = Type.MASTER_GAIN;
                                        Control var16 = var15.getControl(var29);
                                        FloatControl var17 = (FloatControl)var16;
                                        FloatControl var8x = var17;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1476782450) {
                                            break label187;
                                        }

                                        var42 ^= 204328029;
                                        FloatControl var18 = var8x;
                                        float var19 = var18.getMaximum();
                                        FloatControl var30 = var8x;
                                        float var31 = var30.getMinimum();
                                        float var20 = var19 - var31;
                                        float var9x = var20;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 963349402) {
                                            break label217;
                                        }

                                        var42 ^= 455632428;
                                        float var21 = var9x;
                                        float var32 = var3;
                                        float var22 = var21 * var32;
                                        FloatControl var33 = var8x;
                                        float var34 = var33.getMinimum();
                                        float var23 = var22 + var34;
                                        float var10 = var23;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -534201606) {
                                            break label206;
                                        }

                                        var42 ^= 1897246546;
                                        FloatControl var24 = var8x;
                                        float var35 = var10;
                                        var24.setValue(var35);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1753596009) {
                                            break label199;
                                        }

                                        var42 ^= 314540369;
                                        Clip var25 = var7x;
                                        var25.start();
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -42349855) {
                                            break label187;
                                        }

                                        var42 ^= 1618555819;
                                    } catch (Exception var44) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                            case -1491030293:
                                                var42 = m190(var42, 1656221308);
                                                break;
                                            case -1394999048:
                                                var42 = m190(var42, 63486910);
                                                break;
                                            case -534201606:
                                                var42 = m190(var42, 1247210750);
                                                break;
                                            case -42349855:
                                                var42 ^= 704430845;
                                                break;
                                            case 54807608:
                                                var42 ^= 372994598;
                                                break;
                                            case 626430995:
                                                var42 = m190(var42, 1928931619);
                                                break;
                                            case 963349402:
                                                var42 ^= 1367247570;
                                                break;
                                            case 1476782450:
                                                var42 ^= 1565738639;
                                                break;
                                            case 1753596009:
                                                var42 = m190(var42, 994263980);
                                                break;
                                            default:
                                                throw new IllegalAccessException("Error in hash");
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1298146040) {
                                            var42 = 1860066694 ^ var42;
                                            var44.printStackTrace();
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -999476933) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -999476933) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (539140730 ^ var42)
                                                );

                                                int var10000x = 1049136716 ^ var42;
                                                throw new RuntimeException("double");
                                            }

                                            var42 = 1424986692 ^ var42;
                                            return;
                                        }
                                        break label187;
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -21997638) {
                                        break label217;
                                    }

                                    var42 = 679014059 ^ var42;

                                    try {
                                        if (xrwijzytesdfpioq.yepwdmrfzvverunt(var42) != 132296156) {
                                            throw null;
                                        }

                                        throw new IOException();
                                    } catch (IOException var43) {
                                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var42)) {
                                            case -1116265757:
                                                var42 = 1608586086 ^ var42;
                                                break;
                                            case 1521100824:
                                                var42 = 588952121 ^ var42;
                                                break;
                                            default:
                                                throw new RuntimeException("Error in hash");
                                        }
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1115666897) {
                                        var42 = m190(var42, 70107993);
                                        return;
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1116265757) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (933328412 ^ var42)) {
                                        int var55 = 55428722 ^ var42;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1521100824
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1585332823 ^ var42)) {
                                            var55 = 393362098 ^ var42;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1476782450
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1821706412 ^ var42)) {
                                                var55 = 654171616 ^ var42;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1662100249
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (2097841206 ^ var42)
                                                    )
                                                 {
                                                    var55 = 988730456 ^ var42;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -1298146040
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                            == (1665790608 ^ var42)) {
                                                        var55 = 446427158 ^ var42;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 54807608
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                == (139286735 ^ var42)) {
                                                            var55 = 1937333238 ^ var42;
                                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == 1115666897
                                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                    == (1922037648 ^ var42)) {
                                                                var55 = 1972597204 ^ var42;
                                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == -1394999048
                                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                        == (1249550664 ^ var42)) {
                                                                    var55 = 354069352 ^ var42;
                                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                            == -42349855
                                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                            == (68407828 ^ var42)) {
                                                                        var55 = 1655862214 ^ var42;
                                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                                == 1428628121
                                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42)
                                                                                == (334594764 ^ var42)) {
                                                                            var55 = 1951844401 ^ var42;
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
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 626430995) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (502100495 ^ var42)) {
                                    int var53 = 260791877 ^ var42;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -534201606
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (14119140 ^ var42)) {
                                        var53 = 1934767265 ^ var42;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != -1491030293) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (360516056 ^ var42));

                        int var52 = 110114362 ^ var42;
                        throw new IOException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 963349402) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1465591128 ^ var42)) {
                            int var50 = 1581902051 ^ var42;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == -21997638
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) == (1319558795 ^ var42)) {
                                var50 = 1190172642 ^ var42;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != 1753596009) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var42) != (221410751 ^ var42));

                int var49 = 1079604221 ^ var42;
                throw new IOException("double");
            };
            C93.runAsync(var4);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1268706338) {
                var7 = 1259421788 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != 375936328) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (554339621 ^ var7)) {
                int var10000 = 1802714574 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1268706338
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (230391974 ^ var7)) {
                    var10000 = 1943428092 ^ var7;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f264[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f264[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f264[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f264[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f264[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f264[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f264[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f264[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f264[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f264[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f264[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f264[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f264[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f264[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f264[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f264[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f264[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f264[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f264[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(5488121294690209726L).nextInt();
        f262 = 1780938745 ^ var3;
    }

    public static String snvoewtmwe(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m189() {
        return new byte[]{
            14,
            99,
            42,
            61,
            77,
            15,
            67,
            65,
            29,
            114,
            97,
            93,
            7,
            121,
            91,
            97,
            90,
            59,
            29,
            97,
            42,
            76,
            121,
            24,
            64,
            10,
            69,
            73,
            77,
            45,
            17,
            127,
            113,
            99,
            63,
            13,
            121,
            109,
            2,
            17,
            48,
            109,
            54,
            42,
            54,
            58,
            120,
            24,
            17,
            77,
            4,
            7,
            52,
            67,
            79,
            47,
            36,
            99,
            105,
            15,
            38,
            54,
            45,
            35,
            61,
            44,
            107,
            127,
            23,
            15,
            83
        };
    }

    private static int m190(int par0, int par1) {
        return par0 ^ par1;
    }
}
