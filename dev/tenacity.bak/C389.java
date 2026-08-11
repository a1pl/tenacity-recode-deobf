package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public interface C389 {
    Minecraft mc;
    IFontRenderer fr;
    Tessellator tessellator;
    WorldRenderer worldrenderer;
    C150.FontType tenacityFont;
    C150.FontType iconFont;
    C150.FontType neverloseFont;
    C150.FontType tahomaFont;
    C150.FontType rubikFont;
    C215 tenacityFont12;
    C215 tenacityFont14;
    C215 tenacityFont16;
    C215 tenacityFont18;
    C215 tenacityFont20;
    C215 tenacityFont22;
    C215 tenacityFont24;
    C215 tenacityFont26;
    C215 tenacityFont28;
    C215 tenacityFont32;
    C215 tenacityFont40;
    C215 tenacityFont80;
    C215 tenacityBoldFont14;
    C215 tenacityBoldFont16;
    C215 tenacityBoldFont18;
    C215 tenacityBoldFont20;
    C215 tenacityBoldFont22;
    C215 tenacityBoldFont24;
    C215 tenacityBoldFont26;
    C215 tenacityBoldFont28;
    C215 tenacityBoldFont32;
    C215 tenacityBoldFont40;
    C215 tenacityBoldFont80;
    C215 iconFont16;
    C215 iconFont20;
    C215 iconFont26;
    C215 iconFont35;
    C215 iconFont40;

    static void setMotion(double par0) {
        int var19 = 1834931696 ^ 1459343098 ^ 956512464;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 355540688) {
            var19 = 1264289415 ^ var19;
            Minecraft var2 = mc;
            EntityPlayerSP var5 = var2.thePlayer;
            double var8 = var5.motionX;
            double var3 = par0;
            double var10 = var8 * var3;
            var5.motionX = var10;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 1340943082) {
                var19 ^= 143562973;
                Minecraft var6 = mc;
                EntityPlayerSP var7 = var6.thePlayer;
                double var12 = var7.motionZ;
                double var16 = par0;
                double var14 = var12 * var16;
                var7.motionZ = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 194636802) {
                    var19 = 1591296230 ^ var19;
                    return;
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 1340943082) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (983201144 ^ var19)) {
                    int var22 = 612489524 ^ var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == 194636802
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (480843326 ^ var19)) {
                        var22 = 301353546 ^ var19;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == -44831952
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) == (1251978851 ^ var19)) {
                            var22 = 1375764672 ^ var19;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != 355540688) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var19) != (1724279640 ^ var19));

            int var10000 = 362147631 ^ var19;
            throw new IOException("double");
        }
    }

    static {
        int var86 = 318152325 ^ 1599627781 ^ Integer.parseInt("725746038");
        var86 = 1232321913 ^ var86;
        Minecraft var0 = Minecraft.getMinecraft();
        mc = var0;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 2096759929) {
            label408: {
                label365: {
                    label364: {
                        label363: {
                            label362: {
                                label361: {
                                    label360: {
                                        label359: {
                                            label358: {
                                                var86 = 281461614 ^ var86;
                                                Minecraft var2 = mc;
                                                IFontRenderer var3 = var2.fontRendererObj;
                                                fr = var3;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -87286007) {
                                                    var86 = 1064099481 ^ var86;
                                                    Tessellator var4 = Tessellator.getInstance();
                                                    tessellator = var4;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 27978688) {
                                                        break label358;
                                                    }

                                                    var86 = 1337200404 ^ var86;
                                                    Tessellator var5 = tessellator;
                                                    WorldRenderer var6 = var5.getWorldRenderer();
                                                    worldrenderer = var6;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 2081067874) {
                                                        break label359;
                                                    }

                                                    var86 = 178048326 ^ var86;
                                                    C150.FontType var7 = C150.FontType.TENACITY;
                                                    tenacityFont = var7;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 686618962) {
                                                        break label360;
                                                    }

                                                    var86 = 1719638468 ^ var86;
                                                    C150.FontType var8 = C150.FontType.ICON;
                                                    iconFont = var8;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 454047601) {
                                                        do {
                                                            while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 454047601
                                                            ) {
                                                            }
                                                        } while (
                                                            xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                != (795834420 ^ var86)
                                                        );

                                                        int var134 = 457699554 ^ var86;
                                                        throw new IllegalAccessException("double");
                                                    }

                                                    var86 = 1690454813 ^ var86;
                                                    C150.FontType var9 = C150.FontType.NEVERLOSE;
                                                    neverloseFont = var9;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1023569818) {
                                                        break label361;
                                                    }

                                                    var86 = 946971302 ^ var86;
                                                    C150.FontType var10 = C150.FontType.TAHOMA;
                                                    tahomaFont = var10;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -24151381) {
                                                        break label362;
                                                    }

                                                    var86 = 1710440076 ^ var86;
                                                    C150.FontType var11 = C150.FontType.RUBIK;
                                                    rubikFont = var11;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -787050808) {
                                                        var86 = 1631900516 ^ var86;
                                                        C150.FontType var12 = tenacityFont;
                                                        byte var1 = (byte)(2070282929 ^ var86);
                                                        C215 var13 = var12.size(var1);
                                                        tenacityFont12 = var13;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -617605653) {
                                                            break label363;
                                                        }

                                                        var86 = 1544429937 ^ var86;
                                                        C150.FontType var14 = tenacityFont;
                                                        byte var68 = (byte)(661136322 ^ var86);
                                                        C215 var15 = var14.size(var68);
                                                        tenacityFont14 = var15;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 994123361) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != 994123361
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1273190548 ^ var86)
                                                            );

                                                            int var126 = 933070262 ^ var86;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var86 = 1276291484 ^ var86;
                                                        C150.FontType var16 = tenacityFont;
                                                        byte var69 = (byte)(1803192896 ^ var86);
                                                        C215 var17 = var16.size(var69);
                                                        tenacityFont16 = var17;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1540641411) {
                                                            break label360;
                                                        }

                                                        var86 = 1632705726 ^ var86;
                                                        C150.FontType var18 = tenacityFont;
                                                        byte var70 = (byte)(170628860 ^ var86);
                                                        C215 var19 = var18.size(var70);
                                                        tenacityFont18 = var19;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1365030768) {
                                                            break label364;
                                                        }

                                                        var86 = 1798026620 ^ var86;
                                                        C150.FontType var20 = tenacityFont;
                                                        byte var71 = (byte)(1627399046 ^ var86);
                                                        C215 var21 = var20.size(var71);
                                                        tenacityFont20 = var21;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 134290579) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != 134290579
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (814908178 ^ var86)
                                                            );

                                                            int var120 = 1144578251 ^ var86;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var86 = 1606645931 ^ var86;
                                                        C150.FontType var22 = tenacityFont;
                                                        byte var72 = (byte)(1052990255 ^ var86);
                                                        C215 var23 = var22.size(var72);
                                                        tenacityFont22 = var23;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -166012471) {
                                                            break label360;
                                                        }

                                                        var86 = 559750173 ^ var86;
                                                        C150.FontType var24 = tenacityFont;
                                                        byte var73 = (byte)(530466620 ^ var86);
                                                        C215 var25 = var24.size(var73);
                                                        tenacityFont24 = var25;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -51234528) {
                                                            break label363;
                                                        }

                                                        var86 = 198080709 ^ var86;
                                                        C150.FontType var26 = tenacityFont;
                                                        byte var74 = (byte)(340803579 ^ var86);
                                                        C215 var27 = var26.size(var74);
                                                        tenacityFont26 = var27;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1568538872) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != -1568538872
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1642471960 ^ var86)
                                                            );

                                                            int var119 = 2121106113 ^ var86;
                                                            throw new IOException("double");
                                                        }

                                                        var86 = 191079063 ^ var86;
                                                        C150.FontType var28 = tenacityFont;
                                                        byte var75 = (byte)(523476330 ^ var86);
                                                        C215 var29 = var28.size(var75);
                                                        tenacityFont28 = var29;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -107156560) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != -107156560
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1101760264 ^ var86)
                                                            );

                                                            int var118 = 852761584 ^ var86;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var86 = 803393285 ^ var86;
                                                        C150.FontType var30 = tenacityFont;
                                                        byte var76 = (byte)(819024467 ^ var86);
                                                        C215 var31 = var30.size(var76);
                                                        tenacityFont32 = var31;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -2037738599) {
                                                            break label365;
                                                        }

                                                        var86 = 1957633289 ^ var86;
                                                        C150.FontType var32 = tenacityFont;
                                                        byte var77 = (byte)(1149128530 ^ var86);
                                                        C215 var33 = var32.size(var77);
                                                        tenacityFont40 = var33;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 603093970) {
                                                            break label408;
                                                        }

                                                        var86 ^= 1664406789;
                                                        C150.FontType var34 = tenacityFont;
                                                        byte var78 = (byte)(659200559 ^ var86);
                                                        C215 var35 = var34.size(var78);
                                                        tenacityFont80 = var35;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 978637817) {
                                                            break label408;
                                                        }

                                                        var86 = 598732087 ^ var86;
                                                        C215 var36 = tenacityFont14;
                                                        C215 var37 = var36.getBoldFont();
                                                        tenacityBoldFont14 = var37;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 657177152) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != 657177152
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1284114946 ^ var86)
                                                            );

                                                            int var111 = 678350695 ^ var86;
                                                            throw new IllegalAccessException("double");
                                                        }

                                                        var86 = 52520861 ^ var86;
                                                        C215 var38 = tenacityFont16;
                                                        C215 var39 = var38.getBoldFont();
                                                        tenacityBoldFont16 = var39;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1042319016) {
                                                            break label359;
                                                        }

                                                        var86 = 1343608475 ^ var86;
                                                        C215 var40 = tenacityFont18;
                                                        C215 var41 = var40.getBoldFont();
                                                        tenacityBoldFont18 = var41;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1097977230) {
                                                            break label362;
                                                        }

                                                        var86 = 1651342879 ^ var86;
                                                        C215 var42 = tenacityFont20;
                                                        C215 var43 = var42.getBoldFont();
                                                        tenacityBoldFont20 = var43;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1377451383) {
                                                            break label364;
                                                        }

                                                        var86 = 1816021160 ^ var86;
                                                        C215 var44 = tenacityFont22;
                                                        C215 var45 = var44.getBoldFont();
                                                        tenacityBoldFont22 = var45;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -870873142) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != -870873142
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1153974938 ^ var86)
                                                            );

                                                            int var110 = 2142602388 ^ var86;
                                                            throw new RuntimeException("double");
                                                        }

                                                        var86 = 146100653 ^ var86;
                                                        C215 var46 = tenacityFont24;
                                                        C215 var47 = var46.getBoldFont();
                                                        tenacityBoldFont24 = var47;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1984099678) {
                                                            break label364;
                                                        }

                                                        var86 = 1541808980 ^ var86;
                                                        C215 var48 = tenacityFont26;
                                                        C215 var49 = var48.getBoldFont();
                                                        tenacityBoldFont26 = var49;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1452019712) {
                                                            break label408;
                                                        }

                                                        var86 = 1353051473 ^ var86;
                                                        C215 var50 = tenacityFont28;
                                                        C215 var51 = var50.getBoldFont();
                                                        tenacityBoldFont28 = var51;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -744260982) {
                                                            break label359;
                                                        }

                                                        var86 = 982518028 ^ var86;
                                                        C215 var52 = tenacityFont32;
                                                        C215 var53 = var52.getBoldFont();
                                                        tenacityBoldFont32 = var53;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 119747307) {
                                                            break label365;
                                                        }

                                                        var86 = 210554586 ^ var86;
                                                        C215 var54 = tenacityFont40;
                                                        C215 var55 = var54.getBoldFont();
                                                        tenacityBoldFont40 = var55;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1665483835) {
                                                            break label364;
                                                        }

                                                        var86 = 123719517 ^ var86;
                                                        C215 var56 = tenacityFont80;
                                                        C215 var57 = var56.getBoldFont();
                                                        tenacityBoldFont80 = var57;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1505443539) {
                                                            do {
                                                                while (
                                                                    xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                        != 1505443539
                                                                ) {
                                                                }
                                                            } while (
                                                                xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                    != (1855936546 ^ var86)
                                                            );

                                                            int var109 = 1558316643 ^ var86;
                                                            throw new IOException("double");
                                                        }

                                                        var86 = 270142173 ^ var86;
                                                        C150.FontType var58 = iconFont;
                                                        byte var79 = (byte)(2066574615 ^ var86);
                                                        C215 var59 = var58.size(var79);
                                                        iconFont16 = var59;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -647272389) {
                                                            break label364;
                                                        }

                                                        var86 = 1175346216 ^ var86;
                                                        C150.FontType var60 = iconFont;
                                                        byte var80 = (byte)(1025716539 ^ var86);
                                                        C215 var61 = var60.size(var80);
                                                        iconFont20 = var61;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -384202375) {
                                                            break label361;
                                                        }

                                                        var86 = 1888162560 ^ var86;
                                                        C150.FontType var62 = iconFont;
                                                        byte var81 = (byte)(1302864437 ^ var86);
                                                        C215 var63 = var62.size(var81);
                                                        iconFont26 = var63;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1832980858) {
                                                            break label363;
                                                        }

                                                        var86 = 873038303 ^ var86;
                                                        C150.FontType var64 = iconFont;
                                                        byte var82 = (byte)(2040636371 ^ var86);
                                                        C215 var65 = var64.size(var82);
                                                        iconFont35 = var65;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -854777981) {
                                                            var86 = 2000461474 ^ var86;
                                                            C150.FontType var66 = iconFont;
                                                            byte var83 = (byte)(245185914 ^ var86);
                                                            C215 var67 = var66.size(var83);
                                                            iconFont40 = var67;
                                                            return;
                                                        }
                                                        break label358;
                                                    }
                                                }

                                                while (true) {
                                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -787050808) {
                                                    }

                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                        == (1330683724 ^ var86)) {
                                                        int var107 = 968023876 ^ var86;
                                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -87286007
                                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                                == (1091965518 ^ var86)) {
                                                            var107 = 44672309 ^ var86;
                                                            throw new IllegalAccessException("double");
                                                        }
                                                    }
                                                }
                                            }

                                            while (true) {
                                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -854777981) {
                                                }

                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1534414938 ^ var86)) {
                                                    int var141 = 995565284 ^ var86;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 27978688
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                            == (1319588526 ^ var86)) {
                                                        var141 = 733220658 ^ var86;
                                                        throw new IllegalAccessException("double");
                                                    }
                                                }
                                            }
                                        }

                                        while (true) {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 2081067874) {
                                            }

                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (197977671 ^ var86)) {
                                                int var138 = 951640827 ^ var86;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -744260982
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1947747418 ^ var86)
                                                    )
                                                 {
                                                    var138 = 291509346 ^ var86;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 1042319016
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86)
                                                            == (1556492970 ^ var86)) {
                                                        var138 = 1821039229 ^ var86;
                                                        throw new RuntimeException("double");
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    while (true) {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1540641411) {
                                        }

                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (180595053 ^ var86)) {
                                            int var135 = 1080623932 ^ var86;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 686618962
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1590245546 ^ var86)) {
                                                var135 = 1109860489 ^ var86;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -166012471
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (694927645 ^ var86)) {
                                                    var135 = 1544619283 ^ var86;
                                                    throw new IllegalAccessException("double");
                                                }
                                            }
                                        }
                                    }
                                }

                                while (true) {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -384202375) {
                                    }

                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (198186457 ^ var86)) {
                                        int var132 = 216789992 ^ var86;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 1023569818
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1416283248 ^ var86)) {
                                            var132 = 584084631 ^ var86;
                                            throw new IOException("double");
                                        }
                                    }
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1097977230) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (49859760 ^ var86)) {
                                    int var130 = 378719507 ^ var86;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -24151381
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (209750275 ^ var86)) {
                                        var130 = 2040460129 ^ var86;
                                        throw new IOException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1832980858) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (679203319 ^ var86)) {
                                int var127 = 1792805381 ^ var86;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -51234528
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (2128141571 ^ var86)) {
                                    var127 = 1732036895 ^ var86;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -617605653
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (2009834124 ^ var86)) {
                                        var127 = 1666130484 ^ var86;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -1984099678) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1722560984 ^ var86)) {
                            int var121 = 500467251 ^ var86;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -647272389
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (985627199 ^ var86)) {
                                var121 = 1173172673 ^ var86;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 1365030768
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (2120439307 ^ var86)) {
                                    var121 = 2009673390 ^ var86;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == -1377451383
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (2019216707 ^ var86)) {
                                        var121 = 1459999277 ^ var86;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 1665483835
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (106191631 ^ var86)) {
                                            var121 = 1482486241 ^ var86;
                                            throw new IllegalAccessException("double");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != -2037738599) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (83963660 ^ var86)) {
                        int var116 = 683641021 ^ var86;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 119747307
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1109599933 ^ var86)) {
                            var116 = 1309835738 ^ var86;
                            throw new IllegalAccessException("double");
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 1961486992) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (1564358322 ^ var86)) {
                    int var112 = 988253128 ^ var86;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 603093970
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (823022752 ^ var86)) {
                        var112 = 639796789 ^ var86;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 1452019712
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (631195133 ^ var86)) {
                            var112 = 90317513 ^ var86;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == 978637817
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) == (237820377 ^ var86)) {
                                var112 = 1726082968 ^ var86;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != 2096759929) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var86) != (2128788835 ^ var86));

            int var10000 = 1327022591 ^ var86;
            throw new RuntimeException("double");
        }
    }

    static String hrjjdugiat(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m2426() {
        return new byte[]{
            45,
            69,
            20,
            34,
            81,
            28,
            33,
            23,
            73,
            90,
            108,
            104,
            117,
            30,
            41,
            11,
            45,
            126,
            84,
            74,
            36,
            106,
            125,
            112,
            19,
            43,
            49,
            30,
            9,
            46,
            23,
            91,
            112,
            16,
            68,
            95,
            43,
            30,
            1,
            35,
            81,
            42,
            98,
            5,
            28,
            87,
            10
        };
    }
}
