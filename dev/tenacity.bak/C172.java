package dev.tenacity;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C172 extends C259 {
    private static int f1019;
    private transient int f1020;
    private static String f1021 = ByteBuffer.wrap(m911()).asCharBuffer().toString();
    private static String[] f1022 = new String[17];

    public C172() {
        super("name", "copies your name to the clipboard", ".name", new String[var5]);
        int var9 = 1741587696 ^ 1437321329;
        
        String var2 = "name";
        String var3 = "copies your name to the clipboard";
        String var4 = ".name";
        byte var5 = 0;
        String[] var6 = new String[var5];
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                case 27555420:
                    var9 = 1934289061 ^ var9;
                case 195022698:
                    var9 = 965093656 ^ 222771767 ^ Integer.parseInt("1978578699");
                    this.f1020 = 1874241091 ^ f1019;

                    label22:
                    while (true) {
                        switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var9)) {
                            case 239865642:
                                var9 ^= 1792663162;
                            case 827453984:
                                break label22;
                            case 1101600149:
                                break;
                            case 1699580262:
                            default:
                                throw new IOException();
                        }
                    }

                    var9 = 412875313 ^ var9;
                    return;
                case 812452910:
                    break;
                case 2068038375:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public void execute(String[] par0) {
        int var10 = 1758075918 ^ 1236845811 ^ 638721872;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 990264680) {
            var10 = 1482323017 ^ var10;
            C172 var2 = this;
            Minecraft var4 = var2.mc;
            EntityPlayerSP var5 = var4.thePlayer;
            String var6 = var5.getName();
            C253.copy(var6);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -103440606) {
                var10 = 1514927564 ^ var10;
                C172 var7 = this;
                String var3 = hgfspprhwy(m910(), var10);
                var7.sendChatWithInfo(var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 730476864) {
                    var10 = 912668606 ^ var10;
                } else {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 730476864) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (1871543418 ^ var10));

                    int var16 = 808303463 ^ var10;
                    throw new RuntimeException("double");
                }
            } else {
                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != -103440606) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2118839481 ^ var10));

                int var15 = 1477949414 ^ var10;
                throw new RuntimeException("double");
            }
        } else {
            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 990264680) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1415919708 ^ var10)) {
                    int var10000 = 1744541778 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1732539215
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (573375827 ^ var10)) {
                        var10000 = 1036258604 ^ var10;
                        throw new IOException();
                    }
                }
            }
        }
    }

    static {
        f1022[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f1022[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f1022[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f1022[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f1022[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f1022[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f1022[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f1022[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f1022[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f1022[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f1022[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f1022[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f1022[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f1022[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f1022[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f1022[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f1022[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(-8905383658440430535L).nextInt();
        f1019 = -37539778 ^ var3;
    }

    public static String hgfspprhwy(byte[] par0, int par1) {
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
        String var29 = f1021;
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

    private static byte[] m910() {
        return new byte[]{0, 0, 0, 33, 0, 0, 0, 0};
    }

    private static byte[] m911() {
        return new byte[]{
            57,
            114,
            51,
            95,
            57,
            70,
            48,
            81,
            57,
            84,
            51,
            84,
            57,
            22,
            48,
            65,
            57,
            94,
            51,
            69,
            57,
            68,
            48,
            24,
            57,
            95,
            51,
            81,
            57,
            91,
            48,
            93,
            57,
            17,
            51,
            68,
            57,
            89,
            48,
            24,
            57,
            69,
            51,
            88,
            57,
            83,
            48,
            24,
            57,
            82,
            51,
            92,
            57,
            95,
            48,
            72,
            57,
            83,
            51,
            95,
            57,
            87,
            48,
            74,
            57,
            85
        };
    }
}
