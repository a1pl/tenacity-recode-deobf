package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.shader.Framebuffer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C267 {
    private Framebuffer f1598;
    private static int f1599;
    private transient int f1600;
    private static String f1601 = ByteBuffer.wrap(m1386()).asCharBuffer().toString();
    private static String[] f1602 = new String[15];

    public C267() {
        super();
        int var9 = 1406749617 ^ 934571947;
        
        
        var9 = m1387(var9, 1070280371);
        var9 = 588220309 ^ 1886866663 ^ Integer.parseInt("148816347");
        this.f1600 = 1862598402 ^ f1599;
        var9 = m1387(var9, 244744435);
        var9 = 189512801 ^ var9;
        C267 var6 = this;
        byte var3 = 1;
        byte var4 = 1;
        boolean var5 = true;
        Framebuffer var2 = new Framebuffer(var3, var4, var5);
        var6.f1598 = var2;
        var9 = 403207441 ^ var9;
    }

    public void resize() {
        int var8 = 1218403633 ^ 916126295 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1915605464) {
            var8 = 653282692 ^ var8;
            C267 var1 = this;
            C267 var2 = this;
            Framebuffer var4 = var2.f1598;
            byte var3 = (byte)(927598656 ^ var8);
            Framebuffer var5 = C335.createFrameBuffer(var4, (boolean)var3);
            var1.f1598 = var5;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -1169145335) {
                var8 = 1276871921 ^ var8;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1169145335) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (148332905 ^ var8)) {
                        int var11 = 556284051 ^ var8;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == -628333181
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) == (2101115409 ^ var8)) {
                            var11 = 1354950038 ^ var8;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != -1915605464) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var8) != (179977064 ^ var8));

            int var10000 = 1062516359 ^ var8;
            throw new IllegalAccessException("double");
        }
    }

    public void bind() {
        int var6 = 1665967984 ^ 1026536905 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1897430831) {
            var6 ^= 1481733398;
            C267 var1 = this;
            Framebuffer var3 = var1.f1598;
            byte var2 = (byte)(1770882316 ^ var6);
            var3.bindFramebuffer((boolean)var2);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1282156643) {
                var6 = 1407362251 ^ var6;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1282156643) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1627183400 ^ var6)) {
                int var10000 = 1757720641 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -747041223
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1230389875 ^ var6)) {
                    var10000 = 564993798 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1897430831
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1804167205 ^ var6)) {
                        var10000 = 2008779820 ^ var6;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void clear() {
        int var5 = 1614389360 ^ 997205021 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1481427343) {
            var5 ^= 1907397011;
            C267 var1 = this;
            Framebuffer var2 = var1.f1598;
            var2.framebufferClear();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 708295402) {
                var5 = 1853950779 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != -1481427343) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1110602203 ^ var5)) {
                int var10000 = 1812449305 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 708295402
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (740194714 ^ var5)) {
                    var10000 = 1255144896 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    public void unbind() {
        int var5 = 1420694544 ^ 1894321531 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1606934082) {
            var5 ^= 1191496108;
            C267 var1 = this;
            Framebuffer var2 = var1.f1598;
            var2.unbindFramebuffer();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1742836512) {
                var5 = 774108947 ^ var5;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1606934082) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1583631745 ^ var5)) {
                int var10000 = 1336018073 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 1742836512
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (2083803083 ^ var5)) {
                    var10000 = 155483775 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 385756089
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1618412316 ^ var5)) {
                        var10000 = 1081837334 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public int getTextureID() {
        int var6 = 398964845 ^ 317120218 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1425285283) {
            var6 = 1075737808 ^ var6;
            C267 var1 = this;
            Framebuffer var2 = var1.f1598;
            return var2.framebufferTexture;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1409779233) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1290124205 ^ var6)) {
                int var10000 = 1847525427 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1425285283
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (619830905 ^ var6)) {
                    var10000 = 505723623 ^ var6;
                    throw new RuntimeException();
                }
            }
        }
    }

    public int getWidth() {
        int var6 = 714738917 ^ 614169373 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 234138331) {
            var6 = 1210617140 ^ var6;
            C267 var1 = this;
            Framebuffer var2 = var1.f1598;
            return var2.framebufferWidth;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 1286652793) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (384194367 ^ var6)) {
                int var10000 = 1914083809 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 234138331
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1771967848 ^ var6)) {
                    var10000 = 6511631 ^ var6;
                    throw new IllegalAccessException();
                }
            }
        }
    }

    public int getHeight() {
        int var6 = 633242605 ^ 1226503639 ^ 1874846371;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 417113288) {
            var6 = 640377439 ^ var6;
            C267 var1 = this;
            Framebuffer var2 = var1.f1598;
            return var2.framebufferHeight;
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != 417113288) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (945277901 ^ var6)) {
                int var10000 = 9026786 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 696759857
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1883658271 ^ var6)) {
                    var10000 = 813370665 ^ var6;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f1602[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
        f1602[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
        f1602[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
        f1602[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
        f1602[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
        f1602[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
        f1602[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
        f1602[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
        f1602[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
        f1602[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
        f1602[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
        f1602[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
        f1602[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
        f1602[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
        f1602[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
        int var3 = new Random(-8797617288651288553L).nextInt();
        f1599 = 1951352223 ^ var3;
    }

    public static String inhuvypxhx(byte[] par0, int par1) {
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
        String var29 = f1601;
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

    private static byte[] m1386() {
        return new byte[0];
    }

    private static int m1387(int par0, int par1) {
        return par1 ^ par0;
    }
}
