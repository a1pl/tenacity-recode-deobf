package dev.tenacity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C275 implements C389 {
    private static final String f1821 = "Tenacity";
    private static final AtomicInteger f1822;
    private static int f1823;
    private transient int f1824;
    private static byte[] f1825 = m1637();
    private static String[] f1826 = new String[19];

    public C275() {
        super();
        int var4 = 1755011210 ^ 935087665;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4)) {
                case 140239661:
                    var4 = 256992189 ^ var4;
                case 1479433302:
                    var4 = 685766714 ^ 1273647495 ^ Integer.parseInt("860085435");
                    this.f1824 = 216944325 ^ f1823;
                    var4 = 1410896049 ^ var4;
                    return;
                case 544105884:
                    break;
                case 1904226535:
                default:
                    throw new RuntimeException();
            }
        }
    }

    public static C275.HttpResponse httpsConnection(String par0) {
        int var22 = 1560043592 ^ 1263996937 ^ 1855458831;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -912526733) {
            var22 = 1731522277 ^ var22;

            label121: {
                label99: {
                    try {
                        String var2 = par0;
                        URL var1 = new URL(var2);
                        URLConnection var5 = var1.openConnection();
                        HttpsURLConnection var6 = (HttpsURLConnection)var5;
                        HttpsURLConnection var4 = var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -264469160) {
                            var22 ^= 343216257;
                            HttpsURLConnection var7 = var4;
                            String var13 = cbmlbxjhdf(m1638(), var22);
                            String var14 = cbmlbxjhdf(m1639(), var22);
                            var7.setRequestProperty(var13, var14);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1402208592) {
                                var22 ^= 1892198269;
                                HttpsURLConnection var8 = var4;
                                var8.connect();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -707708229) {
                                    break label99;
                                }

                                var22 ^= 359104784;
                                HttpsURLConnection var15 = var4;
                                InputStream var16 = var15.getInputStream();
                                String var17 = C413.readInputStream(var16);
                                HttpsURLConnection var3 = var4;
                                int var18 = var3.getResponseCode();
                                C275.HttpResponse var9 = new C275.HttpResponse(var17, var18);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2129474107) {
                                    var22 ^= 1474376072;
                                    return var9;
                                }
                                break label121;
                            }
                        }
                    } catch (IOException var23) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                            case -707708229:
                                var22 ^= 1915151488;
                                break;
                            case -264469160:
                                var22 ^= 379278204;
                                break;
                            case 1402208592:
                                var22 ^= 49169405;
                                break;
                            case 2129474107:
                                var22 ^= 1732339088;
                                break;
                            default:
                                throw new IllegalAccessException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1155931832) {
                            var22 = 1947019531 ^ var22;
                            var23.printStackTrace();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -460368157) {
                                var22 = 21548713 ^ var22;
                                return null;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1041973639) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (122038993 ^ var22)) {
                                    int var27 = 7891952 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -460368157
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1621003282 ^ var22)) {
                                        var27 = 2085376334 ^ var22;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -264469160) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (532373199 ^ var22)) {
                            int var29 = 50360968 ^ var22;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1402208592
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1166101537 ^ var22)) {
                                var29 = 1524073342 ^ var22;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1155931832
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (163468923 ^ var22)) {
                                    var29 = 318519233 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -288808021
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1632874661 ^ var22)) {
                                        var29 = 1226316714 ^ var22;
                                        throw new IOException();
                                    }
                                }
                            }
                        }
                    }
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -707708229) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (683702831 ^ var22));

                int var34 = 206875351 ^ var22;
                throw new RuntimeException("double");
            }

            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2129474107) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (918751427 ^ var22));

            int var33 = 751071409 ^ var22;
            throw new IOException("double");
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -912526733) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (304059622 ^ var22));

            int var10000 = 1520296066 ^ var22;
            throw new IllegalAccessException("double");
        }
    }

    public static C275.HttpResponse httpConnection(String par0) {
        int var22;
        label99: {
            label98: {
                var22 = 1979988373 ^ 1807532335 ^ 1855458831;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1727547989) {
                    var22 ^= 48303795;

                    try {
                        String var2 = par0;
                        URL var1 = new URL(var2);
                        URLConnection var5 = var1.openConnection();
                        HttpURLConnection var6 = (HttpURLConnection)var5;
                        HttpURLConnection var4 = var6;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1911570381) {
                            var22 ^= 941934487;
                            HttpURLConnection var7 = var4;
                            String var13 = cbmlbxjhdf(m1640(), var22);
                            String var14 = cbmlbxjhdf(m1641(), var22);
                            var7.setRequestProperty(var13, var14);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1328151690) {
                                var22 ^= 506858360;
                                HttpURLConnection var8 = var4;
                                var8.connect();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1097226422) {
                                    break label99;
                                }

                                var22 ^= 974166710;
                                HttpURLConnection var15 = var4;
                                InputStream var16 = var15.getInputStream();
                                String var17 = C413.readInputStream(var16);
                                HttpURLConnection var3 = var4;
                                int var18 = var3.getResponseCode();
                                C275.HttpResponse var9 = new C275.HttpResponse(var17, var18);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1847423739) {
                                    var22 ^= 1203229808;
                                    return var9;
                                }
                            }
                            break label98;
                        }
                    } catch (IOException var23) {
                        switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var22)) {
                            case -1911570381:
                                var22 ^= 1776800733;
                                break;
                            case -1097226422:
                                var22 ^= 1341464370;
                                break;
                            case 1328151690:
                                var22 = m1643(var22, 1371739210);
                                break;
                            case 1847423739:
                                var22 ^= 1977976196;
                                break;
                            default:
                                throw new RuntimeException("Error in hash");
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1053729064) {
                            var22 = 1945204049 ^ var22;
                            var23.printStackTrace();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1589310547) {
                                var22 = 1498810417 ^ var22;
                                return null;
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1403244921) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1491538593 ^ var22)) {
                                    int var10000 = 277094705 ^ var22;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1589310547
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (689749725 ^ var22)) {
                                        var10000 = 1441584886 ^ var22;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                        break label98;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1911570381) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (161751540 ^ var22)) {
                        int var27 = 46572888 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -1727547989
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (257500882 ^ var22)) {
                            var27 = 593763680 ^ var22;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1053729064) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (642681721 ^ var22)) {
                    int var29 = 1118603015 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1847423739
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (2058758102 ^ var22)) {
                        var29 = 1714008561 ^ var22;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1328151690
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (943677087 ^ var22)) {
                            var29 = 2028619639 ^ var22;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        do {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != -1097226422) {
            }
        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1112522930 ^ var22));

        int var32 = 789022192 ^ var22;
        throw new RuntimeException("double");
    }

    public static ResourceLocation downloadImage(String par0) {
        int var24 = 1870678164 ^ 843403286 ^ 1855458831;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1696025495) {
            var24 ^= 1115355718;
            Object var2 = null;
            String var3 = par0;
            Object var4 = null;
            IImageBuffer var5 = new IImageBuffer() {
                private static int f3096;
                private transient int f3097;
                private static byte[] f3098 = m3262();
                private static String[] f3099 = new String[19];

                {
                    int var4x = 1999279818 ^ 818711619;
                    var var1 = this;

                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4x)) {
                            case 14276418:
                                break;
                            case 189633679:
                                var4x = 1719379299 ^ var4x;
                            case 1470647657:
                                var4x = 1496593110 ^ 288369712 ^ Integer.parseInt("1771675916");
                                this.f3097 = 2009594352 ^ f3096;

                                while (true) {
                                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var4x)) {
                                        case 18973256:
                                            var4x = 1333878588 ^ var4x;
                                            return;
                                        case 111186869:
                                            break;
                                        case 431956041:
                                        default:
                                            throw new RuntimeException();
                                        case 1146592435:
                                            return;
                                    }
                                }
                            case 953156760:
                            default:
                                throw new RuntimeException();
                        }
                    }
                }

                @Override
                public BufferedImage parseUserSkin(BufferedImage par0) {
                    int var5x = 987252132 ^ 1407400640 ^ 1543227324;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1778006335) {
                        var5x = 297320074 ^ var5x;
                        return par0;
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) != 465580689) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (430751920 ^ var5x)) {
                            int var10000 = 1404132678 ^ var5x;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == -1778006335
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5x) == (1743676386 ^ var5x)) {
                                var10000 = 901569724 ^ var5x;
                                throw new RuntimeException();
                            }
                        }
                    }
                }

                @Override
                public void skinAvailable() {
                    int var3x = 2065416994 ^ 1920850360 ^ 1543227324;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3x) == -1796282062) {
                        var3x = 1090320876 ^ var3x;
                    } else {
                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3x) != -1828116912) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3x) == (756464762 ^ var3x)) {
                                int var10000 = 472907760 ^ var3x;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var3x) == -1796282062
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var3x) == (1934929284 ^ var3x)) {
                                    var10000 = 1567647353 ^ var3x;
                                    throw new IOException();
                                }
                            }
                        }
                    }
                }

                static {
                    f3099[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
                    f3099[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
                    f3099[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
                    f3099[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
                    f3099[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
                    f3099[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
                    f3099[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
                    f3099[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
                    f3099[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
                    f3099[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
                    f3099[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
                    f3099[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
                    f3099[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
                    f3099[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
                    f3099[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
                    f3099[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
                    f3099[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
                    f3099[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
                    f3099[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
                    int var3x = new Random(4309481728576379611L).nextInt();
                    f3096 = -43360503 ^ var3x;
                }

                public static String cuwyjmmyew(byte[] par0x, int par1) {
                    int var2x = par1;
                    String var8 = Integer.toString(var2x);
                    byte[] var9 = var8.getBytes();
                    byte[] var6 = var9;
                    byte var10 = 0;
                    int var7 = var10;

                    while (true) {
                        int var11 = var7;
                        byte[] var3x = par0x;
                        int var15 = var3x.length;
                        if (var11 >= var15) {
                            byte[] var24x = par0x;
                            Charset var29 = StandardCharsets.UTF_16;
                            return new String(var24x, var29);
                        }

                        byte[] var12 = par0x;
                        int var16 = var7;
                        byte var18 = var12[var16];
                        byte[] var25 = var6;
                        int var4x = var7;
                        byte[] var5x = var6;
                        int var33 = var5x.length;
                        int var30 = var4x % var33;
                        byte var26 = var25[var30];
                        int var19 = var18 ^ var26;
                        byte var20 = (byte)var19;
                        var12[var16] = var20;
                        byte[] var13 = par0x;
                        int var17 = var7;
                        byte var21 = var13[var17];
                        byte[] var27 = f3098;
                        int var31 = var7;
                        byte[] var34 = f3098;
                        int var35 = var34.length;
                        int var32 = var31 % var35;
                        byte var28 = var27[var32];
                        int var22 = var21 ^ var28;
                        byte var23 = (byte)var22;
                        var13[var17] = var23;
                        var7++;
                    }
                }

                private static byte[] m3262() {
                    return new byte[]{
                        48,
                        71,
                        28,
                        85,
                        19,
                        51,
                        72,
                        108,
                        115,
                        58,
                        30,
                        42,
                        104,
                        90,
                        15,
                        127,
                        34,
                        86,
                        51,
                        89,
                        10,
                        101,
                        7,
                        91,
                        38,
                        1,
                        48,
                        117,
                        67,
                        20,
                        116,
                        105,
                        88,
                        123,
                        26,
                        40,
                        39,
                        84,
                        109,
                        116,
                        59,
                        32,
                        10,
                        19,
                        107,
                        99,
                        51,
                        108,
                        43,
                        94,
                        78,
                        92,
                        94,
                        8,
                        7,
                        8,
                        52,
                        15,
                        88,
                        78,
                        55,
                        71,
                        93,
                        43,
                        15,
                        69,
                        16,
                        49,
                        68,
                        50,
                        28,
                        81,
                        44,
                        42,
                        6,
                        54,
                        23,
                        99,
                        17,
                        25,
                        95,
                        23,
                        27,
                        125,
                        55,
                        21,
                        115,
                        80,
                        52,
                        108,
                        122,
                        20,
                        20,
                        40
                    };
                }
            };
            ThreadDownloadImageData var1 = new ThreadDownloadImageData((File)var2, var3, (ResourceLocation)var4, var5);
            ThreadDownloadImageData var6 = var1;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1992333733) {
                var24 = 1208055563 ^ var24;
                StringBuilder var14 = new StringBuilder();
                String var19 = cbmlbxjhdf(m1642(), var24);
                StringBuilder var15 = var14.append(var19);
                AtomicInteger var20 = f1822;
                int var21 = var20.getAndIncrement();
                StringBuilder var16 = var15.append(var21);
                String var17 = var16.toString();
                ResourceLocation var8 = new ResourceLocation(var17);
                ResourceLocation var7 = var8;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -919282175) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != -919282175) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != (945234652 ^ var24));

                    int var29 = 596169538 ^ var24;
                    throw new RuntimeException("double");
                }

                var24 = 279930748 ^ var24;
                Minecraft var9 = mc;
                TextureManager var10 = var9.getTextureManager();
                ResourceLocation var13 = var7;
                ThreadDownloadImageData var18 = var6;
                boolean var11 = var10.loadTexture(var13, var18);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == 1280304609) {
                    var24 = 553193370 ^ var24;
                    return var7;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) != 1280304609) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1725928766 ^ var24)) {
                int var10000 = 792387175 ^ var24;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1992333733
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (1126192045 ^ var24)) {
                    var10000 = 1923265031 ^ var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == -1696025495
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var24) == (194865174 ^ var24)) {
                        var10000 = 130963205 ^ var24;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    static {
        f1826[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣤⣤⣤⣤⣤⣶⣦⣤⣄⡀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1826[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⢀⣴⣿⡿⠛⠉⠙⠛⠛⠛⠛⠻⢿⣿⣷⣤⡀⠀⠀⠀⠀⠀";
        f1826[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⣼⣿⠋⠀⠀⠀⠀⠀⠀⠀⢀⣀⣀⠈⢻⣿⣿⡄⠀⠀⠀⠀";
        f1826[3] = "⠀⠀⠀⠀⠀⠀⠀⣸⣿⡏⠀⠀⠀⣠⣶⣾⣿⣿⣿⠿⠿⠿⢿⣿⣿⣿⣄⠀⠀⠀";
        f1826[4] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠁⠀⠀⢰⣿⣿⣯⠁⠀⠀⠀⠀⠀⠀⠀⠈⠙⢿⣷⡄⠀";
        f1826[5] = "⠀⠀⣀⣤⣴⣶⣶⣿⡟⠀⠀⠀⢸⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣷⠀";
        f1826[6] = "⠀⢰⣿⡟⠋⠉⣹⣿⡇⠀⠀⠀⠘⣿⣿⣿⣿⣷⣦⣤⣤⣤⣶⣶⣶⣶⣿⣿⣿⠀";
        f1826[7] = "⠀⢸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠀";
        f1826[8] = "⠀⣸⣿⡇⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠉⠻⠿⣿⣿⣿⣿⡿⠿⠿⠛⢻⣿⡇⠀⠀";
        f1826[9] = "⠀⣿⣿⠁⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣧⠀⠀";
        f1826[10] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1826[11] = "⠀⣿⣿⠀⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⠀⠀";
        f1826[12] = "⠀⢿⣿⡆⠀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⡇⠀⠀";
        f1826[13] = "⠀⠸⣿⣧⡀⠀⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⠃⠀⠀";
        f1826[14] = "⠀⠀⠛⢿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⣰⣿⣿⣷⣶⣶⣶⣶⠶⠀⢠⣿⣿⠀⠀⠀";
        f1826[15] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⣽⣿⡏⠁⠀⠀⢸⣿⡇⠀⠀⠀";
        f1826[16] = "⠀⠀⠀⠀⠀⠀⠀⣿⣿⠀⠀⠀⠀⠀⣿⣿⡇⠀⢹⣿⡆⠀⠀⠀⣸⣿⠇⠀⠀⠀";
        f1826[17] = "⠀⠀⠀⠀⠀⠀⠀⢿⣿⣦⣄⣀⣠⣴⣿⣿⠁⠀⠈⠻⣿⣿⣿⣿⡿⠏⠀⠀⠀⠀";
        f1826[18] = "⠀⠀⠀⠀⠀⠀⠀⠈⠛⠻⠿⠿⠿⠿⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var6 = 132878713 ^ 1809389935 ^ Integer.parseInt("860085435");
        int var3 = new Random(218347204394209590L).nextInt();
        f1823 = 2048892123 ^ var3;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -74799766) {
            var6 = 188467469 ^ var6;
            AtomicInteger var0 = new AtomicInteger();
            f1822 = var0;
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1571492606) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1492039908 ^ var6)) {
                    int var10000 = 2125720509 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -74799766
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1660464606 ^ var6)) {
                        var10000 = 474086592 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public static String cbmlbxjhdf(byte[] par0, int par1) {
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
            byte[] var27 = f1825;
            int var31 = var7;
            byte[] var34 = f1825;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m1637() {
        return new byte[]{
            112,
            46,
            113,
            13,
            104,
            58,
            121,
            72,
            83,
            76,
            6,
            13,
            99,
            41,
            9,
            91,
            116,
            123,
            107,
            52,
            39,
            65,
            99,
            18,
            63,
            90,
            118,
            35,
            122,
            96,
            14,
            48,
            25,
            111,
            82,
            48,
            42,
            126,
            91,
            23,
            74,
            90,
            23,
            36
        };
    }

    private static byte[] m1638() {
        return new byte[]{-65, -26, 68, 106, 95, 127, 73, 26, 103, 15, 49, 21, 81, 95, 63, 12, 67, 42, 90, 109, 18, 7};
    }

    private static byte[] m1639() {
        return new byte[]{-65, -26, 68, 107, 95, 105, 73, 17, 103, 28, 49, 91, 81, 119, 63, 31, 67, 54};
    }

    private static byte[] m1640() {
        return new byte[]{-65, -29, 66, 97, 95, 127, 73, 26, 107, 11, 55, 18, 80, 81, 62, 10, 68, 41, 83, 111, 22, 7};
    }

    private static byte[] m1641() {
        return new byte[]{-65, -29, 66, 96, 95, 105, 73, 17, 107, 24, 55, 92, 80, 121, 62, 25, 68, 53};
    }

    private static byte[] m1642() {
        return new byte[]{
            -73, -28, 73, 90, 91, 101, 76, 17, 97, 28, 51, 91, 91, 127, 56, 47, 65, 58, 82, 114, 31, 28, 80, 87, 10, 64
        };
    }

    private static int m1643(int par0, int par1) {
        return par1 ^ par0;
    }

    public static class HttpResponse {
        private final String f1655;
        private final int f1656;
        private static int f1657;
        private transient int f1658;
        private static byte[] f1659 = m1461();
        private static String[] f1660 = new String[15];

        public String getContent() {
            int var5 = 1742421856 ^ 1686012881 ^ 1653740057;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 163411267) {
                var5 = 1798271434 ^ var5;
                C275.HttpResponse var1 = this;
                return var1.f1655;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 163411267) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1636342847 ^ var5)) {
                    int var10000 = 914424692 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1355217680
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (254536843 ^ var5)) {
                        var10000 = 1532425666 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        public int getResponse() {
            int var5 = 1788367395 ^ 409577675 ^ 1653740057;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -2095102072) {
                var5 = 1288628677 ^ var5;
                C275.HttpResponse var1 = this;
                return var1.f1656;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -2095102072) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2101713060 ^ var5)) {
                    int var10000 = 701188849 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -446166622
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1422732115 ^ var5)) {
                        var10000 = 1442601028 ^ var5;
                        throw new RuntimeException();
                    }
                }
            }
        }

        public HttpResponse(String par0, int par1) {
        super();
            int var10 = 470528206 ^ 414258677;
            
            

            while (true) {
                switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var10)) {
                    case 74382941:
                        var10 = 195945797 ^ var10;
                    case 262822203:
                        var10 = 740320337 ^ 348971094 ^ Integer.parseInt("939246713");
                        this.f1658 = 1656542353 ^ f1657;
                        var10 = m1462(var10, 1181338270);
                        C275.HttpResponse var5 = this;
                        String var4 = par0;
                        var5.f1655 = var4;
                        C275.HttpResponse var6 = this;
                        int var7 = par1;
                        var6.f1656 = var7;
                        return;
                    case 103951619:
                    default:
                        throw new IllegalAccessException();
                    case 195749915:
                }
            }
        }

        static {
            f1660[0] = "⢀⡴⠑⡄⠀⠀⠀⠀⠀⠀⠀⣀⣀⣤⣤⣤⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1660[1] = "⠸⡇⠀⠿⡀⠀⠀⠀⣀⡴⢿⣿⣿⣿⣿⣿⣿⣿⣷⣦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1660[2] = "⠀⠀⠀⠀⠑⢄⣠⠾⠁⣀⣄⡈⠙⣿⣿⣿⣿⣿⣿⣿⣿⣆⠀⠀⠀⠀⠀⠀⠀⠀";
            f1660[3] = "⠀⠀⠀⠀⢀⡀⠁⠀⠀⠈⠙⠛⠂⠈⣿⣿⣿⣿⣿⠿⡿⢿⣆⠀⠀⠀⠀⠀⠀⠀";
            f1660[4] = "⠀⠀⠀⢀⡾⣁⣀⠀⠴⠂⠙⣗⡀⠀⢻⣿⣿⠭⢤⣴⣦⣤⣹⠀⠀⠀⢀⢴⣶⣆";
            f1660[5] = "⠀⠀⢀⣾⣿⣿⣿⣷⣮⣽⣾⣿⣥⣴⣿⣿⡿⢂⠔⢚⡿⢿⣿⣦⣴⣾⠁⠸⣼⡿";
            f1660[6] = "⠀⢀⡞⠁⠙⠻⠿⠟⠉⠀⠛⢹⣿⣿⣿⣿⣿⣌⢤⣼⣿⣾⣿⡟⠉⠀⠀⠀⠀⠀";
            f1660[7] = "⠀⣾⣷⣶⠇⠀⠀⣤⣄⣀⡀⠈⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1660[8] = "⠀⠉⠈⠉⠀⠀⢦⡈⢻⣿⣿⣿⣶⣶⣶⣶⣤⣽⡹⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1660[9] = "⠀⠀⠀⠀⠀⠀⠀⠉⠲⣽⡻⢿⣿⣿⣿⣿⣿⣿⣷⣜⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀";
            f1660[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣷⣶⣮⣭⣽⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀";
            f1660[11] = "⠀⠀⠀⠀⠀⠀⣀⣀⣈⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠇⠀⠀⠀⠀⠀⠀⠀";
            f1660[12] = "⠀⠀⠀⠀⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀";
            f1660[13] = "⠀⠀⠀⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠟⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀";
            f1660[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠉⠛⠻⠿⠿⠿⠿⠛⠉              ";
            int var3 = new Random(-2523544119004295683L).nextInt();
            f1657 = -976070288 ^ var3;
        }

        public static String ghtqvvkmod(byte[] par0, int par1) {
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
                byte[] var28 = f1659;
                int var31 = var9;
                byte[] var34 = f1659;
                int var35 = var34.length;
                int var32 = var31 % var35;
                byte var29 = var28[var32];
                int var24 = var23 ^ var29;
                byte var25 = (byte)var24;
                var16[var19] = var25;
                var9++;
            }
        }

        private static byte[] m1461() {
            return new byte[]{
                38,
                64,
                112,
                103,
                80,
                124,
                55,
                88,
                103,
                36,
                15,
                26,
                25,
                41,
                16,
                112,
                118,
                62,
                23,
                125,
                63,
                54,
                59,
                67,
                5,
                112,
                108,
                61,
                123,
                116,
                97,
                119,
                122,
                114,
                71,
                42,
                54,
                117,
                78,
                60,
                33,
                44,
                76,
                59,
                117,
                58,
                110,
                75,
                8,
                49,
                100,
                124,
                44,
                25,
                106,
                29,
                97,
                56,
                104,
                117,
                1,
                79,
                1,
                85,
                106,
                118,
                112,
                65,
                93,
                15,
                34,
                32,
                21,
                62,
                97,
                3,
                111,
                32,
                80,
                70,
                116,
                36,
                43,
                26,
                13,
                100,
                10,
                123,
                49,
                107,
                45,
                11,
                116,
                124,
                54,
                50,
                52,
                7,
                123,
                72,
                28,
                41,
                51,
                29,
                79,
                102,
                105,
                74,
                56,
                53,
                109,
                46,
                54,
                78,
                91,
                34
            };
        }

        private static int m1462(int par0, int par1) {
            return par0 ^ par1;
        }
    }
}
