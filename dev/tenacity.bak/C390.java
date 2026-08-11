package dev.tenacity;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumChatFormatting;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C390 extends GuiScreen {
    private GuiScreen f2409;
    public C390.SlotList list;
    private static int f2410;
    private transient int f2411;
    private static String[] f2412 = new String[17];

    public C390(GuiScreen par0) {
        super();
        int var7 = 386376001 ^ 1511657684;
        
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var7)) {
                case 90817805:
                    var7 = 1197699421 ^ var7;
                case 1212315544:
                    var7 = 1446230743 ^ 418029778 ^ Integer.parseInt("1151851213");
                    this.f2411 = 685162367 ^ f2410;
                    var7 = m2436(var7, 1803723303);
                    var7 = 1093122373 ^ var7;
                    C390 var4 = this;
                    GuiScreen var3 = par0;
                    var4.f2409 = var3;
                    var7 = 1910754485 ^ var7;
                    return;
                case 905997179:
                    break;
                case 1417687680:
                default:
                    throw new RuntimeException();
            }
        }
    }

    @Override
    public void initGui() {
        int var54 = 933782563 ^ 1239906008 ^ 1984818255;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 1075312032) {
            var54 ^= 1237239307;
            C390 var1 = this;
            var1.initGui();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 232900090) {
                var54 ^= 355373080;
                C390 var10 = this;
                List var11 = var10.buttonList;
                byte var3 = (byte)(1418897574 ^ var54);
                C390 var4 = this;
                int var21 = var4.width;
                byte var5 = (byte)(1418897573 ^ var54);
                int var22 = var21 / var5;
                byte var29 = (byte)(1418897603 ^ var54);
                int var23 = var22 - var29;
                C390 var30 = this;
                int var31 = var30.height;
                byte var6 = (byte)(1418897598 ^ var54);
                int var32 = var31 - var6;
                short var40 = (short)(1418897519 ^ var54);
                byte var7 = (byte)(1418897587 ^ var54);
                String var8 = movymrwmdc(m2428(), m2427(), var54);
                GuiButton var2 = new GuiButton(var3, var23, var32, var40, var7, var8);
                boolean var12 = var11.add(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1533721286) {
                    var54 = 1228908505 ^ var54;
                    C390 var13 = this;
                    List var14 = var13.buttonList;
                    byte var19 = (byte)(497880956 ^ var54);
                    C390 var24 = this;
                    int var25 = var24.width;
                    byte var33 = (byte)(497880956 ^ var54);
                    int var26 = var25 / var33;
                    short var34 = (short)(497881034 ^ var54);
                    int var27 = var26 - var34;
                    C390 var35 = this;
                    int var36 = var35.height;
                    byte var41 = (byte)(497880935 ^ var54);
                    int var37 = var36 - var41;
                    byte var42 = (byte)(497880885 ^ var54);
                    byte var45 = (byte)(497880938 ^ var54);
                    String var47 = movymrwmdc(m2429(), m2427(), var54);
                    GuiButton var17 = new GuiButton(var19, var27, var37, var42, var45, var47);
                    boolean var15 = var14.add(var17);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -311919632) {
                        var54 = 1043417589 ^ var54;
                        C390 var16 = this;
                        C390 var20 = this;
                        Minecraft var28 = mc;
                        C390 var38 = this;
                        int var39 = var38.width;
                        C390 var43 = this;
                        int var44 = var43.height;
                        byte var46 = (byte)(597444267 ^ var54);
                        C390 var48 = this;
                        int var49 = var48.height;
                        byte var9 = (byte)(597444267 ^ var54);
                        int var50 = var49 - var9;
                        byte var51 = (byte)(597444225 ^ var54);
                        C390.SlotList var18 = var20.new SlotList(var20, var28, var39, var44, var46, var50, var51);
                        var16.list = var18;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 484586585) {
                            var54 = 1380584671 ^ var54;
                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 484586585) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1832658684 ^ var54));

                        int var61 = 718384745 ^ var54;
                        throw new IOException("double");
                    }

                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != -311919632) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != (1361107152 ^ var54));

                    int var60 = 1792595027 ^ var54;
                    throw new IOException("double");
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) != 1075312032) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1671437529 ^ var54)) {
                int var10000 = 1769994837 ^ var54;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == -1533721286
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1291743778 ^ var54)) {
                    var10000 = 359847285 ^ var54;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == 232900090
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var54) == (1089505479 ^ var54)) {
                        var10000 = 968934382 ^ var54;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        int var21;
        label76: {
            var21 = 1506896997 ^ 19030413 ^ 1984818255;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1979125049) {
                var21 ^= 76259543;
                C390 var2 = this;
                C390.SlotList var5 = var2.list;
                GuiButton var3 = par0;
                var5.actionPerformed(var3);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1370098561) {
                    var21 = 917906264 ^ var21;
                    GuiButton var6 = par0;
                    int var7 = var6.id;
                    byte var12 = (byte)(478372393 ^ var21);
                    if (var7 == var12) {
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -467988160) {
                            do {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -467988160) {
                                }
                            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != (1154627750 ^ var21));

                            int var10000 = 1280707698 ^ var21;
                            throw new IOException("double");
                        }

                        var21 = 398163122 ^ var21;
                        Minecraft var8 = mc;
                        C58 var4 = new C58();
                        GuiMultiplayer var13 = new GuiMultiplayer(var4);
                        var8.displayGuiScreen(var13);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1505817808) {
                            break label76;
                        }

                        var21 ^= 2055642348;
                    } else {
                        var21 = m2436(var21, 1832771678);
                    }

                    GuiButton var9 = par0;
                    int var10 = var9.id;
                    byte var14 = (byte)(1908310644 ^ var21);
                    if (var10 != var14) {
                        var21 = m2436(var21, 1739419173);
                        return;
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1913384013) {
                        break label76;
                    }

                    var21 = 1387261337 ^ var21;
                    Minecraft var11 = mc;
                    C390 var16 = this;
                    C228 var15 = new C228(var16);
                    var11.displayGuiScreen(var15);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 411795321) {
                        var21 = 889357244 ^ var21;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != 1979125049) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1916063526 ^ var21)) {
                    int var24 = 405563597 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 411795321
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1938067341 ^ var21)) {
                        var24 = 353272100 ^ var21;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1370098561
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (2098003137 ^ var21)) {
                            var24 = 1496587105 ^ var21;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) != -1913384013) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1561958187 ^ var21)) {
                int var27 = 1395694762 ^ var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == 1505817808
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (1658270503 ^ var21)) {
                    var27 = 1638366426 ^ var21;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == -1331731816
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var21) == (243048649 ^ var21)) {
                        var27 = 483603321 ^ var21;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    @Override
    protected void keyTyped(char par0, int par1) {
        int var10 = 1754703089 ^ 1048129212 ^ 1984818255;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 85143569) {
            var10 = 81655713 ^ var10;
            int var3 = par1;
            byte var4 = (byte)(612340130 ^ var10);
            if (var3 == var4) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 603753753) {
                    var10 ^= 1702514223;
                    Minecraft var6 = mc;
                    C58 var5 = new C58();
                    GuiMultiplayer var7 = new GuiMultiplayer(var5);
                    var6.displayGuiScreen(var7);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 137296994) {
                        var10 = 1083609612 ^ var10;
                        return;
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 211446784) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (925464234 ^ var10)) {
                        int var14 = 95658545 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 603753753
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (681031935 ^ var10)) {
                            var14 = 1908890718 ^ var10;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 137296994
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1541070279 ^ var10)) {
                                var14 = 613036175 ^ var10;
                                throw new IllegalAccessException();
                            }
                        }
                    }
                }
            } else {
                var10 = m2436(var10, 636279843);
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 85143569) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != (2033627071 ^ var10));

            int var10000 = 1156414436 ^ var10;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        int var6 = 890391875 ^ 2078471872 ^ 1984818255;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -974471583) {
            var6 ^= 1430310951;
            C390 var1 = this;
            C390.SlotList var2 = var1.list;
            var2.handleMouseInput();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1877753691) {
                var6 ^= 1013011678;
                C390 var3 = this;
                var3.handleMouseInput();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -1931044438) {
                    var6 = 1562716201 ^ var6;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) != -1931044438) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1288518933 ^ var6)) {
                int var10000 = 785406512 ^ var6;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == 1877753691
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1906167525 ^ var6)) {
                    var10000 = 1433393200 ^ var6;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == -974471583
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var6) == (1026558762 ^ var6)) {
                        var10000 = 681243695 ^ var6;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        int var160 = 1263066718 ^ 2096043890 ^ 1984818255;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 256977690) {
            label169: {
                label168: {
                    label167: {
                        label166: {
                            var160 = 666656204 ^ var160;
                            C390 var4 = this;
                            C390.SlotList var19 = var4.list;
                            int var5 = par0;
                            int var6 = par1;
                            float var7 = par2;
                            var19.drawScreen(var5, var6, var7);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 850642299) {
                                var160 = 61278912 ^ var160;
                                GlStateManager.pushMatrix();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 797676411) {
                                    break label166;
                                }

                                var160 ^= 982836547;
                                double var20 = 2.0;
                                double var81 = 2.0;
                                double var8 = 2.0;
                                GlStateManager.scale(var20, var81, var8);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != -80955038) {
                                    break label166;
                                }

                                var160 = 384666132 ^ var160;
                                StringBuilder var22 = new StringBuilder();
                                EnumChatFormatting var58 = EnumChatFormatting.LIGHT_PURPLE;
                                StringBuilder var23 = var22.append(var58);
                                EnumChatFormatting var59 = EnumChatFormatting.BOLD;
                                StringBuilder var24 = var23.append(var59);
                                String var60 = movymrwmdc(m2430(), m2427(), var160);
                                StringBuilder var25 = var24.append(var60);
                                String var26 = var25.toString();
                                String var12 = var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1279322562) {
                                    break label167;
                                }

                                var160 = 797014238 ^ var160;
                                C390 var27 = this;
                                C390 var61 = this;
                                IFontRenderer var62 = var61.fontRendererObj;
                                String var83 = var12;
                                C390 var92 = this;
                                int var93 = var92.width;
                                float var94 = var93;
                                C390 var120 = this;
                                IFontRenderer var121 = var120.fontRendererObj;
                                String var10 = var12;
                                float var122 = var121.getStringWidth(var10);
                                float var143 = 2.0F;
                                float var123 = var122 * var143;
                                float var95 = var94 - var123;
                                float var124 = 4.0F;
                                float var96 = var95 / var124;
                                int var97 = (int)var96;
                                byte var125 = (byte)(1711891939 ^ var160);
                                byte var144 = (byte)(-1711891943 ^ var160);
                                var27.drawString(var62, var83, var97, var125, var144);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 810233651) {
                                    var160 = 1693279823 ^ var160;
                                    GlStateManager.popMatrix();
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 387980616) {
                                        break label168;
                                    }

                                    var160 = 245487900 ^ var160;
                                    C28 var28 = C28.getInstance();
                                    int var29 = var28.getVersion();
                                    ProtocolVersion var30 = C315.getProtocolById(var29);
                                    String var31 = var30.getName();
                                    String var13 = var31;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1647236520) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1647236520) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != (2091187176 ^ var160));

                                        int var177 = 433139319 ^ var160;
                                        throw new IOException("double");
                                    }

                                    var160 = 390210303 ^ var160;
                                    C28 var32 = C28.getInstance();
                                    int var33 = var32.getVersion();
                                    C164 var34 = C315.getProtocolInfoById(var33);
                                    String var35 = var34.getName();
                                    String var14 = var35;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != -666910128) {
                                        break label168;
                                    }

                                    var160 = 1900021037 ^ var160;
                                    C28 var36 = C28.getInstance();
                                    int var37 = var36.getVersion();
                                    C164 var38 = C315.getProtocolInfoById(var37);
                                    String var39 = var38.getReleaseDate();
                                    String var15 = var39;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1379920699) {
                                        break label167;
                                    }

                                    var160 = 1090191229 ^ var160;
                                    StringBuilder var40 = new StringBuilder();
                                    String var63 = movymrwmdc(m2431(), m2427(), var160);
                                    StringBuilder var41 = var40.append(var63);
                                    String var64 = var13;
                                    StringBuilder var42 = var41.append(var64);
                                    String var65 = movymrwmdc(m2432(), m2427(), var160);
                                    StringBuilder var43 = var42.append(var65);
                                    String var66 = var14;
                                    StringBuilder var44 = var43.append(var66);
                                    String var45 = var44.toString();
                                    String var16 = var45;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1441272017) {
                                        var160 = 565885164 ^ var160;
                                        StringBuilder var46 = new StringBuilder();
                                        String var67 = movymrwmdc(m2433(), m2427(), var160);
                                        StringBuilder var47 = var46.append(var67);
                                        String var68 = var15;
                                        StringBuilder var48 = var47.append(var68);
                                        String var49 = var48.toString();
                                        String var17 = var49;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1480447920) {
                                            var160 = 1164847766 ^ var160;
                                            byte var50 = (byte)(1315541093 ^ var160);
                                            C390 var69 = this;
                                            IFontRenderer var70 = var69.fontRendererObj;
                                            int var71 = var70.FONT_HEIGHT;
                                            int var51 = var50 + var71;
                                            byte var72 = (byte)(1315541090 ^ var160);
                                            int var52 = var51 * var72;
                                            byte var73 = (byte)(1315541090 ^ var160);
                                            int var53 = var52 + var73;
                                            int var18 = var53;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1934394114) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1934394114) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != (1569144242 ^ var160)
                                                );

                                                int var176 = 1758188646 ^ var160;
                                                throw new RuntimeException("double");
                                            }

                                            var160 = 884552640 ^ var160;
                                            C390 var54 = this;
                                            C390 var74 = this;
                                            IFontRenderer var75 = var74.fontRendererObj;
                                            StringBuilder var84 = new StringBuilder();
                                            EnumChatFormatting var98 = EnumChatFormatting.GRAY;
                                            StringBuilder var85 = var84.append(var98);
                                            EnumChatFormatting var99 = EnumChatFormatting.BOLD;
                                            StringBuilder var86 = var85.append(var99);
                                            String var100 = movymrwmdc(m2434(), m2427(), var160);
                                            StringBuilder var87 = var86.append(var100);
                                            String var88 = var87.toString();
                                            C390 var101 = this;
                                            int var102 = var101.width;
                                            float var103 = var102;
                                            C390 var126 = this;
                                            IFontRenderer var127 = var126.fontRendererObj;
                                            String var145 = movymrwmdc(m2435(), m2427(), var160);
                                            float var128 = var127.getStringWidth(var145);
                                            float var104 = var103 - var128;
                                            float var129 = 2.0F;
                                            float var105 = var104 / var129;
                                            int var106 = (int)var105;
                                            int var130 = var18;
                                            byte var146 = (byte)(-2060493729 ^ var160);
                                            var54.drawString(var75, var88, var106, var130, var146);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != -695919357) {
                                                do {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != -695919357) {
                                                    }
                                                } while (
                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != (230214200 ^ var160)
                                                );

                                                int var175 = 1637196841 ^ var160;
                                                throw new RuntimeException("double");
                                            }

                                            var160 = 1501168321 ^ var160;
                                            C390 var55 = this;
                                            C390 var76 = this;
                                            IFontRenderer var77 = var76.fontRendererObj;
                                            String var89 = var16;
                                            C390 var107 = this;
                                            int var108 = var107.width;
                                            float var109 = var108;
                                            C390 var131 = this;
                                            IFontRenderer var132 = var131.fontRendererObj;
                                            String var147 = var16;
                                            float var133 = var132.getStringWidth(var147);
                                            float var110 = var109 - var133;
                                            float var134 = 2.0F;
                                            float var111 = var110 / var134;
                                            int var112 = (int)var111;
                                            int var135 = var18;
                                            C390 var148 = this;
                                            IFontRenderer var149 = var148.fontRendererObj;
                                            int var150 = var149.FONT_HEIGHT;
                                            int var136 = var135 + var150;
                                            byte var151 = (byte)(-598384994 ^ var160);
                                            var55.drawString(var77, var89, var112, var136, var151);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 492112649) {
                                                break label169;
                                            }

                                            var160 = 136365275 ^ var160;
                                            C390 var56 = this;
                                            C390 var78 = this;
                                            IFontRenderer var79 = var78.fontRendererObj;
                                            String var90 = var17;
                                            C390 var113 = this;
                                            int var114 = var113.width;
                                            float var115 = var114;
                                            C390 var137 = this;
                                            IFontRenderer var138 = var137.fontRendererObj;
                                            String var152 = var17;
                                            float var139 = var138.getStringWidth(var152);
                                            float var116 = var115 - var139;
                                            float var140 = 2.0F;
                                            float var117 = var116 / var140;
                                            int var118 = (int)var117;
                                            int var141 = var18;
                                            C390 var153 = this;
                                            IFontRenderer var154 = var153.fontRendererObj;
                                            int var155 = var154.FONT_HEIGHT;
                                            byte var11 = (byte)(730490296 ^ var160);
                                            int var156 = var155 * var11;
                                            int var142 = var141 + var156;
                                            byte var157 = (byte)(-730490299 ^ var160);
                                            var56.drawString(var79, var90, var118, var142, var157);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1548955089) {
                                                var160 = 1331226222 ^ var160;
                                                C390 var57 = this;
                                                int var80 = par0;
                                                int var91 = par1;
                                                float var119 = par2;
                                                var57.drawScreen(var80, var91, var119);
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 647241379) {
                                                    var160 = 95077312 ^ var160;
                                                    return;
                                                }
                                                break label169;
                                            }
                                            break label167;
                                        }
                                        break label166;
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1441272017) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (528372554 ^ var160)) {
                                    int var170 = 1328973908 ^ var160;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 810233651
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (2059593932 ^ var160)) {
                                        var170 = 1333554945 ^ var160;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 850642299
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (617702833 ^ var160)) {
                                            var170 = 2033060925 ^ var160;
                                            throw new IllegalAccessException();
                                        }
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 797676411) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (715457898 ^ var160)) {
                                int var184 = 1626467268 ^ var160;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1480447920
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (468467965 ^ var160)) {
                                    var184 = 24680696 ^ var160;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == -80955038
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (1817178491 ^ var160)) {
                                        var184 = 381141220 ^ var160;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 1548955089) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (941671854 ^ var160)) {
                            int var180 = 32275652 ^ var160;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 197263523
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (1777050953 ^ var160)) {
                                var180 = 1105984766 ^ var160;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1379920699
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (1938640479 ^ var160)) {
                                    var180 = 614087146 ^ var160;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 1279322562
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (689730412 ^ var160)) {
                                        var180 = 77362574 ^ var160;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 387980616) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (1551445094 ^ var160)) {
                        int var178 = 1869223426 ^ var160;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == -666910128
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (2044384695 ^ var160)) {
                            var178 = 1589511578 ^ var160;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 492112649) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (845601346 ^ var160)) {
                    int var173 = 1545411053 ^ var160;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == 647241379
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) == (327189352 ^ var160)) {
                        var173 = 807194537 ^ var160;
                        throw new RuntimeException("double");
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != 256977690) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var160) != (926707355 ^ var160));

            int var10000 = 1740093249 ^ var160;
            throw new RuntimeException("double");
        }
    }

    static {
        f2412[0] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⠄⣀⣠⣤⣶⣶⣶⣤⣄⣀⣀⠄⠄⠄⠄⠄";
        f2412[1] = "⠄⠄⠄⠄⠄⠄⠄⠄⣀⣤⣤⣶⣿⣿⣿⣿⣿⣿⣿⣟⢿⣿⣿⣿⣶⣤⡀⠄";
        f2412[2] = "⠄⠄⠄⠄⠄⠄⢀⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣜⠿⠿⣿⣿⣧⢓";
        f2412[3] = "⠄⠄⠄⠄⠄⡠⢛⣿⣿⣿⡟⣿⣿⣽⣋⠻⢻⣿⣿⣿⣿⡻⣧⡠⣭⣭⣿⡧";
        f2412[4] = "⠄⠄⠄⠄⠄⢠⣿⡟⣿⢻⠃⣻⣨⣻⠿⡀⣝⡿⣿⣿⣷⣜⣜⢿⣝⡿⡻⢔";
        f2412[5] = "⠄⠄⠄⠄⠄⢸⡟⣷⢿⢈⣚⣓⡡⣻⣿⣶⣬⣛⣓⣉⡻⢿⣎⠢⠻⣴⡾⠫";
        f2412[6] = "⠄⠄⠄⠄⠄⢸⠃⢹⡼⢸⣿⣿⣿⣦⣹⣿⣿⣿⠿⠿⠿⠷⣎⡼⠆⣿⠵⣫";
        f2412[7] = "⠄⠄⠄⠄⠄⠈⠄⠸⡟⡜⣩⡄⠄⣿⣿⣿⣿⣶⢀⢀⣿⣷⣿⣿⡐⡇⡄⣿";
        f2412[8] = "⠄⠄⠄⠄⠄⠄⠄⠄⠁⢶⢻⣧⣖⣿⣿⣿⣿⣿⣿⣿⣿⡏⣿⣇⡟⣇⣷⣿";
        f2412[9] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣆⣤⣽⣿⡿⠿⠿⣿⣿⣦⣴⡇⣿⢨⣾⣿⢹⢸";
        f2412[10] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⣿⠊⡛⢿⣿⣿⣿⣿⡿⣫⢱⢺⡇⡏⣿⣿⣸⡼";
        f2412[11] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⢸⡿⠄⣿⣷⣾⡍⣭⣶⣿⣿⡌⣼⣹⢱⠹⣿⣇⣧";
        f2412[12] = "⠄⠄⠄⠄⠄⠄⠄⠄⠄⣼⠁⣤⣭⣭⡌⢁⣼⣿⣿⣿⢹⡇⣭⣤⣶⣤⡝⡼";
        f2412[13] = "⠄⣀⠤⡀⠄⠄⠄⠄⠄⡏⣈⡻⡿⠃⢀⣾⣿⣿⣿⡿⡼⠁⣿⣿⣿⡿⢷⢸";
        f2412[14] = "⢰⣷⡧⡢⠄⠄⠄⠄⠠⢠⡛⠿⠄⠠⠬⠿⣿⠭⠭⢱⣇⣀⣭⡅⠶⣾⣷⣶";
        f2412[15] = "⠈⢿⣿⣧⠄⠄⠄⠄⢀⡛⠿⠄⠄⠄⠄⢠⠃⠄⠄⡜⠄⠄⣤⢀⣶⣮⡍⣴";
        f2412[16] = "⠄⠈⣿⣿⡀⠄⠄⠄⢩⣝⠃⠄⠄⢀⡄⡎⠄⠄⠄⠇⠄⠄⠅⣴⣶⣶⠄⣶";
        int var3 = new Random(3995918538309330085L).nextInt();
        f2410 = -760714918 ^ var3;
    }

    public static String movymrwmdc(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2427() {
        return new byte[]{
            102,
            31,
            121,
            100,
            72,
            120,
            122,
            120,
            62,
            110,
            110,
            97,
            60,
            69,
            44,
            109,
            48,
            82,
            110,
            10,
            46,
            106,
            68,
            27,
            88,
            14,
            97,
            64,
            40,
            81,
            8,
            117,
            15,
            105,
            125,
            125,
            46,
            93,
            61,
            36,
            54,
            43,
            71,
            94,
            41,
            79,
            16,
            127,
            35,
            69,
            121,
            110,
            112,
            121,
            121,
            26,
            104,
            100,
            22,
            5,
            121,
            84,
            96,
            52,
            51,
            2,
            97,
            43,
            24,
            107,
            105,
            55,
            17,
            122,
            24,
            81,
            12,
            108,
            58,
            20,
            118,
            101,
            113,
            20,
            66,
            36,
            123,
            88,
            49,
            59,
            93,
            79,
            41,
            107,
            121,
            52,
            60,
            54,
            10,
            19,
            44,
            29,
            87,
            125,
            127,
            80,
            105,
            2,
            60,
            122,
            18,
            14,
            71,
            16,
            11,
            29,
            101,
            34,
            117,
            3,
            35,
            48,
            84,
            4,
            39
        };
    }

    private static byte[] m2428() {
        return new byte[]{-87, -44, 72, 30, 112, 32, 77, 46, 9, 48};
    }

    private static byte[] m2429() {
        return new byte[]{-84, -39, 78, 31, 112, 58, 67, 40, 6, 62, 87, 63, 4, 9, 28, 39};
    }

    private static byte[] m2430() {
        return new byte[]{
            -87,
            -46,
            74,
            1,
            126,
            36,
            77,
            40,
            10,
            23,
            95,
            16,
            15,
            38,
            26,
            120,
            7,
            49,
            90,
            91,
            31,
            58,
            119,
            71,
            110,
            73,
            86,
            31
        };
    }

    private static byte[] m2431() {
        return new byte[]{-81, -47, 78, 2, 122, 36, 67, 59, 10, 42, 95, 63, 12, 24, 21, 58, 1, 92, 89, 27};
    }

    private static byte[] m2432() {
        return new byte[]{-81, -47, 78, 116, 122, 108, 67, 105};
    }

    private static byte[] m2433() {
        return new byte[]{-87, -40, 76, 6, 125, 40, 67, 45, 14, 58, 86, 53, 12, 3, 25, 49, 9, 6, 95, 8, 27, 122};
    }

    private static byte[] m2434() {
        return new byte[]{
            -86,
            -48,
            79,
            2,
            124,
            36,
            73,
            61,
            12,
            37,
            92,
            56,
            10,
            26,
            24,
            58,
            3,
            69,
            92,
            123,
            28,
            52,
            114,
            77,
            108,
            88,
            82,
            5,
            26,
            4,
            58,
            36,
            57,
            45,
            73,
            45,
            29,
            5,
            15,
            114
        };
    }

    private static byte[] m2435() {
        return new byte[]{
            -86,
            -48,
            79,
            2,
            124,
            36,
            73,
            61,
            12,
            37,
            92,
            56,
            10,
            26,
            24,
            58,
            3,
            69,
            92,
            123,
            28,
            52,
            114,
            77,
            108,
            88,
            82,
            5,
            26,
            4,
            58,
            36,
            57,
            45,
            73,
            45,
            29,
            5,
            15,
            114
        };
    }

    private static int m2436(int par0, int par1) {
        return par0 ^ par1;
    }

    class SlotList extends GuiSlot {
        private static int f2524;
        private transient int f2525;
        private static String f2526 = ByteBuffer.wrap(m2621()).asCharBuffer().toString();
        private static String[] f2527 = new String[15];

        public SlotList(C390 par0, Minecraft par1, int par2, int par3, int par4, int par5, int par6) {
        super(par1, par2, par3, var12 + var13, par5, 18);
            int var21 = 1965109570 ^ 978091665;
            C390.SlotList var8 = this;
            C390 var9 = par0;
            var8.this$0 = var9;
            var21 = 1891929084 ^ 1332563923;
            
            Minecraft var16 = par1;
            int var10 = par2;
            int var11 = par3;
            int var12 = par4;
            byte var13 = 30;
            int var17 = var12 + var13;
            int var18 = par5;
            byte var14 = 18;
            
            var21 = 2127160065 ^ var21;
            var21 = 500697152 ^ 1702899412 ^ Integer.parseInt("959971770");
            this.f2525 = 450716072 ^ f2524;
            var21 = 1237075625 ^ var21;
            var21 = 2013738658 ^ var21;
        }

        @Override
        protected int getSize() {
            int var5 = 1901780178 ^ 577730783 ^ 26597548;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1794906870) {
                var5 = 1888847192 ^ var5;
                C315[] var1 = C315.values();
                return var1.length;
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 296734665) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (990784648 ^ var5)) {
                    int var10000 = 588205053 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1794906870
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1920821523 ^ var5)) {
                        var10000 = 627668831 ^ var5;
                        throw new IllegalAccessException();
                    }
                }
            }
        }

        @Override
        protected void elementClicked(int par0, boolean par1, int par2, int par3) {
            int var18 = 598445890 ^ 1670438685 ^ 26597548;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 225724314) {
                var18 ^= 759281460;
                C315[] var5 = C315.values();
                int var6 = par0;
                C315 var8 = var5[var6];
                ProtocolVersion var9 = var8.getVersion();
                int var10 = var9.getVersion();
                int var7 = var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1736048187) {
                    var18 = 902257043 ^ var18;
                    C28 var11 = C28.getInstance();
                    int var14 = var7;
                    var11.setVersion(var14);
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -918343006) {
                        var18 = 1592940773 ^ var18;
                        C28 var12 = C28.getInstance();
                        C142 var13 = var12.asyncSlider;
                        int var15 = var7;
                        var13.setVersion(var15);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1053947272) {
                            var18 = 227716941 ^ var18;
                            return;
                        }

                        do {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1053947272) {
                            }
                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != (1877947738 ^ var18));

                        int var25 = 1415048114 ^ var18;
                        throw new IllegalAccessException("double");
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 1380224992) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (896957294 ^ var18)) {
                            int var23 = 80760590 ^ var18;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == -918343006
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (105969150 ^ var18)) {
                                var23 = 1169167049 ^ var18;
                                throw new IOException("double");
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) != 225724314) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (299658729 ^ var18)) {
                    int var10000 = 175497905 ^ var18;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == 1736048187
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var18) == (1353767049 ^ var18)) {
                        var10000 = 418310055 ^ var18;
                        throw new IOException();
                    }
                }
            }
        }

        @Override
        protected boolean isSelected(int par0) {
            int var5 = 1221273216 ^ 745728676 ^ 26597548;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 694199363) {
                var5 = 1835336496 ^ var5;
                return (boolean)((byte)(139007928 ^ var5));
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1112063424) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1782051644 ^ var5)) {
                    int var10000 = 885327692 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 694199363
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (977878850 ^ var5)) {
                        var10000 = 1166922687 ^ var5;
                        throw new IOException();
                    }
                }
            }
        }

        @Override
        protected void drawBackground() {
            int var5 = 1104581844 ^ 2003880501 ^ 26597548;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1180945815) {
                var5 ^= 96757929;
                C390.SlotList var1 = this;
                C390 var2 = var1.this$0;
                var2.drawDefaultBackground();
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1749059807) {
                    var5 = 484945805 ^ var5;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 1887570761) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (398656411 ^ var5)) {
                    int var10000 = 1808952824 ^ var5;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1749059807
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1376895309 ^ var5)) {
                        var10000 = 268525733 ^ var5;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == -1180945815
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (399864115 ^ var5)) {
                            var10000 = 1379753589 ^ var5;
                            throw new IllegalAccessException();
                        }
                    }
                }
            }
        }

        @Override
        protected void drawSlot(int par0, int par1, int par2, int par3, int par4, int par5) {
            int var87;
            label144: {
                label143: {
                    var87 = 99047395 ^ 1981137993 ^ 26597548;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -1824892877) {
                        var87 = 1972208453 ^ var87;
                        C390.SlotList var7 = this;
                        C390 var12 = var7.this$0;
                        C390.SlotList var8 = this;
                        Minecraft var17 = var8.mc;
                        IFontRenderer var18 = var17.fontRendererObj;
                        StringBuilder var9 = new StringBuilder();
                        C28 var31 = C28.getInstance();
                        int var32 = var31.getVersion();
                        C315[] var10 = C315.values();
                        int var11 = par0;
                        C315 var56 = var10[var11];
                        ProtocolVersion var57 = var56.getVersion();
                        int var58 = var57.getVersion();
                        String var55;
                        if (var32 == var58) {
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 1062617624) {
                                break label143;
                            }

                            var87 = 424684180 ^ var87;
                            StringBuilder var33 = new StringBuilder();
                            EnumChatFormatting var59 = EnumChatFormatting.GREEN;
                            String var60 = var59.toString();
                            StringBuilder var34 = var33.append(var60);
                            EnumChatFormatting var61 = EnumChatFormatting.BOLD;
                            StringBuilder var35 = var34.append(var61);
                            var55 = var35.toString();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -170453320) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -170453320) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (943429786 ^ var87));

                                int var90 = 656017159 ^ var87;
                                throw new RuntimeException("double");
                            }

                            var87 = 1027207441 ^ var87;

                            try {
                                if (xrwijzytesdfpioq.yepwdmrfzvverunt(var87) != 80598476) {
                                    throw null;
                                }

                                throw new IOException();
                            } catch (IOException var82) {
                                switch (xrwijzytesdfpioq.duwydbkooqcxqanh(var87)) {
                                    case -1952285311:
                                        var87 = m2622(var87, 1242294248);
                                        break;
                                    case 471375409:
                                        var87 = 1492958110 ^ var87;
                                        break;
                                    default:
                                        throw new RuntimeException("Error in hash");
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -604159293) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -604159293) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != (5946962 ^ var87));

                                    int var10000 = 619656685 ^ var87;
                                    throw new IOException("double");
                                }

                                var87 = m2622(var87, 491050662);
                            }
                        } else {
                            var87 = m2622(var87, 70716150);
                            EnumChatFormatting var54 = EnumChatFormatting.GRAY;
                            var55 = var54.toString();
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 518919592) {
                                break label143;
                            }

                            var87 = 1709620299 ^ var87;
                        }

                        StringBuilder var22 = var9.append(var55);
                        C315[] var36 = C315.values();
                        int var62 = par0;
                        C315 var37 = var36[var62];
                        ProtocolVersion var38 = var37.getVersion();
                        int var39 = var38.getVersion();
                        ProtocolVersion var40 = C315.getProtocolById(var39);
                        String var41 = var40.getName();
                        StringBuilder var23 = var22.append(var41);
                        String var24 = var23.toString();
                        C390.SlotList var42 = this;
                        int var43 = var42.width;
                        byte var63 = (byte)(1715175164 ^ var87);
                        int var44 = var43 / var63;
                        int var64 = par2;
                        byte var73 = (byte)(1715175164 ^ var87);
                        int var65 = var64 + var73;
                        byte var74 = (byte)(-1715175167 ^ var87);
                        var12.drawCenteredString(var18, var24, var44, var65, var74);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 836499443) {
                            break label144;
                        }

                        var87 ^= 816922999;
                        GlStateManager.pushMatrix();
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1269695414) {
                            break label144;
                        }

                        var87 = 487653523 ^ var87;
                        double var13 = 0.5;
                        double var25 = 0.5;
                        double var66 = 0.5;
                        GlStateManager.scale(var13, var25, var66);
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 1557788882) {
                            var87 = 1925299931 ^ var87;
                            C390.SlotList var15 = this;
                            C390 var16 = var15.this$0;
                            C390.SlotList var19 = this;
                            Minecraft var20 = var19.mc;
                            IFontRenderer var21 = var20.fontRendererObj;
                            StringBuilder var27 = new StringBuilder();
                            String var45 = jnazflcxpv(m2620(), var87);
                            StringBuilder var28 = var27.append(var45);
                            C315[] var46 = C315.values();
                            int var68 = par0;
                            C315 var47 = var46[var68];
                            ProtocolVersion var48 = var47.getVersion();
                            int var49 = var48.getVersion();
                            ProtocolVersion var50 = C315.getProtocolById(var49);
                            int var51 = var50.getVersion();
                            StringBuilder var29 = var28.append(var51);
                            String var30 = var29.toString();
                            C390.SlotList var52 = this;
                            int var53 = var52.width;
                            int var69 = par2;
                            byte var75 = (byte)(962232771 ^ var87);
                            int var70 = var69 + var75;
                            byte var76 = (byte)(962232771 ^ var87);
                            int var71 = var70 * var76;
                            byte var77 = (byte)(962232789 ^ var87);
                            int var72 = var71 + var77;
                            byte var78 = (byte)(-962232770 ^ var87);
                            var16.drawCenteredString(var21, var30, var53, var72, var78);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -892072439) {
                                var87 ^= 670322625;
                                GlStateManager.popMatrix();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -176787456) {
                                    var87 = 1584550699 ^ var87;
                                    return;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -176787456) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (490976701 ^ var87)) {
                                    int var93 = 1878056974 ^ var87;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -892072439
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (224736112 ^ var87)) {
                                        var93 = 1670243798 ^ var87;
                                        throw new RuntimeException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != -1824892877) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1474637835 ^ var87)) {
                            int var91 = 125364240 ^ var87;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 1557788882
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1068586068 ^ var87)) {
                                var91 = 1074192497 ^ var87;
                                throw new IllegalAccessException("double");
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 1062617624) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (1638385945 ^ var87)) {
                        int var98 = 1343107784 ^ var87;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 518919592
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (848317735 ^ var87)) {
                            var98 = 1587117572 ^ var87;
                            throw new RuntimeException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) != 115665242) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (579830371 ^ var87)) {
                    int var95 = 895435551 ^ var87;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == -1269695414
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (920141920 ^ var87)) {
                        var95 = 1257378763 ^ var87;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == 836499443
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var87) == (101782644 ^ var87)) {
                            var95 = 1729603858 ^ var87;
                            throw new IOException();
                        }
                    }
                }
            }
        }

        static {
            f2527[0] = " ⠁⡼⠋⠀⣆⠀⠀⣰⣿⣫⣾⢿⣿⣿⠍⢠⠠⠀⠀⢀⠰⢾⣺⣻⣿⣿⣿⣷⡀⠀";
            f2527[1] = "⣥⠀⠀⠀⠁⠀⠠⢻⢬⠁⣠⣾⠛⠁⠀⠀⠀⠀⠀⠀⠀⠐⠱⠏⡉⠙⣿⣿⡇⠀";
            f2527[2] = "⢳⠀⢰⡖⠀⠀⠈⠀⣺⢰⣿⢻⣾⣶⣿⣿⣶⣶⣤⣤⣴⣾⣿⣷⣼⡆⢸⣿⣧⠀";
            f2527[3] = "⠈⠀⠜⠈⣀⣔⣦⢨⣿⣿⣿⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣅⣼⠛⢹⠀";
            f2527[4] = "⠀⠀⠀⠀⢋⡿⡿⣯⣭⡟⣟⣿⣿⣽⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡘⠀";
            f2527[5] = "⡀⠐⠀⠀⠀⣿⣯⡿⣿⣿⣿⣯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣉⢽⣿⡆⠀⠀";
            f2527[6] = "⢳⠀⠄⠀⢀⣿⣿⣿⣿⣿⣿⣿⠙⠉⠉⠉⠛⣻⢛⣿⠛⠃⠀⠐⠛⠻⣿⡇⠀⠀";
            f2527[7] = "⣾⠄⠀⠀⢸⣿⣿⡿⠟⠛⠁⢀⠀⢀⡄⣀⣠⣾⣿⣿⡠⣴⣎⣀⣠⣠⣿⡇⠀⠀";
            f2527[8] = "⣧⠀⣴⣄⣽⣿⣿⣿⣶⣶⣖⣶⣬⣾⣿⣾⣿⣿⣿⣿⣽⣿⣿⣿⣿⣿⣿⡇⠀⠀";
            f2527[9] = "⣿⣶⣈⡯⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⣹⢧⣿⣿⣿⣄⠙⢿⣿⣿⣿⠇⠀⠀";
            f2527[10] = "⠹⣿⣿⣧⢌⢽⣻⢿⣯⣿⣿⣿⣿⠟⣠⡘⠿⠟⠛⠛⠟⠛⣧⡈⠻⣾⣿⠀⠀⠀";
            f2527[11] = "⠀⠈⠉⣷⡿⣽⠶⡾⢿⣿⣿⣿⢃⣤⣿⣷⣤⣤⣄⣄⣠⣼⡿⢷⢀⣿⡏⠀⠀⠀";
            f2527[12] = "⠀⠀⢀⣿⣷⠌⣈⣏⣝⠽⡿⣷⣾⣏⣀⣉⣉⣀⣀⣀⣠⣠⣄⡸⣾⣿⠃⠀⠀⠀";
            f2527[13] = "⠀⣰⡿⣿⣧⡐⠄⠱⣿⣺⣽⢟⣿⣿⢿⣿⣍⠉⢀⣀⣐⣼⣯⡗⠟⡏⠀⠀⠀⠀";
            f2527[14] = "⣰⣿⠀⣿⣿⣴⡀⠂⠘⢹⣭⡂⡚⠿⢿⣿⣿⣿⡿⢿⢿⡿⠿⢁⣴⣿⣷⣶⣦⣤";
            int var3 = new Random(3641422013339362050L).nextInt();
            f2524 = 167735155 ^ var3;
        }

        public static String jnazflcxpv(byte[] par0, int par1) {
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
            String var29 = f2526;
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

        private static byte[] m2620() {
            return new byte[]{0, 0, 0, 5, 0, 0, 0, 0};
        }

        private static byte[] m2621() {
            return new byte[]{57, 102, 50, 100, 51, 124, 55, 12, 57, 25};
        }

        private static int m2622(int par0, int par1) {
            return par1 ^ par0;
        }
    }
}
