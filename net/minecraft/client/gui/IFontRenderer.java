package net.minecraft.client.gui;

import dev.tenacity.module.impl.render.Streamer;
import dev.tenacity.utils.font.AbstractFontRenderer;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.src.Config;
import net.minecraft.util.ResourceLocation;
import net.optifine.CustomColors;
import net.optifine.render.GlBlendState;
import net.optifine.util.FontUtils;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;

public class IFontRenderer implements IResourceManagerReloadListener, AbstractFontRenderer {
    private static final ResourceLocation[] unicodePageLocations = new ResourceLocation[256];
    private final int[] charWidth = new int[256];
    public int FONT_HEIGHT = 9;
    public Random fontRandom = new Random();
    private byte[] glyphWidth = new byte[65536];
    private int[] colorCode = new int[32];
    private ResourceLocation locationFontTexture;
    private final TextureManager renderEngine;
    private float posX;
    private float posY;
    private boolean unicodeFlag;
    private boolean bidiFlag;
    private float red;
    private float blue;
    private float green;
    private float alpha;
    private int textColor;
    private boolean randomStyle;
    private boolean boldStyle;
    private boolean italicStyle;
    private boolean underlineStyle;
    private boolean strikethroughStyle;
    public GameSettings gameSettings;
    public ResourceLocation locationFontTextureBase;
    public float offsetBold = 1.0F;
    private float[] charWidthFloat = new float[256];
    private boolean blend = false;
    private GlBlendState oldBlendState = new GlBlendState();

    public IFontRenderer(GameSettings par0, ResourceLocation par1, TextureManager par2, boolean par3) {
        this.gameSettings = par0;
        this.locationFontTextureBase = par1;
        this.locationFontTexture = par1;
        this.renderEngine = par2;
        this.unicodeFlag = par3;
        this.locationFontTexture = FontUtils.getHdFontLocation(this.locationFontTextureBase);
        this.bindTexture(this.locationFontTexture);

        for (int var5 = 0; var5 < 32; var5++) {
            int var6 = (var5 >> 3 & 1) * 85;
            int var7 = (var5 >> 2 & 1) * 170 + var6;
            int var8 = (var5 >> 1 & 1) * 170 + var6;
            int var9 = (var5 >> 0 & 1) * 170 + var6;
            if (var5 == 6) {
                var7 += 85;
            }

            if (par0.anaglyph) {
                int var10 = (var7 * 30 + var8 * 59 + var9 * 11) / 100;
                int var11 = (var7 * 30 + var8 * 70) / 100;
                int var12 = (var7 * 30 + var9 * 70) / 100;
                var7 = var10;
                var8 = var11;
                var9 = var12;
            }

            if (var5 >= 16) {
                var7 /= 4;
                var8 /= 4;
                var9 /= 4;
            }

            this.colorCode[var5] = (var7 & 0xFF) << 16 | (var8 & 0xFF) << 8 | var9 & 0xFF;
        }

        this.readGlyphSizes();
    }

    @Override
    public void onResourceManagerReload(IResourceManager par0) {
        this.locationFontTexture = FontUtils.getHdFontLocation(this.locationFontTextureBase);
        Arrays.fill(unicodePageLocations, null);
        this.readFontTexture();
        this.readGlyphSizes();
    }

    private void readFontTexture() {
        BufferedImage var1;
        try {
            var1 = TextureUtil.readBufferedImage(this.getResourceInputStream(this.locationFontTexture));
        } catch (IOException var21) {
            throw new RuntimeException(var21);
        }

        Properties var2 = FontUtils.readFontProperties(this.locationFontTexture);
        this.blend = FontUtils.readBoolean(var2, "blend", false);
        int var3 = var1.getWidth();
        int var4 = var1.getHeight();
        int var5 = var3 / 16;
        int var6 = var4 / 16;
        float var7 = var3 / 128.0F;
        float var8 = Config.limit(var7, 1.0F, 2.0F);
        this.offsetBold = 1.0F / var8;
        float var9 = FontUtils.readFloat(var2, "offsetBold", -1.0F);
        if (var9 >= 0.0F) {
            this.offsetBold = var9;
        }

        int[] var10 = new int[var3 * var4];
        var1.getRGB(0, 0, var3, var4, var10, 0, var3);

        for (int var11 = 0; var11 < 256; var11++) {
            int var12 = var11 % 16;
            int var13 = var11 / 16;
            int var14 = 0;

            for (var14 = var5 - 1; var14 >= 0; var14--) {
                int var15 = var12 * var5 + var14;
                boolean var16 = true;

                for (int var17 = 0; var17 < var6 && var16; var17++) {
                    int var18 = (var13 * var6 + var17) * var3;
                    int var19 = var10[var15 + var18];
                    int var20 = var19 >> 24 & 0xFF;
                    if (var20 > 16) {
                        var16 = false;
                    }
                }

                if (!var16) {
                    break;
                }
            }

            if (var11 == 65) {
                var11 = var11;
            }

            if (var11 == 32) {
                if (var5 <= 8) {
                    var14 = (int)(2.0F * var7);
                } else {
                    var14 = (int)(1.5F * var7);
                }
            }

            this.charWidthFloat[var11] = (var14 + 1) / var7 + 1.0F;
        }

        FontUtils.readCustomCharWidths(var2, this.charWidthFloat);

        for (int var22 = 0; var22 < this.charWidth.length; var22++) {
            this.charWidth[var22] = Math.round(this.charWidthFloat[var22]);
        }
    }

    private void readGlyphSizes() {
        InputStream var1 = null;

        try {
            var1 = this.getResourceInputStream(new ResourceLocation("font/glyph_sizes.bin"));
            var1.read(this.glyphWidth);
        } catch (IOException var6) {
            throw new RuntimeException(var6);
        } finally {
            IOUtils.closeQuietly(var1);
        }
    }

    private float renderChar(char par0, boolean par1) {
        if (par0 != ' ' && par0 != 160) {
            int var3 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                .indexOf(par0);
            return var3 != -1 && !this.unicodeFlag
                ? this.renderDefaultChar(var3, par1)
                : this.renderUnicodeChar(par0, par1);
        } else {
            return !this.unicodeFlag ? this.charWidthFloat[par0] : 4.0F;
        }
    }

    private float renderDefaultChar(int par0, boolean par1) {
        int var3 = par0 % 16 * 8;
        int var4 = par0 / 16 * 8;
        int var5 = par1 ? 1 : 0;
        this.bindTexture(this.locationFontTexture);
        float var6 = this.charWidthFloat[par0];
        float var7 = 7.99F;
        GL11.glBegin(5);
        GL11.glTexCoord2f(var3 / 128.0F, var4 / 128.0F);
        GL11.glVertex3f(this.posX + var5, this.posY, 0.0F);
        GL11.glTexCoord2f(var3 / 128.0F, (var4 + 7.99F) / 128.0F);
        GL11.glVertex3f(this.posX - var5, this.posY + 7.99F, 0.0F);
        GL11.glTexCoord2f((var3 + var7 - 1.0F) / 128.0F, var4 / 128.0F);
        GL11.glVertex3f(this.posX + var7 - 1.0F + var5, this.posY, 0.0F);
        GL11.glTexCoord2f((var3 + var7 - 1.0F) / 128.0F, (var4 + 7.99F) / 128.0F);
        GL11.glVertex3f(this.posX + var7 - 1.0F - var5, this.posY + 7.99F, 0.0F);
        GL11.glEnd();
        return var6;
    }

    private ResourceLocation getUnicodePageLocation(int par0) {
        if (unicodePageLocations[par0] == null) {
            unicodePageLocations[par0] = new ResourceLocation(
                String.format("textures/font/unicode_page_%02x.png", par0)
            );
            unicodePageLocations[par0] = FontUtils.getHdFontLocation(unicodePageLocations[par0]);
        }

        return unicodePageLocations[par0];
    }

    @Override
    public float getMiddleOfBox(float par0) {
        return par0 / 2.0F - this.getHeight() / 2.0F;
    }

    private void loadGlyphTexture(int par0) {
        this.bindTexture(this.getUnicodePageLocation(par0));
    }

    private float renderUnicodeChar(char par0, boolean par1) {
        if (this.glyphWidth[par0] == 0) {
            return 0.0F;
        }

        int var3 = par0 / 256;
        this.loadGlyphTexture(var3);
        int var4 = this.glyphWidth[par0] >>> 4;
        int var5 = this.glyphWidth[par0] & 15;
        float var6 = var4;
        float var7 = var5 + 1;
        float var8 = par0 % 16 * 16 + var6;
        float var9 = (par0 & 255) / 16 * 16;
        float var10 = var7 - var6 - 0.02F;
        float var11 = par1 ? 1.0F : 0.0F;
        GL11.glBegin(5);
        GL11.glTexCoord2f(var8 / 256.0F, var9 / 256.0F);
        GL11.glVertex3f(this.posX + var11, this.posY, 0.0F);
        GL11.glTexCoord2f(var8 / 256.0F, (var9 + 15.98F) / 256.0F);
        GL11.glVertex3f(this.posX - var11, this.posY + 7.99F, 0.0F);
        GL11.glTexCoord2f((var8 + var10) / 256.0F, var9 / 256.0F);
        GL11.glVertex3f(this.posX + var10 / 2.0F + var11, this.posY, 0.0F);
        GL11.glTexCoord2f((var8 + var10) / 256.0F, (var9 + 15.98F) / 256.0F);
        GL11.glVertex3f(this.posX + var10 / 2.0F - var11, this.posY + 7.99F, 0.0F);
        GL11.glEnd();
        return (var7 - var6) / 2.0F + 1.0F;
    }

    @Override
    public int drawStringWithShadow(String par0, float par1, float par2, int par3) {
        return this.drawString(par0, par1, par2, par3, true);
    }

    @Override
    public void drawStringWithShadow(String par0, float par1, float par2, Color par3) {
        this.drawString(par0, par1, par2, par3.getRGB(), true);
    }

    @Override
    public int drawString(String par0, float par1, float par2, int par3) {
        return this.drawString(par0, par1, par2, par3, false);
    }

    @Override
    public void drawString(String par0, float par1, float par2, Color par3) {
        this.drawString(par0, par1, par2, par3.getRGB(), false);
    }

    @Override
    public int drawString(String par0, float par1, float par2, int par3, boolean par4) {
        this.enableAlpha();
        if (this.blend) {
            GlStateManager.getBlendState(this.oldBlendState);
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
        }

        this.resetStyles();
        int var7;
        if (par4) {
            var7 = this.renderString(par0, par1 + 1.0F, par2 + 1.0F, par3, true);
            var7 = Math.max(var7, this.renderString(par0, par1, par2, par3, false));
        } else {
            var7 = this.renderString(par0, par1, par2, par3, false);
        }

        this.resetStyles();
        if (this.blend) {
            GlStateManager.setBlendState(this.oldBlendState);
        }

        return var7;
    }

    private String bidiReorder(String par0) {
        return par0;
    }

    private void resetStyles() {
        this.randomStyle = false;
        this.boldStyle = false;
        this.italicStyle = false;
        this.underlineStyle = false;
        this.strikethroughStyle = false;
    }

    private void renderStringAtPos(String par0, boolean par1) {
        for (int var3 = 0; var3 < par0.length(); var3++) {
            char var4 = par0.charAt(var3);
            if (var4 == 167 && var3 + 1 < par0.length()) {
                int var9 = "0123456789abcdefklmnor".indexOf(par0.toLowerCase(Locale.ENGLISH).charAt(var3 + 1));
                if (var9 < 16) {
                    this.randomStyle = false;
                    this.boldStyle = false;
                    this.strikethroughStyle = false;
                    this.underlineStyle = false;
                    this.italicStyle = false;
                    if (var9 < 0) {
                        var9 = 15;
                    }

                    if (par1) {
                        var9 += 16;
                    }

                    int var11 = this.colorCode[var9];
                    if (Config.isCustomColors()) {
                        var11 = CustomColors.getTextColor(var9, var11);
                    }

                    this.textColor = var11;
                    this.setColor(
                        (var11 >> 16) / 255.0F, (var11 >> 8 & 0xFF) / 255.0F, (var11 & 0xFF) / 255.0F, this.alpha
                    );
                } else if (var9 == 16) {
                    this.randomStyle = true;
                } else if (var9 == 17) {
                    this.boldStyle = true;
                } else if (var9 == 18) {
                    this.strikethroughStyle = true;
                } else if (var9 == 19) {
                    this.underlineStyle = true;
                } else if (var9 == 20) {
                    this.italicStyle = true;
                } else {
                    this.randomStyle = false;
                    this.boldStyle = false;
                    this.strikethroughStyle = false;
                    this.underlineStyle = false;
                    this.italicStyle = false;
                    this.setColor(this.red, this.blue, this.green, this.alpha);
                }

                var3++;
            } else {
                int var5 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                    .indexOf(var4);
                if (this.randomStyle && var5 != -1) {
                    int var6 = this.getCharWidth(var4);

                    char var7;
                    do {
                        var5 = this.fontRandom
                            .nextInt(
                                "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                                    .length()
                            );
                        var7 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
                            .charAt(var5);
                    } while (var6 != this.getCharWidth(var7));

                    var4 = var7;
                }

                float var10 = var5 != -1 && !this.unicodeFlag ? this.offsetBold : 0.5F;
                boolean var12 = (var4 == 0 || var5 == -1 || this.unicodeFlag) && par1;
                if (var12) {
                    this.posX -= var10;
                    this.posY -= var10;
                }

                float var8 = this.renderChar(var4, this.italicStyle);
                if (var12) {
                    this.posX += var10;
                    this.posY += var10;
                }

                if (this.boldStyle) {
                    this.posX += var10;
                    if (var12) {
                        this.posX -= var10;
                        this.posY -= var10;
                    }

                    this.renderChar(var4, this.italicStyle);
                    this.posX -= var10;
                    if (var12) {
                        this.posX += var10;
                        this.posY += var10;
                    }

                    var8 += var10;
                }

                this.doDraw(var8);
            }
        }
    }

    protected void doDraw(float par0) {
        if (this.strikethroughStyle) {
            Tessellator var2 = Tessellator.getInstance();
            WorldRenderer var3 = var2.getWorldRenderer();
            GlStateManager.disableTexture2D();
            var3.begin(7, DefaultVertexFormats.POSITION);
            var3.pos(this.posX, this.posY + this.FONT_HEIGHT / 2, 0.0).endVertex();
            var3.pos(this.posX + par0, this.posY + this.FONT_HEIGHT / 2, 0.0).endVertex();
            var3.pos(this.posX + par0, this.posY + this.FONT_HEIGHT / 2 - 1.0F, 0.0).endVertex();
            var3.pos(this.posX, this.posY + this.FONT_HEIGHT / 2 - 1.0F, 0.0).endVertex();
            var2.draw();
            GlStateManager.enableTexture2D();
        }

        if (this.underlineStyle) {
            Tessellator var5 = Tessellator.getInstance();
            WorldRenderer var6 = var5.getWorldRenderer();
            GlStateManager.disableTexture2D();
            var6.begin(7, DefaultVertexFormats.POSITION);
            int var4 = this.underlineStyle ? -1 : 0;
            var6.pos(this.posX + var4, this.posY + this.FONT_HEIGHT, 0.0).endVertex();
            var6.pos(this.posX + par0, this.posY + this.FONT_HEIGHT, 0.0).endVertex();
            var6.pos(this.posX + par0, this.posY + this.FONT_HEIGHT - 1.0F, 0.0).endVertex();
            var6.pos(this.posX + var4, this.posY + this.FONT_HEIGHT - 1.0F, 0.0).endVertex();
            var5.draw();
            GlStateManager.enableTexture2D();
        }

        this.posX += par0;
    }

    private int renderStringAligned(String par0, int par1, int par2, int par3, int par4, boolean par5) {
        if (this.bidiFlag) {
            int var7 = (int)this.getStringWidth(this.bidiReorder(par0));
            par1 = par1 + par3 - var7;
        }

        return this.renderString(par0, par1, par2, par4, par5);
    }

    private int renderString(String par0, float par1, float par2, int par3, boolean par4) {
        if (par0 == null) {
            return 0;
        }

        if (this.bidiFlag) {
            par0 = this.bidiReorder(par0);
        }

        if ((par3 & -67108864) == 0) {
            par3 |= -16777216;
        }

        if (par4) {
            par3 = (par3 & 16579836) >> 2 | par3 & 0xFF000000;
        }

        this.red = (par3 >> 16 & 0xFF) / 255.0F;
        this.blue = (par3 >> 8 & 0xFF) / 255.0F;
        this.green = (par3 & 0xFF) / 255.0F;
        this.alpha = (par3 >> 24 & 0xFF) / 255.0F;
        this.setColor(this.red, this.blue, this.green, this.alpha);
        this.posX = par1;
        this.posY = par2;
        par0 = Streamer.filter(par0);
        this.renderStringAtPos(par0, par4);
        return (int)this.posX;
    }

    @Override
    public float getStringWidth(String par0) {
        if (par0 == null) {
            return 0.0F;
        }

        par0 = Streamer.filter(par0);
        float var2 = 0.0F;
        boolean var3 = false;

        for (int var4 = 0; var4 < par0.length(); var4++) {
            char var5 = par0.charAt(var4);
            float var6 = this.getCharWidthFloat(var5);
            if (var6 < 0.0F && var4 < par0.length() - 1) {
                var5 = par0.charAt(++var4);
                if (var5 == 'l' || var5 == 'L') {
                    var3 = true;
                } else if (var5 == 'r' || var5 == 'R') {
                    var3 = false;
                }

                var6 = 0.0F;
            }

            var2 += var6;
            if (var3 && var6 > 0.0F) {
                var2 += this.unicodeFlag ? 1.0F : this.offsetBold;
            }
        }

        return Math.round(var2);
    }

    public int getCharWidth(char par0) {
        return Math.round(this.getCharWidthFloat(par0));
    }

    private float getCharWidthFloat(char par0) {
        if (par0 == 167) {
            return -1.0F;
        }

        if (par0 != ' ' && par0 != 160) {
            int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ        !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~ ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■"
                .indexOf(par0);
            if (par0 > 0 && var2 != -1 && !this.unicodeFlag) {
                return this.charWidthFloat[var2];
            }

            if (this.glyphWidth[par0] != 0) {
                int var3 = this.glyphWidth[par0] >>> 4;
                int var4 = this.glyphWidth[par0] & 15;
                if (var4 > 7) {
                    var4 = 15;
                    var3 = 0;
                }

                var4++;
                return (var4 - var3) / 2 + 1;
            } else {
                return 0.0F;
            }
        } else {
            return this.charWidthFloat[32];
        }
    }

    @Override
    public String trimStringToWidth(String par0, int par1) {
        return this.trimStringToWidth(par0, par1, false);
    }

    @Override
    public int getHeight() {
        return this.FONT_HEIGHT;
    }

    @Override
    public String trimStringToWidth(String par0, int par1, boolean par2) {
        StringBuilder var4 = new StringBuilder();
        float var5 = 0.0F;
        int var6 = par2 ? par0.length() - 1 : 0;
        int var7 = par2 ? -1 : 1;
        boolean var8 = false;
        boolean var9 = false;

        for (int var10 = var6; var10 >= 0 && var10 < par0.length() && var5 < par1; var10 += var7) {
            char var11 = par0.charAt(var10);
            float var12 = this.getCharWidthFloat(var11);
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

    private String trimStringNewline(String par0) {
        while (par0 != null && par0.endsWith("\n")) {
            par0 = par0.substring(0, par0.length() - 1);
        }

        return par0;
    }

    public void drawSplitString(String par0, int par1, int par2, int par3, int par4) {
        if (this.blend) {
            GlStateManager.getBlendState(this.oldBlendState);
            GlStateManager.enableBlend();
            GlStateManager.blendFunc(770, 771);
        }

        this.resetStyles();
        this.textColor = par4;
        par0 = this.trimStringNewline(par0);
        this.renderSplitString(par0, par1, par2, par3, false);
        if (this.blend) {
            GlStateManager.setBlendState(this.oldBlendState);
        }
    }

    private void renderSplitString(String par0, int par1, int par2, int par3, boolean par4) {
        for (String var7 : this.listFormattedStringToWidth(par0, par3)) {
            this.renderStringAligned(var7, par1, par2, par3, this.textColor, par4);
            par2 += this.FONT_HEIGHT;
        }
    }

    public int splitStringWidth(String par0, int par1) {
        return this.FONT_HEIGHT * this.listFormattedStringToWidth(par0, par1).size();
    }

    public void setUnicodeFlag(boolean par0) {
        this.unicodeFlag = par0;
    }

    public boolean getUnicodeFlag() {
        return this.unicodeFlag;
    }

    public void setBidiFlag(boolean par0) {
        this.bidiFlag = par0;
    }

    public List<String> listFormattedStringToWidth(String par0, int par1) {
        return Arrays.asList(this.wrapFormattedStringToWidth(par0, par1).split("\n"));
    }

    String wrapFormattedStringToWidth(String par0, int par1) {
        if (par0.length() <= 1) {
            return par0;
        }

        int var3 = this.sizeStringToWidth(par0, par1);
        if (par0.length() <= var3) {
            return par0;
        }

        String var4 = par0.substring(0, var3);
        char var5 = par0.charAt(var3);
        boolean var6 = var5 == ' ' || var5 == '\n';
        String var7 = getFormatFromString(var4) + par0.substring(var3 + (var6 ? 1 : 0));
        return var4 + "\n" + this.wrapFormattedStringToWidth(var7, par1);
    }

    private int sizeStringToWidth(String par0, int par1) {
        int var3 = par0.length();
        float var4 = 0.0F;
        int var5 = 0;
        int var6 = -1;
        boolean var7 = false;

        while (var5 < var3) {
            char var8 = par0.charAt(var5);
            switch (var8) {
                case '\n':
                    var5--;
                    break;
                case ' ':
                    var6 = var5;
                default:
                    var4 += this.getCharWidth(var8);
                    if (var7) {
                        var4++;
                    }
                    break;
                case '§':
                    if (var5 < var3 - 1) {
                        char var9 = par0.charAt(++var5);
                        if (var9 == 'l' || var9 == 'L') {
                            var7 = true;
                        } else if (var9 == 'r' || var9 == 'R' || isFormatColor(var9)) {
                            var7 = false;
                        }
                    }
            }

            if (var8 == '\n') {
                var6 = ++var5;
                break;
            }

            if (Math.round(var4) > par1) {
                break;
            }

            var5++;
        }

        return var5 != var3 && var6 != -1 && var6 < var5 ? var6 : var5;
    }

    private static boolean isFormatColor(char par0) {
        return par0 >= '0' && par0 <= '9' || par0 >= 'a' && par0 <= 'f' || par0 >= 'A' && par0 <= 'F';
    }

    private static boolean isFormatSpecial(char par0) {
        return par0 >= 'k' && par0 <= 'o' || par0 >= 'K' && par0 <= 'O' || par0 == 'r' || par0 == 'R';
    }

    public static String getFormatFromString(String par0) {
        String var1 = "";
        int var2 = -1;
        int var3 = par0.length();

        while ((var2 = par0.indexOf(167, var2 + 1)) != -1) {
            if (var2 < var3 - 1) {
                char var4 = par0.charAt(var2 + 1);
                if (isFormatColor(var4)) {
                    var1 = "§" + var4;
                } else if (isFormatSpecial(var4)) {
                    var1 = var1 + "§" + var4;
                }
            }
        }

        return var1;
    }

    public boolean getBidiFlag() {
        return this.bidiFlag;
    }

    public int getColorCode(char par0) {
        int var2 = "0123456789abcdef".indexOf(par0);
        if (var2 >= 0 && var2 < this.colorCode.length) {
            int var3 = this.colorCode[var2];
            if (Config.isCustomColors()) {
                var3 = CustomColors.getTextColor(var2, var3);
            }

            return var3;
        } else {
            return 16777215;
        }
    }

    @Override
    public int drawCenteredString(String par0, float par1, float par2, int par3) {
        return this.drawString(par0, (int)(par1 - this.getStringWidth(par0) / 2.0F), par2, par3);
    }

    @Override
    public void drawCenteredString(String par0, float par1, float par2, Color par3) {
        this.drawString(par0, (int)(par1 - this.getStringWidth(par0) / 2.0F), par2, par3);
    }

    protected void setColor(float par0, float par1, float par2, float par3) {
        GlStateManager.color(par0, par1, par2, par3);
    }

    protected void enableAlpha() {
        GlStateManager.enableAlpha();
    }

    protected void bindTexture(ResourceLocation par0) {
        this.renderEngine.bindTexture(par0);
    }

    protected InputStream getResourceInputStream(ResourceLocation par0) throws IOException {
        return Minecraft.getMinecraft().getResourceManager().getResource(par0).getInputStream();
    }

    public void drawOutlinedString(String par0, float par1, float par2, int par3, boolean par4) {
        int var6 = (par3 & 16579836) >> 2 | par3 & 0xFF000000;
        this.drawString(par0, par1 + 1.0F, par2, var6, false);
        this.drawString(par0, par1 - 1.0F, par2, var6, false);
        this.drawString(par0, par1, par2 + 1.0F, var6, false);
        this.drawString(par0, par1, par2 - 1.0F, var6, false);
        this.drawString(par0, par1, par2, par3, par4);
    }
}
