package dev.tenacity;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C142 extends GuiButton {
    private float f845;
    private final C315[] f846;
    private float f847;
    public boolean dragging;
    private static int f848;
    private transient int f849;
    private static byte[] f850 = m721();
    private static String[] f851 = new String[13];

    public C142(int par0, int par1, int par2, int par3, int par4) {
        super(par0, par1, par2, Math.max(var10, var11), par4, "");
        int var55 = 2018266979 ^ 119821952;
        
        int var7 = par0;
        int var8 = par1;
        int var9 = par2;
        int var10 = par3;
        byte var11 = 110;
        int var50 = Math.max(var10, var11);
        int var52 = par4;
        String var12 = "";
        

        while (true) {
            switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var55)) {
                case 114937167:
                    var55 = 984866612 ^ var55;
                case 960376681:
                    var55 = 156541925 ^ 258630711 ^ Integer.parseInt("1139081477");
                    this.f849 = 1321177475 ^ f848;
                    var55 = 1882884687 ^ var55;
                    var55 = 669187700 ^ var55;
                    C142 var13 = this;
                    C315[] var20 = C315.values();
                    int var21 = var20.length;
                    C315[] var33 = C315.values();
                    List var34 = Arrays.asList(var33);
                    byte var43 = 47;
                    C315 var44 = C315.getProtocolCollectionById(var43);
                    int var35 = var34.indexOf(var44);
                    int var22 = var21 - var35;
                    float var23 = var22;
                    C315[] var36 = C315.values();
                    int var37 = var36.length;
                    float var38 = var37;
                    float var24 = var23 / var38;
                    var13.f845 = var24;
                    var55 = 2107725281 ^ var55;
                    C142 var14 = this;
                    C315[] var25 = C315.values();
                    var14.f846 = var25;
                    var55 = 263330558 ^ var55;
                    C142 var15 = this;
                    C315[] var16 = var15.f846;
                    List var17 = Arrays.asList(var16);
                    Collections.reverse(var17);
                    var55 = 1846143813 ^ var55;
                    C142 var18 = this;
                    C142 var26 = this;
                    float var27 = var26.f845;
                    var18.f847 = var27;
                    var55 = 833550633 ^ var55;
                    C142 var19 = this;
                    C142 var28 = this;
                    C315[] var29 = var28.f846;
                    C142 var39 = this;
                    float var40 = var39.f847;
                    C142 var45 = this;
                    C315[] var46 = var45.f846;
                    int var47 = var46.length;
                    byte var51 = 1;
                    int var48 = var47 - var51;
                    float var49 = var48;
                    float var41 = var40 * var49;
                    int var42 = (int)var41;
                    C315 var30 = var29[var42];
                    ProtocolVersion var31 = var30.getVersion();
                    String var32 = var31.getName();
                    var19.displayString = var32;
                    var55 = 1557348712 ^ var55;
                    return;
                case 293397661:
                    break;
                case 1173023848:
                default:
                    throw new IOException();
            }
        }
    }

    @Override
    public void drawButton(Minecraft par0, int par1, int par2) {
        int var10 = 669717868 ^ 62268660 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 856399457) {
            var10 ^= 160460532;
            C142 var4 = this;
            Minecraft var5 = par0;
            int var6 = par1;
            int var7 = par2;
            var4.drawButton(var5, var6, var7);
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2139679169) {
                var10 = 11688709 ^ var10;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 856399457) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1279207401 ^ var10)) {
                int var10000 = 1353626610 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2048537065
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (554643230 ^ var10)) {
                    var10000 = 1113448568 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2139679169
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (673889863 ^ var10)) {
                        var10000 = 1755044262 ^ var10;
                        throw new IllegalAccessException();
                    }
                }
            }
        }
    }

    @Override
    protected int getHoverState(boolean par0) {
        int var5 = 590744770 ^ 1648087504 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 428669490) {
            var5 = 1617281641 ^ var5;
            return (byte)(592731439 ^ var5);
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) != 428669490) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (527492807 ^ var5)) {
                int var10000 = 1833887728 ^ var5;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == 446884217
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var5) == (1742866621 ^ var5)) {
                    var10000 = 1214577332 ^ var5;
                    throw new RuntimeException();
                }
            }
        }
    }

    @Override
    protected void mouseDragged(Minecraft par0, int par1, int par2) {
        int var112 = 396556170 ^ 497082124 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 1106466448) {
            var112 = 1832649075 ^ var112;
            C142 var4 = this;
            byte var11 = var4.visible;
            if (var11 != (1694657441 ^ var112)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 672357643) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 672357643) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (1998780041 ^ var112));

                    int var132 = 270800326 ^ var112;
                    throw new RuntimeException("double");
                } else {
                    label132: {
                        label131: {
                            var112 = 479426890 ^ var112;
                            C142 var12 = this;
                            byte var13 = var12.dragging;
                            if (var13 != (2039550699 ^ var112)) {
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -863463589) {
                                    break label132;
                                }

                                var112 = 1575197901 ^ var112;
                                C142 var14 = this;
                                int var5 = par1;
                                C142 var6 = this;
                                int var51 = var6.xPosition;
                                byte var7 = (byte)(611487266 ^ var112);
                                int var52 = var51 + var7;
                                int var24 = var5 - var52;
                                float var25 = var24;
                                C142 var53 = this;
                                int var54 = var53.width;
                                byte var80 = (byte)(611487278 ^ var112);
                                int var55 = var54 - var80;
                                float var56 = var55;
                                float var26 = var25 / var56;
                                var14.f847 = var26;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 596930865) {
                                    break label131;
                                }

                                var112 = 316141062 ^ var112;
                                C142 var15 = this;
                                C142 var27 = this;
                                float var28 = var27.f847;
                                float var57 = 0.0F;
                                float var81 = 1.0F;
                                float var29 = MathHelper.clamp_float(var28, var57, var81);
                                var15.f847 = var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1255472895) {
                                    break label132;
                                }

                                var112 = 1425357313 ^ var112;
                                C142 var16 = this;
                                C142 var30 = this;
                                float var31 = var30.f847;
                                var16.f845 = var31;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 310563083) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 310563083) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (1958854116 ^ var112));

                                    int var121 = 2037663935 ^ var112;
                                    throw new RuntimeException("double");
                                }

                                var112 = 2137961451 ^ var112;
                                C142 var17 = this;
                                C142 var32 = this;
                                C315[] var33 = var32.f846;
                                C142 var58 = this;
                                float var59 = var58.f847;
                                C142 var82 = this;
                                C315[] var83 = var82.f846;
                                int var84 = var83.length;
                                byte var8 = (byte)(490662347 ^ var112);
                                int var85 = var84 - var8;
                                float var86 = var85;
                                float var60 = var59 * var86;
                                int var61 = (int)var60;
                                C315 var34 = var33[var61];
                                ProtocolVersion var35 = var34.getVersion();
                                String var36 = var35.getName();
                                var17.displayString = var36;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -369668528) {
                                    break label131;
                                }

                                var112 ^= 249677272;
                                C28 var18 = C28.getInstance();
                                C142 var37 = this;
                                C315[] var38 = var37.f846;
                                C142 var62 = this;
                                float var63 = var62.f847;
                                C142 var87 = this;
                                C315[] var88 = var87.f846;
                                int var89 = var88.length;
                                byte var103 = (byte)(333392915 ^ var112);
                                int var90 = var89 - var103;
                                float var91 = var90;
                                float var64 = var63 * var91;
                                int var65 = (int)var64;
                                C315 var39 = var38[var65];
                                ProtocolVersion var40 = var39.getVersion();
                                int var41 = var40.getVersion();
                                var18.setVersion(var41);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1627823984) {
                                    break label131;
                                }

                                var112 ^= 1192360590;
                            } else {
                                var112 = m722(var112, 761250935);
                            }

                            Minecraft var19 = par0;
                            TextureManager var20 = var19.getTextureManager();
                            ResourceLocation var42 = buttonTextures;
                            var20.bindTexture(var42);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -1502169886) {
                                var112 = 517597845 ^ var112;
                                float var21 = 1.0F;
                                float var43 = 1.0F;
                                float var66 = 1.0F;
                                float var92 = 1.0F;
                                GlStateManager.color(var21, var43, var66, var92);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1354358858) {
                                    do {
                                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1354358858) {
                                        }
                                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (533783945 ^ var112));

                                    int var131 = 1588747137 ^ var112;
                                    throw new IllegalAccessException("double");
                                }

                                var112 = 943809218 ^ var112;
                                C142 var22 = this;
                                C142 var44 = this;
                                int var45 = var44.xPosition;
                                C142 var67 = this;
                                float var68 = var67.f847;
                                C142 var93 = this;
                                int var94 = var93.width;
                                byte var104 = (byte)(1918262979 ^ var112);
                                int var95 = var94 - var104;
                                float var96 = var95;
                                float var69 = var68 * var96;
                                int var70 = (int)var69;
                                int var46 = var45 + var70;
                                C142 var71 = this;
                                int var72 = var71.yPosition;
                                byte var97 = (byte)(1918262987 ^ var112);
                                byte var105 = (byte)(1918262921 ^ var112);
                                byte var9 = (byte)(1918262991 ^ var112);
                                byte var10 = (byte)(1918263007 ^ var112);
                                var22.drawTexturedModalRect(var46, var72, var97, var105, var9, var10);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -1833765285) {
                                    var112 = 186458315 ^ var112;
                                    C142 var23 = this;
                                    C142 var47 = this;
                                    int var48 = var47.xPosition;
                                    C142 var73 = this;
                                    float var74 = var73.f847;
                                    C142 var98 = this;
                                    int var99 = var98.width;
                                    byte var106 = (byte)(2034990600 ^ var112);
                                    int var100 = var99 - var106;
                                    float var101 = var100;
                                    float var75 = var74 * var101;
                                    int var76 = (int)var75;
                                    int var49 = var48 + var76;
                                    byte var77 = (byte)(2034990596 ^ var112);
                                    int var50 = var49 + var77;
                                    C142 var78 = this;
                                    int var79 = var78.yPosition;
                                    short var102 = (short)(2034990788 ^ var112);
                                    byte var107 = (byte)(2034990658 ^ var112);
                                    byte var108 = (byte)(2034990596 ^ var112);
                                    byte var109 = (byte)(2034990612 ^ var112);
                                    var23.drawTexturedModalRect(var50, var79, var102, var107, var108, var109);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -899944445) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -899944445) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (853708750 ^ var112));

                                        int var130 = 1946849009 ^ var112;
                                        throw new RuntimeException("double");
                                    }

                                    var112 = 1767801883 ^ var112;
                                    return;
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1833765285) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1202036656 ^ var112)) {
                                int var125 = 1695255570 ^ var112;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -369668528
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (234395749 ^ var112)) {
                                    var125 = 1370808194 ^ var112;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == 596930865
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (980905373 ^ var112)) {
                                        var125 = 470124475 ^ var112;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -1502169886
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1344840125 ^ var112)) {
                                            var125 = 1677540295 ^ var112;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -1627823984
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (866805101 ^ var112)) {
                                                var125 = 1993771766 ^ var112;
                                                throw new IOException();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != -1255472895) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1203367498 ^ var112)) {
                            int var122 = 1425124154 ^ var112;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -2135961384
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (1784305491 ^ var112)) {
                                var122 = 714796389 ^ var112;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == -863463589
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) == (891596528 ^ var112)) {
                                    var122 = 2125574400 ^ var112;
                                    throw new IllegalAccessException("double");
                                }
                            }
                        }
                    }
                }
            } else {
                var112 = m722(var112, 1964478906);
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != 1106466448) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var112) != (830384351 ^ var112));

            int var10000 = 2116719823 ^ var112;
            throw new IllegalAccessException("double");
        }
    }

    @Override
    public boolean mousePressed(Minecraft par0, int par1, int par2) {
        int var70 = 1494378809 ^ 825319584 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 1358585451) {
            var70 = 441535734 ^ var70;
            C142 var4 = this;
            Minecraft var5 = par0;
            int var6 = par1;
            int var7 = par2;
            byte var9 = var4.mousePressed(var5, var6, var7);
            if (var9 != (1884161851 ^ var70)) {
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -2106574373) {
                    do {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -2106574373) {
                        }
                    } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (50266826 ^ var70));

                    int var81 = 1163961652 ^ var70;
                    throw new IllegalAccessException("double");
                }

                var70 ^= 55003227;
                C142 var10 = this;
                int var18 = par1;
                C142 var38 = this;
                int var39 = var38.xPosition;
                byte var54 = (byte)(1929989988 ^ var70);
                int var40 = var39 + var54;
                int var19 = var18 - var40;
                float var20 = var19;
                C142 var41 = this;
                int var42 = var41.width;
                byte var55 = (byte)(1929989992 ^ var70);
                int var43 = var42 - var55;
                float var44 = var43;
                float var21 = var20 / var44;
                var10.f847 = var21;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1739949309) {
                    var70 ^= 626962824;
                    C142 var11 = this;
                    C142 var22 = this;
                    float var23 = var22.f847;
                    float var45 = 0.0F;
                    float var56 = 1.0F;
                    float var24 = MathHelper.clamp_float(var23, var45, var56);
                    var11.f847 = var24;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1296042174) {
                        var70 ^= 370713673;
                        C142 var12 = this;
                        C142 var25 = this;
                        float var26 = var25.f847;
                        var12.f845 = var26;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 41604362) {
                            var70 = 1425299907 ^ var70;
                            C142 var13 = this;
                            C142 var27 = this;
                            C315[] var28 = var27.f846;
                            C142 var46 = this;
                            float var47 = var46.f847;
                            C142 var57 = this;
                            C315[] var58 = var57.f846;
                            int var59 = var58.length;
                            byte var8 = (byte)(347800419 ^ var70);
                            int var60 = var59 - var8;
                            float var61 = var60;
                            float var48 = var47 * var61;
                            int var49 = (int)var48;
                            C315 var29 = var28[var49];
                            ProtocolVersion var30 = var29.getVersion();
                            String var31 = var30.getName();
                            var13.displayString = var31;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1512563952) {
                                do {
                                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != -1512563952) {
                                    }
                                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (1723001634 ^ var70));

                                int var80 = 1782572481 ^ var70;
                                throw new IOException("double");
                            }

                            var70 = 402150818 ^ var70;
                            C28 var14 = C28.getInstance();
                            C142 var32 = this;
                            C315[] var33 = var32.f846;
                            C142 var50 = this;
                            float var51 = var50.f847;
                            C142 var62 = this;
                            C315[] var63 = var62.f846;
                            int var64 = var63.length;
                            byte var67 = (byte)(54744769 ^ var70);
                            int var65 = var64 - var67;
                            float var66 = var65;
                            float var52 = var51 * var66;
                            int var53 = (int)var52;
                            C315 var34 = var33[var53];
                            ProtocolVersion var35 = var34.getVersion();
                            int var36 = var35.getVersion();
                            var14.setVersion(var36);
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 437958144) {
                                var70 ^= 921939696;
                                C142 var15 = this;
                                byte var37 = (byte)(900790321 ^ var70);
                                var15.dragging = (boolean)var37;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1383612031) {
                                    var70 = 651946994 ^ var70;
                                    return (boolean)((byte)(325784515 ^ var70));
                                }
                            }
                        }
                    }
                }
            } else {
                label91:
                while (true) {
                    switch (xrwijzytesdfpioq.yepwdmrfzvverunt(var70)) {
                        case 160915020:
                            var70 ^= 1053651999;
                            return (boolean)((byte)(1317237540 ^ var70));
                        case 314271368:
                            return (boolean)((byte)(1317237540 ^ var70));
                        case 1478559753:
                        default:
                            break label91;
                        case 2103655846:
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 437958144) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (895663155 ^ var70)) {
                    int var74 = 1686886891 ^ var70;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1739949309
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1652662007 ^ var70)) {
                        var74 = 2040399014 ^ var70;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1688691184
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (40369506 ^ var70)) {
                            var74 = 1335373242 ^ var70;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1383612031
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (1550454536 ^ var70)) {
                                var74 = 1281661044 ^ var70;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == 41604362
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (786914556 ^ var70)) {
                                    var74 = 860801077 ^ var70;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == -1296042174
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) == (436875696 ^ var70)) {
                                        var74 = 898416927 ^ var70;
                                        throw new IllegalAccessException();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != 1358585451) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var70) != (351397376 ^ var70));

            int var10000 = 1265104167 ^ var70;
            throw new IOException("double");
        }
    }

    @Override
    public void mouseReleased(int par0, int par1) {
        int var7 = 1139617189 ^ 793745444 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1962393259) {
            var7 ^= 2000377820;
            C142 var3 = this;
            byte var4 = (byte)(430284809 ^ var7);
            var3.dragging = (boolean)var4;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -852688824) {
                var7 = 1799050901 ^ var7;
                return;
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) != -1795705629) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (2009653119 ^ var7)) {
                int var10000 = 1981426223 ^ var7;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == -852688824
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (1400105260 ^ var7)) {
                    var10000 = 965119100 ^ var7;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == 1962393259
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var7) == (926359860 ^ var7)) {
                        var10000 = 2126434204 ^ var7;
                        throw new IOException();
                    }
                }
            }
        }
    }

    public void setVersion(int par0) {
        int var37 = 1589559520 ^ 871900340 ^ 37503572;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2077569027) {
            var37 = 549298904 ^ var37;
            C142 var2 = this;
            C315[] var3 = C315.values();
            int var9 = var3.length;
            C315[] var4 = C315.values();
            List var20 = Arrays.asList(var4);
            int var5 = par0;
            C315 var29 = C315.getProtocolCollectionById(var5);
            int var21 = var20.indexOf(var29);
            int var10 = var9 - var21;
            float var11 = var10;
            C315[] var22 = C315.values();
            int var23 = var22.length;
            float var24 = var23;
            float var12 = var11 / var24;
            var2.f845 = var12;
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == 2117609154) {
                var37 ^= 1027796433;
                C142 var7 = this;
                C142 var13 = this;
                float var14 = var13.f845;
                var7.f847 = var14;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1808840629) {
                    var37 ^= 1796904573;
                    C142 var8 = this;
                    C142 var15 = this;
                    C315[] var16 = var15.f846;
                    C142 var25 = this;
                    float var26 = var25.f847;
                    C142 var30 = this;
                    C315[] var31 = var30.f846;
                    int var32 = var31.length;
                    byte var6 = (byte)(429883253 ^ var37);
                    int var33 = var32 - var6;
                    float var34 = var33;
                    float var27 = var26 * var34;
                    int var28 = (int)var27;
                    C315 var17 = var16[var28];
                    ProtocolVersion var18 = var17.getVersion();
                    String var19 = var18.getName();
                    var8.displayString = var19;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -855901280) {
                        var37 = 560206330 ^ var37;
                        return;
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 2117609154) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (999504087 ^ var37)) {
                    int var40 = 1396399540 ^ var37;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -1808840629
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1745864019 ^ var37)) {
                        var40 = 717450396 ^ var37;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -941919119
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (1578707766 ^ var37)) {
                            var40 = 290771510 ^ var37;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == -855901280
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) == (2054793113 ^ var37)) {
                                var40 = 915802677 ^ var37;
                                throw new RuntimeException();
                            }
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != 2077569027) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var37) != (508570584 ^ var37));

            int var10000 = 1693519218 ^ var37;
            throw new RuntimeException("double");
        }
    }

    static {
        f851[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f851[1] = "⠀⠀⠀⠀⣠⣶⡾⠏⠉⠙⠳⢦⡀⠀⠀⠀⢠⠞⠉⠙⠲⡀⠀    ";
        f851[2] = "⠀⠀⠀⣴⠿⠏⠀⠀⠀⠀⠀⠀⢳⡀⠀⡏⠀⠀⠀⠀⠀⢷     ";
        f851[3] = "⠀⠀⢠⣟⣋⡀⢀⣀⣀⡀⠀⣀⡀⣧⠀⢸⠀⠀⠀⠀⠀ ⡇    ";
        f851[4] = "⠀⠀⢸⣯⡭⠁⠸⣛⣟⠆⡴⣻⡲⣿⠀⣸⠀⠀OK⠀ ⡇    ";
        f851[5] = "⠀⠀⣟⣿⡭⠀⠀⠀⠀⠀⢱⠀⠀⣿⠀⢹⠀⠀⠀⠀⠀ ⡇    ";
        f851[6] = "⠀⠀⠙⢿⣯⠄⠀⠀⠀⢀⡀⠀⠀⡿⠀⠀⡇⠀⠀⠀⠀⡼     ";
        f851[7] = "⠀⠀⠀⠀⠹⣶⠆⠀⠀⠀⠀⠀⡴⠃⠀⠀⠘⠤⣄⣠⠞⠀     ";
        f851[8] = "⠀⠀⠀⠀⠀⢸⣷⡦⢤⡤⢤⣞⣁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀    ";
        f851[9] = "⠀⠀⢀⣤⣴⣿⣏⠁⠀⠀⠸⣏⢯⣷⣖⣦⡀⠀⠀⠀⠀⠀⠀    ";
        f851[10] = "⢀⣾⣽⣿⣿⣿⣿⠛⢲⣶⣾⢉⡷⣿⣿⠵⣿⠀⠀⠀⠀⠀⠀    ";
        f851[11] = "⣼⣿⠍⠉⣿⡭⠉⠙⢺⣇⣼⡏⠀⠀⠀⣄⢸⠀⠀⠀⠀⠀⠀    ";
        f851[12] = "⣿⣿⣧⣀⣿.........⣀⣰⣏⣘⣆⣀⠀⠀       ";
        int var3 = new Random(-5066133940797649603L).nextInt();
        f848 = -558913693 ^ var3;
    }

    public static String sxacgxhuxo(byte[] par0, int par1) {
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
            byte[] var27 = f850;
            int var31 = var7;
            byte[] var34 = f850;
            int var35 = var34.length;
            int var32 = var31 % var35;
            byte var28 = var27[var32];
            int var22 = var21 ^ var28;
            byte var23 = (byte)var22;
            var13[var17] = var23;
            var7++;
        }
    }

    private static byte[] m721() {
        return new byte[]{91, 27, 43, 113, 2, 118, 112, 86, 118, 62};
    }

    private static int m722(int par0, int par1) {
        return par0 ^ par1;
    }
}
