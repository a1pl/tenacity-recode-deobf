package dev.tenacity.utils.client;

import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.platform.ViaPlatform;
import de.gerrygames.viarewind.api.ViaRewindConfigImpl;
import de.gerrygames.viarewind.api.ViaRewindPlatform;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Random;
import java.util.logging.Logger;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class TenacityViaRewindPlatform implements ViaRewindPlatform {
    private static int f392;
    private transient int f393;
    private static String f394 = ByteBuffer.wrap(m273()).asCharBuffer().toString();
    private static String[] f395 = new String[15];

    public TenacityViaRewindPlatform(File par0) {
        super();
        int var17 = 1742807177 ^ 535162791;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                case 143206765:
                    var17 = 258201013 ^ var17;
                case 1649562753:
                    var17 = 1464159754 ^ 771161023 ^ Integer.parseInt("232042286");
                    this.f393 = 663722604 ^ f392;

                    label22:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var17)) {
                            case 123188459:
                                var17 ^= 1239866282;
                                break label22;
                            case 480758000:
                                break;
                            case 1239427748:
                                break label22;
                            case 2106823952:
                            default:
                                throw new IOException();
                        }
                    }

                    var17 = 1629955150 ^ var17;
                    File var3 = par0;
                    Path var10 = var3.toPath();
                    String var4 = "ViaRewind";
                    Path var11 = var10.resolve(var4);
                    String var14 = "config.yml";
                    Path var12 = var11.resolve(var14);
                    File var13 = var12.toFile();
                    ViaRewindConfigImpl var6 = new ViaRewindConfigImpl(var13);
                    ViaRewindConfigImpl var5 = var6;
                    var17 = 189853989 ^ var17;
                    ViaRewindConfigImpl var7 = var5;
                    var7.reloadConfig();
                    var17 = 1825471812 ^ var17;
                    TenacityViaRewindPlatform var8 = this;
                    ViaRewindConfigImpl var9 = var5;
                    var8.init(var9);
                    var17 = 1697644683 ^ var17;
                    return;
                case 888030395:
                default:
                    throw new IOException();
                case 1315928695:
            }
        }
    }

    public Logger getLogger() {
        int var5 = 1053393026 ^ 415183606 ^ 1904032197;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1201906294) {
            var5 = 353678232 ^ var5;
            ViaPlatform var1 = Videv.tenacity.getPlatform();
            return var1.getLogger();
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 284803402) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1140015225 ^ var5)) {
                int var10000 = 1605374405 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1201906294
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1861533256 ^ var5)) {
                    var10000 = 2131268839 ^ var5;
                    throw new IOException();
                }
            }
        }
    }

    static {
        f395[0] = "⠄⠄⠄⢰⣧⣼⣯⠄⣸⣠⣶⣶⣦⣾⠄⠄⠄⠄⡀⠄⢀⣿⣿⠄⠄⠄⢸⡇⠄⠄";
        f395[1] = "⠄⠄⠄⣾⣿⠿⠿⠶⠿⢿⣿⣿⣿⣿⣦⣤⣄⢀⡅⢠⣾⣛⡉⠄⠄⠄⠸⢀⣿⠄";
        f395[2] = "⠄⠄⢀⡋⣡⣴⣶⣶⡀⠄⠄⠙⢿⣿⣿⣿⣿⣿⣴⣿⣿⣿⢃⣤⣄⣀⣥⣿⣿⠄";
        f395[3] = "⠄⠄⢸⣇⠻⣿⣿⣿⣧⣀⢀⣠⡌⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⠿⣿⣿⣿⠄";
        f395[4] = "⠄⢀⢸⣿⣷⣤⣤⣤⣬⣙⣛⢿⣿⣿⣿⣿⣿⣿⡿⣿⣿⡍⠄⠄⢀⣤⣄⠉⠋⣰";
        f395[5] = "⠄⣼⣖⣿⣿⣿⣿⣿⣿⣿⣿⣿⢿⣿⣿⣿⣿⣿⢇⣿⣿⡷⠶⠶⢿⣿⣿⠇⢀⣤";
        f395[6] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣽⣿⣿⣿⡇⣿⣿⣿⣿⣿⣿⣷⣶⣥⣴⣿⡗";
        f395[7] = "⢀⠈⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠄";
        f395[8] = "⢸⣿⣦⣌⣛⣻⣿⣿⣧⠙⠛⠛⡭⠅⠒⠦⠭⣭⡻⣿⣿⣿⣿⣿⣿⣿⣿⡿⠃⠄";
        f395[9] = "⠘⣿⣿⣿⣿⣿⣿⣿⣿⡆⠄⠄⠄⠄⠄⠄⠄⠄⠹⠈⢋⣽⣿⣿⣿⣿⣵⣾⠃⠄";
        f395[10] = "⠄⠘⣿⣿⣿⣿⣿⣿⣿⣿⠄⣴⣿⣶⣄⠄⣴⣶⠄⢀⣾⣿⣿⣿⣿⣿⣿⠃⠄⠄";
        f395[11] = "⠄⠄⠈⠻⣿⣿⣿⣿⣿⣿⡄⢻⣿⣿⣿⠄⣿⣿⡀⣾⣿⣿⣿⣿⣛⠛⠁⠄⠄⠄";
        f395[12] = "⠄⠄⠄⠄⠈⠛⢿⣿⣿⣿⠁⠞⢿⣿⣿⡄⢿⣿⡇⣸⣿⣿⠿⠛⠁⠄⠄⠄⠄⠄";
        f395[13] = "⠄⠄⠄⠄⠄⠄⠄⠉⠻⣿⣿⣾⣦⡙⠻⣷⣾⣿⠃⠿⠋⠁⠄⠄⠄⠄⠄⢀⣠⣴";
        f395[14] = "⣿⣿⣿⣶⣶⣮⣥⣒⠲⢮⣝⡿⣿⣿⡆⣿⡿⠃⠄⠄⠄⠄⠄⠄⠄⣠⣴⣿⣿⣿";
        int var3 = new Random(-3825224250907996537L).nextInt();
        f392 = -255450988 ^ var3;
    }

    public static String vuoopjtrfy(byte[] par0, int par1) {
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
        String var29 = f394;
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

    private static byte[] m273() {
        return new byte[0];
    }
}
