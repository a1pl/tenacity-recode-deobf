package dev.tenacity;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumChatFormatting;
import thpirxhcgbnlbfjy.xrwijzytesdfpioq;

public class C228 extends GuiScreen {
    private final GuiScreen f1349;
    private static int f1350;
    private transient int f1351;
    private static String[] f1352 = new String[18];

    public C228(GuiScreen par0) {
        super();
        int var7 = 1470280634 ^ 1130996019;
        
        
        var7 = m1145(var7, 1373098664);
        var7 = 3406294 ^ 160402220 ^ Integer.parseInt("1285599963");
        this.f1351 = 460295164 ^ f1350;
        var7 = 393484102 ^ var7;
        var7 = 484537704 ^ var7;
        C228 var4 = this;
        GuiScreen var3 = par0;
        var4.f1349 = var3;
        var7 = 1861655949 ^ var7;
    }

    @Override
    public void initGui() {
        int var22 = 1349673243 ^ 1481320538 ^ 1742844621;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 2127027299) {
            var22 ^= 1435258843;
            C228 var1 = this;
            var1.initGui();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -760896839) {
                var22 = 1446249682 ^ var22;
                C228 var9 = this;
                List var10 = var9.buttonList;
                byte var3 = (byte)(1818275972 ^ var22);
                C228 var4 = this;
                int var12 = var4.width;
                byte var5 = (byte)(1818275975 ^ var22);
                int var13 = var12 / var5;
                byte var15 = (byte)(1818276065 ^ var22);
                int var14 = var13 - var15;
                C228 var16 = this;
                int var17 = var16.height;
                byte var6 = (byte)(1818275996 ^ var22);
                int var18 = var17 - var6;
                short var19 = (short)(1818275917 ^ var22);
                byte var7 = (byte)(1818275985 ^ var22);
                String var8 = pfvrapyvrj(m1127(), m1126(), var22);
                GuiButton var2 = new GuiButton(var3, var14, var18, var19, var7, var8);
                boolean var11 = var10.add(var2);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 1661305899) {
                    var22 = 183969561 ^ var22;
                    return;
                }

                do {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 1661305899) {
                    }
                } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != (1265350203 ^ var22));

                int var27 = 2085632411 ^ var22;
                throw new IOException("double");
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) != 2127027299) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1084665266 ^ var22)) {
                int var10000 = 2085816223 ^ var22;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == -760896839
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1293427055 ^ var22)) {
                    var10000 = 194179109 ^ var22;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == 884784355
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var22) == (1843514243 ^ var22)) {
                        var10000 = 238333818 ^ var22;
                        throw new RuntimeException();
                    }
                }
            }
        }
    }

    @Override
    protected void actionPerformed(GuiButton par0) {
        int var10 = 1976682294 ^ 277757711 ^ 1742844621;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 368203680) {
            var10 ^= 702949161;
            GuiButton var2 = par0;
            int var4 = var2.id;
            byte var3 = (byte)(727215580 ^ var10);
            if (var4 != var3) {
                var10 = m1145(var10, 1589075297);
                return;
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 1522757353) {
                var10 ^= 1145649002;
                Minecraft var5 = mc;
                C228 var6 = this;
                GuiScreen var7 = var6.f1349;
                var5.displayGuiScreen(var7);
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2022364603) {
                    var10 = 452880907 ^ var10;
                    return;
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) != 1522757353) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1786882056 ^ var10)) {
                int var10000 = 1802465004 ^ var10;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == -1350990365
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (1806436211 ^ var10)) {
                    var10000 = 727299223 ^ var10;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 368203680
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (655680319 ^ var10)) {
                        var10000 = 1849307231 ^ var10;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == 2022364603
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var10) == (541438133 ^ var10)) {
                            var10000 = 589663690 ^ var10;
                            throw new IOException();
                        }
                    }
                }
            }
        }
    }

    @Override
    public void handleMouseInput() throws IOException {
        int var4 = 478658747 ^ 1783539778 ^ 1742844621;
        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -1991847520) {
            var4 = 1234767413 ^ var4;
            C228 var1 = this;
            var1.handleMouseInput();
            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -980508662) {
                var4 = 62975783 ^ var4;
            } else {
                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -611722958) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (225713190 ^ var4)) {
                        int var7 = 1452088479 ^ var4;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == -980508662
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) == (1495915408 ^ var4)) {
                            var7 = 1832812171 ^ var4;
                            throw new RuntimeException();
                        }
                    }
                }
            }
        } else {
            do {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != -1991847520) {
                }
            } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var4) != (1618557166 ^ var4));

            int var10000 = 202290208 ^ var4;
            throw new RuntimeException("double");
        }
    }

    @Override
    public void drawScreen(int par0, int par1, float par2) {
        int var319;
        label221: {
            label220: {
                label219: {
                    label218: {
                        label217: {
                            var319 = 2090508621 ^ 1833126384 ^ 1742844621;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -1312631933) {
                                var319 = 1477526738 ^ var319;
                                C228 var4 = this;
                                var4.drawDefaultBackground();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 1900606737) {
                                    break label217;
                                }

                                var319 = 1113916294 ^ var319;
                                GlStateManager.pushMatrix();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 1650518307) {
                                    break label218;
                                }

                                var319 = 191911780 ^ var319;
                                double var18 = 2.0;
                                double var5 = 2.0;
                                double var8 = 2.0;
                                GlStateManager.scale(var18, var5, var8);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 971133443) {
                                    break label219;
                                }

                                var319 = 651249884 ^ var319;
                                StringBuilder var20 = new StringBuilder();
                                EnumChatFormatting var61 = EnumChatFormatting.LIGHT_PURPLE;
                                StringBuilder var21 = var20.append(var61);
                                EnumChatFormatting var62 = EnumChatFormatting.BOLD;
                                StringBuilder var22 = var21.append(var62);
                                String var63 = pfvrapyvrj(m1136(), m1126(), var319);
                                StringBuilder var23 = var22.append(var63);
                                String var24 = var23.toString();
                                String var12 = var24;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 258479330) {
                                    break label218;
                                }

                                var319 = 1566464106 ^ var319;
                                C228 var25 = this;
                                C228 var64 = this;
                                IFontRenderer var65 = var64.fontRendererObj;
                                String var104 = var12;
                                C228 var7 = this;
                                int var116 = var7.width;
                                float var117 = var116;
                                C228 var182 = this;
                                IFontRenderer var183 = var182.fontRendererObj;
                                String var10 = var12;
                                float var184 = var183.getStringWidth(var10);
                                float var247 = 2.0F;
                                float var185 = var184 * var247;
                                float var118 = var117 - var185;
                                float var186 = 4.0F;
                                float var119 = var118 / var186;
                                int var120 = (int)var119;
                                byte var187 = (byte)(481516275 ^ var319);
                                byte var248 = (byte)(-481516279 ^ var319);
                                var25.drawString(var65, var104, var120, var187, var248);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -442837072) {
                                    break label220;
                                }

                                var319 = 517254316 ^ var319;
                                GlStateManager.popMatrix();
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 322941648) {
                                    break label217;
                                }

                                var319 = 96362269 ^ var319;
                                byte var26 = (byte)(131705154 ^ var319);
                                C228 var66 = this;
                                IFontRenderer var67 = var66.fontRendererObj;
                                int var68 = var67.FONT_HEIGHT;
                                int var27 = var26 + var68;
                                byte var69 = (byte)(131705157 ^ var319);
                                int var28 = var27 * var69;
                                byte var70 = (byte)(131705157 ^ var319);
                                int var29 = var28 + var70;
                                int var13 = var29;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 1053641272) {
                                    break label219;
                                }

                                var319 ^= 2044781760;
                                StringBuilder var30 = new StringBuilder();
                                EnumChatFormatting var71 = EnumChatFormatting.GRAY;
                                StringBuilder var31 = var30.append(var71);
                                EnumChatFormatting var72 = EnumChatFormatting.BOLD;
                                StringBuilder var32 = var31.append(var72);
                                String var73 = pfvrapyvrj(m1138(), m1126(), var319);
                                StringBuilder var33 = var32.append(var73);
                                String var34 = var33.toString();
                                String var14 = var34;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -238392261) {
                                    break label219;
                                }

                                var319 = 1235199187 ^ var319;
                                StringBuilder var35 = new StringBuilder();
                                EnumChatFormatting var74 = EnumChatFormatting.GRAY;
                                StringBuilder var36 = var35.append(var74);
                                EnumChatFormatting var75 = EnumChatFormatting.BOLD;
                                StringBuilder var37 = var36.append(var75);
                                String var76 = pfvrapyvrj(m1133(), m1126(), var319);
                                StringBuilder var38 = var37.append(var76);
                                String var39 = var38.toString();
                                String var15 = var39;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -1120449887) {
                                    break label218;
                                }

                                var319 ^= 1904727858;
                                StringBuilder var40 = new StringBuilder();
                                EnumChatFormatting var77 = EnumChatFormatting.GRAY;
                                StringBuilder var41 = var40.append(var77);
                                EnumChatFormatting var78 = EnumChatFormatting.BOLD;
                                StringBuilder var42 = var41.append(var78);
                                String var79 = pfvrapyvrj(m1128(), m1126(), var319);
                                StringBuilder var43 = var42.append(var79);
                                String var44 = var43.toString();
                                String var16 = var44;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 822735666) {
                                    break label218;
                                }

                                var319 = 1342045069 ^ var319;
                                StringBuilder var45 = new StringBuilder();
                                EnumChatFormatting var80 = EnumChatFormatting.GRAY;
                                StringBuilder var46 = var45.append(var80);
                                EnumChatFormatting var81 = EnumChatFormatting.BOLD;
                                StringBuilder var47 = var46.append(var81);
                                String var82 = pfvrapyvrj(m1137(), m1126(), var319);
                                StringBuilder var48 = var47.append(var82);
                                String var49 = var48.toString();
                                String var17 = var49;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 1323708248) {
                                    break label219;
                                }

                                var319 = 696129298 ^ var319;
                                C228 var50 = this;
                                C228 var83 = this;
                                IFontRenderer var84 = var83.fontRendererObj;
                                String var105 = var14;
                                C228 var121 = this;
                                int var122 = var121.width;
                                float var123 = var122;
                                C228 var188 = this;
                                IFontRenderer var189 = var188.fontRendererObj;
                                String var249 = var14;
                                float var190 = var189.getStringWidth(var249);
                                float var124 = var123 - var190;
                                float var191 = 2.0F;
                                float var125 = var124 / var191;
                                int var126 = (int)var125;
                                int var192 = var13;
                                byte var250 = (byte)(-547541754 ^ var319);
                                var50.drawString(var84, var105, var126, var192, var250);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 85366729) {
                                    break label218;
                                }

                                var319 ^= 802468176;
                                C228 var51 = this;
                                C228 var85 = this;
                                IFontRenderer var86 = var85.fontRendererObj;
                                String var106 = pfvrapyvrj(m1131(), m1126(), var319);
                                C228 var127 = this;
                                int var128 = var127.width;
                                float var129 = var128;
                                C228 var193 = this;
                                IFontRenderer var194 = var193.fontRendererObj;
                                String var251 = pfvrapyvrj(m1132(), m1126(), var319);
                                float var195 = var194.getStringWidth(var251);
                                float var130 = var129 - var195;
                                float var196 = 2.0F;
                                float var131 = var130 / var196;
                                int var132 = (int)var131;
                                int var197 = var13;
                                C228 var252 = this;
                                IFontRenderer var253 = var252.fontRendererObj;
                                int var254 = var253.FONT_HEIGHT;
                                int var198 = var197 + var254;
                                byte var255 = (byte)(-259417002 ^ var319);
                                var51.drawString(var86, var106, var132, var198, var255);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 2075336008) {
                                    break label218;
                                }

                                var319 = 861790168 ^ var319;
                                C228 var52 = this;
                                C228 var87 = this;
                                IFontRenderer var88 = var87.fontRendererObj;
                                String var107 = pfvrapyvrj(m1134(), m1126(), var319);
                                C228 var133 = this;
                                int var134 = var133.width;
                                float var135 = var134;
                                C228 var199 = this;
                                IFontRenderer var200 = var199.fontRendererObj;
                                String var256 = pfvrapyvrj(m1135(), m1126(), var319);
                                float var201 = var200.getStringWidth(var256);
                                float var136 = var135 - var201;
                                float var202 = 2.0F;
                                float var137 = var136 / var202;
                                int var138 = (int)var137;
                                int var203 = var13;
                                C228 var257 = this;
                                IFontRenderer var258 = var257.fontRendererObj;
                                int var259 = var258.FONT_HEIGHT;
                                byte var11 = (byte)(1009499251 ^ var319);
                                int var260 = var259 * var11;
                                int var204 = var203 + var260;
                                byte var261 = (byte)(-1009499250 ^ var319);
                                var52.drawString(var88, var107, var138, var204, var261);
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -513940599) {
                                    var319 = 1065818373 ^ var319;
                                    C228 var53 = this;
                                    C228 var89 = this;
                                    IFontRenderer var90 = var89.fontRendererObj;
                                    String var108 = pfvrapyvrj(m1139(), m1126(), var319);
                                    C228 var139 = this;
                                    int var140 = var139.width;
                                    float var141 = var140;
                                    C228 var205 = this;
                                    IFontRenderer var206 = var205.fontRendererObj;
                                    String var262 = pfvrapyvrj(m1140(), m1126(), var319);
                                    float var207 = var206.getStringWidth(var262);
                                    float var142 = var141 - var207;
                                    float var208 = 2.0F;
                                    float var143 = var142 / var208;
                                    int var144 = (int)var143;
                                    int var209 = var13;
                                    C228 var263 = this;
                                    IFontRenderer var264 = var263.fontRendererObj;
                                    int var265 = var264.FONT_HEIGHT;
                                    byte var304 = (byte)(61646199 ^ var319);
                                    int var266 = var265 * var304;
                                    int var210 = var209 + var266;
                                    byte var267 = (byte)(-61646197 ^ var319);
                                    var53.drawString(var90, var108, var144, var210, var267);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 493169568) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 493169568) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != (1082443832 ^ var319));

                                        int var329 = 78144266 ^ var319;
                                        throw new IOException("double");
                                    }

                                    var319 = 2058412851 ^ var319;
                                    C228 var54 = this;
                                    C228 var91 = this;
                                    IFontRenderer var92 = var91.fontRendererObj;
                                    String var109 = var15;
                                    C228 var145 = this;
                                    int var146 = var145.width;
                                    float var147 = var146;
                                    C228 var211 = this;
                                    IFontRenderer var212 = var211.fontRendererObj;
                                    String var268 = var15;
                                    float var213 = var212.getStringWidth(var268);
                                    float var148 = var147 - var213;
                                    float var214 = 2.0F;
                                    float var149 = var148 / var214;
                                    int var150 = (int)var149;
                                    int var215 = var13;
                                    C228 var269 = this;
                                    IFontRenderer var270 = var269.fontRendererObj;
                                    int var271 = var270.FONT_HEIGHT;
                                    byte var305 = (byte)(2031896130 ^ var319);
                                    int var272 = var271 * var305;
                                    int var216 = var215 + var272;
                                    byte var273 = (byte)(-2031896136 ^ var319);
                                    var54.drawString(var92, var109, var150, var216, var273);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -924700101) {
                                        break label221;
                                    }

                                    var319 ^= 1292701468;
                                    C228 var55 = this;
                                    C228 var93 = this;
                                    IFontRenderer var94 = var93.fontRendererObj;
                                    String var110 = pfvrapyvrj(m1143(), m1126(), var319);
                                    C228 var151 = this;
                                    int var152 = var151.width;
                                    float var153 = var152;
                                    C228 var217 = this;
                                    IFontRenderer var218 = var217.fontRendererObj;
                                    String var274 = pfvrapyvrj(m1144(), m1126(), var319);
                                    float var219 = var218.getStringWidth(var274);
                                    float var154 = var153 - var219;
                                    float var220 = 2.0F;
                                    float var155 = var154 / var220;
                                    int var156 = (int)var155;
                                    int var221 = var13;
                                    C228 var275 = this;
                                    IFontRenderer var276 = var275.fontRendererObj;
                                    int var277 = var276.FONT_HEIGHT;
                                    byte var306 = (byte)(873548125 ^ var319);
                                    int var278 = var277 * var306;
                                    int var222 = var221 + var278;
                                    byte var279 = (byte)(-873548124 ^ var319);
                                    var55.drawString(var94, var110, var156, var222, var279);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -1601549607) {
                                        break label221;
                                    }

                                    var319 = 1268842962 ^ var319;
                                    C228 var56 = this;
                                    C228 var95 = this;
                                    IFontRenderer var96 = var95.fontRendererObj;
                                    String var111 = var16;
                                    C228 var157 = this;
                                    int var158 = var157.width;
                                    float var159 = var158;
                                    C228 var223 = this;
                                    IFontRenderer var224 = var223.fontRendererObj;
                                    String var280 = var16;
                                    float var225 = var224.getStringWidth(var280);
                                    float var160 = var159 - var225;
                                    float var226 = 2.0F;
                                    float var161 = var160 / var226;
                                    int var162 = (int)var161;
                                    int var227 = var13;
                                    C228 var281 = this;
                                    IFontRenderer var282 = var281.fontRendererObj;
                                    int var283 = var282.FONT_HEIGHT;
                                    byte var307 = (byte)(2142259329 ^ var319);
                                    int var284 = var283 * var307;
                                    int var228 = var227 + var284;
                                    byte var285 = (byte)(-2142259338 ^ var319);
                                    var56.drawString(var96, var111, var162, var228, var285);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -41794485) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -41794485) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != (1942551270 ^ var319));

                                        int var325 = 791466175 ^ var319;
                                        throw new RuntimeException("double");
                                    }

                                    var319 = 38626203 ^ var319;
                                    C228 var57 = this;
                                    C228 var97 = this;
                                    IFontRenderer var98 = var97.fontRendererObj;
                                    String var112 = pfvrapyvrj(m1141(), m1126(), var319);
                                    C228 var163 = this;
                                    int var164 = var163.width;
                                    float var165 = var164;
                                    C228 var229 = this;
                                    IFontRenderer var230 = var229.fontRendererObj;
                                    String var286 = pfvrapyvrj(m1142(), m1126(), var319);
                                    float var231 = var230.getStringWidth(var286);
                                    float var166 = var165 - var231;
                                    float var232 = 2.0F;
                                    float var167 = var166 / var232;
                                    int var168 = (int)var167;
                                    int var233 = var13;
                                    C228 var287 = this;
                                    IFontRenderer var288 = var287.fontRendererObj;
                                    int var289 = var288.FONT_HEIGHT;
                                    byte var308 = (byte)(2113743643 ^ var319);
                                    int var290 = var289 * var308;
                                    int var234 = var233 + var290;
                                    byte var291 = (byte)(-2113743635 ^ var319);
                                    var57.drawString(var98, var112, var168, var234, var291);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -269920109) {
                                        do {
                                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -269920109) {
                                            }
                                        } while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != (570471137 ^ var319));

                                        int var324 = 1711724271 ^ var319;
                                        throw new RuntimeException("double");
                                    }

                                    var319 = 971647080 ^ var319;
                                    C228 var58 = this;
                                    C228 var99 = this;
                                    IFontRenderer var100 = var99.fontRendererObj;
                                    String var113 = var17;
                                    C228 var169 = this;
                                    int var170 = var169.width;
                                    float var171 = var170;
                                    C228 var235 = this;
                                    IFontRenderer var236 = var235.fontRendererObj;
                                    String var292 = var17;
                                    float var237 = var236.getStringWidth(var292);
                                    float var172 = var171 - var237;
                                    float var238 = 2.0F;
                                    float var173 = var172 / var238;
                                    int var174 = (int)var173;
                                    int var239 = var13;
                                    C228 var293 = this;
                                    IFontRenderer var294 = var293.fontRendererObj;
                                    int var295 = var294.FONT_HEIGHT;
                                    byte var309 = (byte)(1142358897 ^ var319);
                                    int var296 = var295 * var309;
                                    int var240 = var239 + var296;
                                    byte var297 = (byte)(-1142358907 ^ var319);
                                    var58.drawString(var100, var113, var174, var240, var297);
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 548936658) {
                                        var319 ^= 1188962829;
                                        C228 var59 = this;
                                        C228 var101 = this;
                                        IFontRenderer var102 = var101.fontRendererObj;
                                        String var114 = pfvrapyvrj(m1129(), m1126(), var319);
                                        C228 var175 = this;
                                        int var176 = var175.width;
                                        float var177 = var176;
                                        C228 var241 = this;
                                        IFontRenderer var242 = var241.fontRendererObj;
                                        String var298 = pfvrapyvrj(m1130(), m1126(), var319);
                                        float var243 = var242.getStringWidth(var298);
                                        float var178 = var177 - var243;
                                        float var244 = 2.0F;
                                        float var179 = var178 / var244;
                                        int var180 = (int)var179;
                                        int var245 = var13;
                                        C228 var299 = this;
                                        IFontRenderer var300 = var299.fontRendererObj;
                                        int var301 = var300.FONT_HEIGHT;
                                        byte var310 = (byte)(46735739 ^ var319);
                                        int var302 = var301 * var310;
                                        int var246 = var245 + var302;
                                        byte var303 = (byte)(-46735736 ^ var319);
                                        var59.drawString(var102, var114, var180, var246, var303);
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 373885880) {
                                            var319 = 1980909461 ^ var319;
                                            C228 var60 = this;
                                            int var103 = par0;
                                            int var115 = par1;
                                            float var181 = par2;
                                            var60.drawScreen(var103, var115, var181);
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -1495582957) {
                                                var319 = 1229080675 ^ var319;
                                                return;
                                            }
                                            break label220;
                                        }
                                    }
                                    break label218;
                                }
                            }

                            while (true) {
                                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -1312631933) {
                                }

                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1868420765 ^ var319)) {
                                    int var10000 = 1676173706 ^ var319;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -513940599
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (744004105 ^ var319)) {
                                        var10000 = 1143603035 ^ var319;
                                        throw new IllegalAccessException("double");
                                    }
                                }
                            }
                        }

                        while (true) {
                            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 1900606737) {
                            }

                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1821399390 ^ var319)) {
                                int var344 = 191041245 ^ var319;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 322941648
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1693221775 ^ var319)) {
                                    var344 = 1419911993 ^ var319;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }

                    while (true) {
                        while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 85366729) {
                        }

                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (175353515 ^ var319)) {
                            int var336 = 608380313 ^ var319;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 258479330
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (7590080 ^ var319)) {
                                var336 = 1961536682 ^ var319;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -1120449887
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1328507770 ^ var319)) {
                                    var336 = 1345978023 ^ var319;
                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 548936658
                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1562087580 ^ var319)) {
                                        var336 = 878481515 ^ var319;
                                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 2075336008
                                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (347777444 ^ var319)) {
                                            var336 = 617287228 ^ var319;
                                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 373885880
                                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (77957791 ^ var319)) {
                                                var336 = 1071556808 ^ var319;
                                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 822735666
                                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319)
                                                        == (1524187985 ^ var319)) {
                                                    var336 = 137472621 ^ var319;
                                                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 1650518307
                                                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319)
                                                            == (1072745128 ^ var319)) {
                                                        var336 = 257399721 ^ var319;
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

                while (true) {
                    while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != 971133443) {
                    }

                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (555712252 ^ var319)) {
                        int var332 = 768034160 ^ var319;
                        if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -238392261
                            && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (89381743 ^ var319)) {
                            var332 = 2118482055 ^ var319;
                            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 1323708248
                                && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1679013666 ^ var319)) {
                                var332 = 904734045 ^ var319;
                                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == 1053641272
                                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (254493881 ^ var319)) {
                                    var332 = 895933034 ^ var319;
                                    throw new RuntimeException("double");
                                }
                            }
                        }
                    }
                }
            }

            while (true) {
                while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -442837072) {
                }

                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (352371501 ^ var319)) {
                    int var330 = 1521178191 ^ var319;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -1495582957
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (351175063 ^ var319)) {
                        var330 = 1405910052 ^ var319;
                        throw new IOException("double");
                    }
                }
            }
        }

        while (true) {
            while (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) != -1601549607) {
            }

            if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (735785124 ^ var319)) {
                int var326 = 923733460 ^ var319;
                if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -924700101
                    && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (1844736329 ^ var319)) {
                    var326 = 146711084 ^ var319;
                    if (xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == -322341879
                        && xrwijzytesdfpioq.ziwgrbydnjojekxy(var319) == (912885581 ^ var319)) {
                        var326 = 1331806302 ^ var319;
                        throw new RuntimeException("double");
                    }
                }
            }
        }
    }

    static {
        f1352[0] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[1] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣶⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[2] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⠿⠟⠛⠻⣿⠆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[3] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣆⣀⣀⠀⣿⠂⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[4] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⠻⣿⣿⣿⠅⠛⠋⠈⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[5] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⢼⣿⣿⣿⣃⠠⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[6] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣟⡿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[7] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣛⣛⣫⡄⠀⢸⣦⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[8] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣠⣴⣾⡆⠸⣿⣿⣿⡷⠂⠨⣿⣿⣿⣿⣶⣦⣤⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[9] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣤⣾⣿⣿⣿⣿⡇⢀⣿⡿⠋⠁⢀⡶⠪⣉⢸⣿⣿⣿⣿⣿⣇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[10] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣿⣿⣿⣿⣿⣿⣿⣿⡏⢸⣿⣷⣿⣿⣷⣦⡙⣿⣿⣿⣿⣿⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[11] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⣿⣿⣿⣿⣿⣿⣿⣿⣇⢸⣿⣿⣿⣿⣿⣷⣦⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[12] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[13] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[14] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[15] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[16] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠃⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        f1352[17] = "⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⣿⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣯⡁⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀";
        int var3 = new Random(1113244664445683787L).nextInt();
        f1350 = 583714575 ^ var3;
    }

    public static String pfvrapyvrj(byte[] par0, byte[] par1, int par2) {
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

    private static byte[] m1126() {
        return new byte[]{49, 66, 3, 79, 13, 114, 72, 107, 16, 98, 109, 2};
    }

    private static byte[] m1127() {
        return new byte[]{-2, -123, 50, 53, 63, 36, 125, 49, 39, 58};
    }

    private static byte[] m1128() {
        return new byte[]{-2, -116, 52, 53, 56, 43, 123, 10, 40, 49, 92, 80, 6, 28, 54, 18, 62, 104, 112, 31, 33, 1};
    }

    private static byte[] m1129() {
        return new byte[]{
            -5,
            -117,
            52,
            42,
            56,
            44,
            123,
            63,
            36,
            25,
            90,
            114,
            4,
            37,
            48,
            90,
            57,
            22,
            127,
            61,
            37,
            55,
            94,
            88,
            5,
            6,
            52,
            18
        };
    }

    private static byte[] m1130() {
        return new byte[]{
            -5,
            -117,
            52,
            42,
            56,
            44,
            123,
            63,
            36,
            25,
            90,
            114,
            4,
            37,
            48,
            90,
            57,
            22,
            127,
            61,
            37,
            55,
            94,
            88,
            5,
            6,
            52,
            18
        };
    }

    private static byte[] m1131() {
        return new byte[]{-3, -120, 58, 45, 60, 44, 120, 58, 33, 6, 88, 94, 5, 1, 52, 12, 61, 42, 122, 49, 41, 56};
    }

    private static byte[] m1132() {
        return new byte[]{-3, -120, 58, 45, 60, 44, 120, 58, 33, 6, 88, 94, 5, 1, 52, 12, 61, 42, 122, 49, 41, 56};
    }

    private static byte[] m1133() {
        return new byte[]{
            -10,
            -114,
            48,
            63,
            53,
            43,
            125,
            60,
            40,
            41,
            94,
            88,
            7,
            27,
            54,
            20,
            53,
            7,
            113,
            49,
            35,
            55,
            85,
            95,
            4,
            27,
            59,
            19,
            62,
            45
        };
    }

    private static byte[] m1134() {
        return new byte[]{
            -2, -115, 51, 32, 57, 34, 113, 56, 36, 25, 92, 83, 1, 24, 55, 29, 52, 55, 124, 51, 33, 32, 93, 95, 5, 8
        };
    }

    private static byte[] m1135() {
        return new byte[]{
            -2, -115, 51, 32, 57, 34, 113, 56, 36, 25, 92, 83, 1, 24, 55, 29, 52, 55, 124, 51, 33, 32, 93, 95, 5, 8
        };
    }

    private static byte[] m1136() {
        return new byte[]{-2, -116, 51, 58, 61, 53, 121, 57, 36, 54, 92, 90, 1, 0, 51, 9};
    }

    private static byte[] m1137() {
        return new byte[]{
            -2,
            -117,
            54,
            51,
            59,
            40,
            125,
            60,
            33,
            54,
            91,
            69,
            5,
            29,
            48,
            25,
            62,
            43,
            121,
            60,
            37,
            56,
            91,
            17,
            4,
            94,
            50,
            94,
            59,
            1,
            124,
            50,
            35,
            37,
            94,
            86,
            0,
            28,
            54,
            30,
            59,
            32,
            125,
            60,
            33,
            48,
            91,
            95,
            5,
            21,
            48,
            20
        };
    }

    private static byte[] m1138() {
        return new byte[]{
            -3,
            -116,
            50,
            46,
            59,
            35,
            124,
            60,
            33,
            1,
            95,
            86,
            0,
            7,
            53,
            4,
            57,
            45,
            121,
            49,
            34,
            61,
            92,
            21,
            7,
            46,
            55,
            28,
            60,
            38,
            122,
            55
        };
    }

    private static byte[] m1139() {
        return new byte[]{-7, -116, 53, 45, 59, 42, 113, 60, 38, 1, 91, 83, 7, 4, 58, 16, 59, 45, 126, 59};
    }

    private static byte[] m1140() {
        return new byte[]{-7, -116, 53, 45, 59, 42, 113, 60, 38, 1, 91, 83, 7, 4, 58, 16, 59, 45, 126, 59};
    }

    private static byte[] m1141() {
        return new byte[]{
            -3,
            -116,
            50,
            51,
            58,
            52,
            123,
            52,
            35,
            49,
            95,
            90,
            0,
            31,
            52,
            26,
            62,
            40,
            123,
            127,
            34,
            5,
            92,
            88,
            6,
            23,
            48,
            52,
            62,
            5,
            122,
            10
        };
    }

    private static byte[] m1142() {
        return new byte[]{
            -3,
            -116,
            50,
            51,
            58,
            52,
            123,
            52,
            35,
            49,
            95,
            90,
            0,
            31,
            52,
            26,
            62,
            40,
            123,
            127,
            34,
            5,
            92,
            88,
            6,
            23,
            48,
            52,
            62,
            5,
            122,
            10
        };
    }

    private static byte[] m1143() {
        return new byte[]{-9, -118, 48, 44, 57, 35, 121, 56, 35, 28, 90, 94, 4, 4, 59, 25, 63, 36};
    }

    private static byte[] m1144() {
        return new byte[]{-9, -118, 48, 44, 57, 35, 121, 56, 35, 28, 90, 94, 4, 4, 59, 25, 63, 36};
    }

    private static int m1145(int par0, int par1) {
        return par1 ^ par0;
    }
}
