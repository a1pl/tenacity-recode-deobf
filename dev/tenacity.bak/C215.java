package dev.tenacity;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public class C215 implements C410 {
    private static int[] f1301;
    private static final String f1302 = "0123456789abcdefklmnor";
    private final Font f1303;
    private C215 f1304;
    private final C215.FontData f1305 = new C215.FontData(0);
    private final C215.FontData f1306 = new C215.FontData(2);
    private int f1307;
    private static final float f1308 = 8.2F;
    private final List<String> f1309 = new ArrayList<>();

    public C215(Font par0) {
        this.m1097();
        this.f1303 = par0;
        this.m1089(this.f1305);
        this.m1089(this.f1306);
    }

    private void m1089(C215.FontData par0) {
        BufferedImage var2 = new BufferedImage(1, 1, 2);
        Graphics2D var3 = (Graphics2D)var2.getGraphics();
        Font var4 = par0.f1510 == 0 ? this.f1303 : this.f1303.deriveFont(par0.f1510);
        var3.setFont(var4);
        this.m1098(par0, var4, var3);
    }

    private boolean m1090(String par0) {
        for (int var2 = 0; var2 < par0.length(); var2++) {
            char var3 = par0.charAt(var2);
            if (var3 == 167 && var2 + 1 < par0.length()) {
                var2++;
            } else if (var3 >= this.f1305.f1509.length || !this.f1303.canDisplay(var3)) {
                return true;
            }
        }

        return false;
    }

    private int m1091(String par0, double par1, double par2, int par3, boolean par4) {
        return Minecraft.getMinecraft().fontRendererObj.drawString(par0, (float)par1, (float)par3, par31, par4);
    }

    public void drawSmoothString(String par0, double par1, float par2, int par3) {
        if (par0 != null) {
            par0 = C149.filter(par0);
            if (this.m1090(par0)) {
                this.m1091(par0, par1, par3, par31, false);
                return;
            }
        }

        this.drawString(par0, par1, par3, par31, false, 8.2F, true);
    }

    public void drawSmoothStringWithShadow(String par0, double par1, float par2, int par3) {
        if (par0 != null) {
            par0 = C149.filter(par0);
            if (this.m1090(par0)) {
                Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(par0, (float)par1, (float)par3, par31);
                return;
            }
        }

        this.drawString(par0, par1 + 0.5, par3 + 0.5F, par31, true, 8.2F, true);
        this.drawString(par0, par1, par3, par31, false, 8.2F, true);
    }

    @Override
    public int drawCenteredString(String par0, float par1, float par2, int par3) {
        return this.drawString(par0, par1 - this.getStringWidth(par0) / 2.0F, par2, par3);
    }

    @Override
    public void drawCenteredString(String par0, float par1, float par2, Color par3) {
        this.drawCenteredString(par0, par1, par2, par3.getRGB());
    }

    public void drawCenteredStringWithShadow(String par0, float par1, float par2, int par3) {
        this.drawStringWithShadow(par0, par1 - this.getStringWidth(par0) / 2.0F, par2, par3);
    }

    @Override
    public int drawStringWithShadow(String par0, float par1, float par2, int par3) {
        if (par0 != null) {
            par0 = C149.filter(par0);
            if (this.m1090(par0)) {
                return Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(par0, par1, par2, par3);
            }
        }

        this.drawString(par0, par1 + 0.5F, par2 + 0.5F, par3, true, 8.2F, false);
        return (int)this.drawString(par0, par1, par2, par3, false, 8.2F, false);
    }

    @Override
    public void drawStringWithShadow(String par0, float par1, float par2, Color par3) {
        this.drawStringWithShadow(par0, par1, par2, par3.getRGB());
    }

    @Override
    public int drawString(String par0, float par1, float par2, int par3, boolean par4) {
        return par4
            ? this.drawStringWithShadow(par0, par1, par2, par3)
            : (int)this.drawString(par0, par1, par2, par3, false, 8.2F, false);
    }

    @Override
    public int drawString(String par0, float par1, float par2, int par3) {
        return this.drawString(par0, par1, par2, par3, false);
    }

    @Override
    public void drawString(String par0, float par1, float par2, Color par3) {
        this.drawString(par0, par1, par2, par3.getRGB(), false);
    }

    public float drawString(String par0, double par1, double par2, int par3, boolean par4, float par5, boolean par6) {
        if (par0 == null) {
            return 0.0F;
        }

        par0 = C149.filter(par0);
        if (this.m1090(par0)) {
            return this.m1091(par0, par1, (double)par3, (int)par5, par6);
        }

        if (par6) {
            par5 = (par5 & 16579836) >> 2 | par5 & 0xFF000000;
        }

        GlStateManager.pushMatrix();
        GlStateManager.scale(0.5, 0.5, 0.5);
        C261.startBlend();
        C335.resetColor();
        C335.color((int)par5);
        GlStateManager.enableTexture2D();
        GlStateManager.bindTexture(this.f1305.f1511.getGlTextureId());
        if (par61) {
            GL11.glTexParameteri(3553, 10241, 9729);
            GL11.glTexParameteri(3553, 10240, 9729);
        } else {
            GL11.glTexParameteri(3553, 10241, 9728);
            GL11.glTexParameteri(3553, 10240, 9728);
        }

        float var10 = this.m1092(par0, par1, (double)par3, par51, (int)par5, par6);
        GL11.glHint(3155, 4352);
        GlStateManager.popMatrix();
        C335.resetColor();
        GlStateManager.bindTexture(0);
        return var10;
    }

    private float m1092(String par0, double par1, double par2, float par3, int par4, boolean par5) {
        par1 = (par1 - 1.0) * 2.0;
        par3 = (float)((par3 - 3.0) * 2.0);
        C215.FontData var9 = this.f1305;
        float var10 = (par4 >> 24 & 0xFF) / 255.0F;
        boolean var11 = false;
        boolean var12 = false;
        boolean var13 = false;
        boolean var14 = false;

        for (int var15 = 0; var15 < par0.length(); var15++) {
            char var16 = par0.charAt(var15);
            if (var16 == 167) {
                int var17 = 21;

                try {
                    var17 = "0123456789abcdefklmnor".indexOf(par0.charAt(var15 + 1));
                } catch (Exception var19) {
                    var19.printStackTrace();
                }

                if (var17 < 16) {
                    var11 = false;
                    var12 = false;
                    var14 = false;
                    var13 = false;
                    GlStateManager.bindTexture(this.f1305.f1511.getGlTextureId());
                    var9 = this.f1305;
                    if (var17 < 0) {
                        var17 = 15;
                    }

                    if (par51) {
                        var17 += 16;
                    }

                    C335.color(f1301[var17], var10);
                } else {
                    switch (var17) {
                        case 17:
                            if (this.hasBoldFont()) {
                                var11 = true;
                                if (var12) {
                                    GlStateManager.bindTexture(this.f1304.f1306.f1511.getGlTextureId());
                                    var9 = this.f1304.f1306;
                                } else {
                                    GlStateManager.bindTexture(this.f1304.f1305.f1511.getGlTextureId());
                                    var9 = this.f1304.f1305;
                                }
                            }
                            break;
                        case 18:
                            var13 = true;
                            break;
                        case 19:
                            var14 = true;
                            break;
                        case 20:
                            var12 = true;
                            if (var11 && this.hasBoldFont()) {
                                GlStateManager.bindTexture(this.f1304.f1306.f1511.getGlTextureId());
                                var9 = this.f1304.f1306;
                                break;
                            }

                            GlStateManager.bindTexture(this.f1306.f1511.getGlTextureId());
                            var9 = this.f1306;
                            break;
                        default:
                            var11 = false;
                            var12 = false;
                            var14 = false;
                            var13 = false;
                            C335.color(par4);
                            GlStateManager.bindTexture(this.f1305.f1511.getGlTextureId());
                            var9 = this.f1305;
                    }
                }

                var15++;
            } else if (var16 < var9.f1509.length) {
                this.drawLetter(par1, (double)par3, var9, var13, var14, var16);
                par1 += C42.roundToHalf(var9.f1509[var16].f2982 - 8.2F);
            }
        }

        return (float)(par1 / 2.0);
    }

    public void drawLetter(double par0, double par1, C215.FontData par2, boolean par3, boolean par4, char par5) {
        GL11.glBegin(4);
        C215.CharData var9 = par4.f1509[par51];
        this.drawQuad(
            (float)par0,
            (float)par2,
            var9.f2982,
            var9.f2983,
            var9.f2984,
            var9.f2985,
            par4.f1512.getFirst().intValue(),
            par4.f1512.getSecond().intValue()
        );
        GL11.glEnd();
        if (par5) {
            this.m1096(par0, par2 + var9.f2983 / 2, par0 + var9.f2982 - 8.0, par2 + var9.f2983 / 2);
        }

        if (par41) {
            this.m1096(par0 + 2.5, par2 + var9.f2983 - 1.0, par0 + var9.f2982 - 6.0, par2 + var9.f2983 - 1.0);
        }
    }

    protected void drawQuad(
        float par0, float par1, float par2, float par3, float par4, float par5, float par6, float par7
    ) {
        float var9 = par4 / par6;
        float var10 = par5 / par7;
        float var11 = par2 / par6;
        float var12 = par3 / par7;
        GL11.glTexCoord2f(var9 + var11, var10);
        GL11.glVertex2d(par0 + par2, par1);
        GL11.glTexCoord2f(var9, var10);
        GL11.glVertex2d(par0, par1);
        GL11.glTexCoord2f(var9, var10 + var12);
        GL11.glVertex2d(par0, par1 + par3);
        GL11.glTexCoord2f(var9, var10 + var12);
        GL11.glVertex2d(par0, par1 + par3);
        GL11.glTexCoord2f(var9 + var11, var10 + var12);
        GL11.glVertex2d(par0 + par2, par1 + par3);
        GL11.glTexCoord2f(var9 + var11, var10);
        GL11.glVertex2d(par0 + par2, par1);
    }

    @Override
    public float getMiddleOfBox(float par0) {
        return par0 / 2.0F - this.getHeight() / 2.0F;
    }

    @Override
    public String trimStringToWidth(String par0, int par1) {
        return this.trimStringToWidth(par0, par1, false);
    }

    @Override
    public String trimStringToWidth(String par0, int par1, boolean par2) {
        if (par0 == null) {
            return "";
        }

        if (this.m1090(par0)) {
            return Minecraft.getMinecraft().fontRendererObj.trimStringToWidth(par0, par1, par2);
        }

        StringBuilder var4 = new StringBuilder();
        float var5 = 0.0F;
        int var6 = par2 ? par0.length() - 1 : 0;
        int var7 = par2 ? -1 : 1;
        boolean var8 = false;
        boolean var9 = false;

        for (int var10 = var6; var10 >= 0 && var10 < par0.length() && var5 < par1; var10 += var7) {
            char var11 = par0.charAt(var10);
            float var12 = this.m1093(var11);
            if (var8) {
                var8 = false;
                if (var11 == 'l' || var11 == 'L') {
                    var9 = true;
                } else if (var11 == 'r' || var11 == 'R') {
                    var9 = false;
                }
            } else if (var12 < 0.0F) {
                var8 = true;
            } else {
                var5 += var12;
                if (var9) {
                    var5++;
                }
            }

            if (var5 > par1) {
                break;
            }

            if (par2) {
                var4.insert(0, var11);
            } else {
                var4.append(var11);
            }
        }

        return var4.toString();
    }

    private float m1093(char par0) {
        if (par0 == 167) {
            return -1.0F;
        } else if (par0 == ' ') {
            return 2.0F;
        } else {
            int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                .indexOf(par0);
            if (par0 > 0 && var2 != -1) {
                return this.f1305.f1509[var2].f2982 / 2.0F - 4.0F;
            } else if (par0 < this.f1305.f1509.length && this.f1305.f1509[par0].f2982 / 2.0F - 4.0F != 0.0F) {
                int var3 = (int)(this.f1305.f1509[par0].f2982 / 2.0F - 4.0F) >>> 4;
                int var4 = (int)(this.f1305.f1509[par0].f2982 / 2.0F - 4.0F) & 15;
                var3 &= 15;
                var4++;
                return (var4 - var3) / 2 + 1;
            } else {
                return 0.0F;
            }
        }
    }

    @Override
    public int getHeight() {
        return (this.f1307 - 8) / 2;
    }

    @Override
    public float getStringWidth(String par0) {
        return (float)this.getStringWidth(par0, 8.2F);
    }

    public double getStringWidth(String par0, float par1) {
        if (par0 == null) {
            return 0.0;
        }

        par0 = C149.filter(par0);
        if (this.m1090(par0)) {
            return Minecraft.getMinecraft().fontRendererObj.getStringWidth(par0);
        }

        float var3 = 0.0F;
        C215.CharData[] var4 = this.f1305.f1509;

        for (int var5 = 0; var5 < par0.length(); var5++) {
            char var6 = par0.charAt(var5);
            if (var6 == 167) {
                int var7 = "0123456789abcdefklmnor".indexOf(par0.charAt(var5 + 1));
                switch (var7) {
                    case 17:
                        if (this.hasBoldFont()) {
                            var4 = this.f1304.f1305.f1509;
                        }
                        break;
                    case 20:
                        var4 = this.f1305.f1509;
                        break;
                    default:
                        var4 = this.f1305.f1509;
                }

                var5++;
            } else if (var6 < var4.length) {
                var3 += var4[var6].f2982 - par1;
            }
        }

        return var3 / 2.0F;
    }

    public boolean hasBoldFont() {
        return this.f1304 != null;
    }

    public List<String> getWrappedLines(String par0, float par1, float par2, float par3) {
        this.m1095(par0, par1, par2);
        return this.f1309;
    }

    public float drawWrappedText(String par0, float par1, float par2, int par3, float par4, float par5) {
        this.m1095(par0, par1, par4);
        float var7 = par2;

        for (String var9 : this.f1309) {
            C335.resetColor();
            this.drawString(var9, par1, var7, par3);
            var7 += this.getHeight() + par5;
        }

        return var7 - par2;
    }

    public C359<Float, Float> drawNewLineText(String par0, float par1, float par2, int par3, float par4) {
        this.m1094(par0, par1);
        String var6 = "";
        float var7 = par2;

        for (String var9 : this.f1309) {
            if (this.getStringWidth(var9) > this.getStringWidth(var6)) {
                var6 = var9;
            }

            C335.resetColor();
            this.drawString(var9, par1, var7, par3);
            var7 += this.getHeight() + par4;
        }

        return C359.of(this.getStringWidth(var6), var7 - par2);
    }

    private void m1094(String par0, float par1) {
        this.f1309.clear();
        this.f1309.addAll(Arrays.asList(par0.trim().split("\n")));
    }

    private void m1095(String par0, float par1, float par2) {
        this.f1309.clear();
        String[] var4 = par0.trim().split(" ");
        StringBuilder var5 = new StringBuilder();

        for (String var9 : var4) {
            float var10 = this.getStringWidth(var5 + " " + var9);
            if (par1 + var10 >= par1 + par2) {
                this.f1309.add(var5.toString());
                var5 = new StringBuilder(var9).append(" ");
            } else {
                var5.append(var9).append(" ");
            }
        }

        this.f1309.add(var5.toString());
    }

    private void m1096(double par0, double par1, double par2, double par3) {
        GL11.glDisable(3553);
        GL11.glLineWidth(1.0F);
        GL11.glBegin(1);
        GL11.glVertex2d(par0, par2);
        GL11.glVertex2d(par21, par3);
        GL11.glEnd();
        GL11.glEnable(3553);
    }

    private void m1097() {
        if (f1301 == null) {
            f1301 = new int[32];

            for (int var1 = 0; var1 < 32; var1++) {
                int var2 = (var1 >> 3 & 1) * 85;
                int var3 = (var1 >> 2 & 1) * 170 + var2;
                int var4 = (var1 >> 1 & 1) * 170 + var2;
                int var5 = (var1 & 1) * 170 + var2;
                if (var1 == 6) {
                    var3 += 85;
                }

                if (var1 >= 16) {
                    var3 /= 4;
                    var4 /= 4;
                    var5 /= 4;
                }

                f1301[var1] = (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF;
            }
        }
    }

    private void m1098(C215.FontData par0, Font par1, Graphics2D par2) {
        this.m1099(par0, par1, par2, false);
    }

    private void m1099(C215.FontData par0, Font par1, Graphics2D par2, boolean par3) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 1;
        int var8 = 0;
        FontMetrics var9 = par2.getFontMetrics();
        if (par3) {
            BufferedImage var17 = new BufferedImage(par0.f1512.getFirst(), par0.f1512.getSecond(), 2);
            Graphics2D var18 = (Graphics2D)var17.getGraphics();
            var18.setFont(par1);
            var18.setColor(new Color(255, 255, 255, 0));
            var18.fillRect(0, 0, par0.f1512.getFirst(), par0.f1512.getSecond());
            var18.setColor(Color.WHITE);
            var18.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            var18.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            var18.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            for (C215.CharData var15 : par0.f1509) {
                char var16 = (char)var8;
                var18.drawString(String.valueOf(var16), var15.f2984 + 2, var15.f2985 + var9.getAscent());
                var8++;
            }

            par0.f1511 = new DynamicTexture(var17);
        } else {
            while (var8 < par0.f1509.length) {
                char var10 = (char)var8;
                C215.CharData var11 = new C215.CharData();
                Rectangle2D var12 = var9.getStringBounds(String.valueOf(var10), par2);
                var11.f2982 = var12.getBounds().width + 8.2F;
                var11.f2983 = var12.getBounds().height;
                if (var6 + var11.f2982 >= par0.f1512.getFirst().intValue()) {
                    var6 = 0;
                    var7 += var5;
                    var5 = 0;
                }

                if (var11.f2983 > var5) {
                    var5 = var11.f2983;
                }

                var11.f2984 = var6;
                var11.f2985 = var7;
                if (var11.f2983 > this.f1307) {
                    this.f1307 = var11.f2983;
                }

                par0.f1509[var8] = var11;
                var6 = (int)(var6 + var11.f2982);
                par0.f1512.setSecond(var7 + var9.getAscent());
                var8++;
            }

            this.m1099(par0, par1, par2, true);
        }
    }

    public void setBoldFont(C215 par0) {
        this.f1304 = par0;
    }

    public C215 getBoldFont() {
        return this.f1304;
    }

    private static class CharData {
        private float f2982;
        private int f2983;
        private int f2984;
        private int f2985;

        private CharData() {
        }
    }

    private static class FontData {
        private final C215.CharData[] f1509 = new C215.CharData[256];
        private final int f1510;
        private DynamicTexture f1511;
        private final C359<Integer, Integer> f1512 = C359.of(512, 0);

        public FontData(int par0) {
            this.f1510 = par0;
        }
    }
}
