package a.modules.impl.render;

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

public class C213 implements C407 {
   private static int[] f1248;
   private static final String f1249 = "0123456789abcdefklmnor";
   private final Font f1250;
   private C213 f1251;
   private final C213.FontData f1252 = new C213.FontData(0);
   private final C213.FontData f1253 = new C213.FontData(2);
   private int f1254;
   private static final float f1255 = 8.2F;
   private final List<String> f1256 = new ArrayList<>();

   public C213(Font var1) {
      this.m1059();
      this.f1250 = var1;
      this.m1051(this.f1252);
      this.m1051(this.f1253);
   }

   private void m1051(C213.FontData var1) {
      BufferedImage var2 = new BufferedImage(1, 1, 2);
      Graphics2D var3 = (Graphics2D)var2.getGraphics();
      Font var4 = var1.f1448 == 0 ? this.f1250 : this.f1250.deriveFont(var1.f1448);
      var3.setFont(var4);
      this.m1060(var1, var4, var3);
   }

   private boolean m1052(String var1) {
      for (int var2 = 0; var2 < var1.length(); var2++) {
         char var3 = var1.charAt(var2);
         if (var3 == 167 && var2 + 1 < var1.length()) {
            var2++;
         } else if (var3 >= this.f1252.f1447.length || !this.f1250.canDisplay(var3)) {
            return true;
         }
      }

      return false;
   }

   private int m1053(String var1, double var2, double var4, int var6, boolean var7) {
      return Minecraft.getMinecraft().fontRendererObj.drawString(var1, (float)var2, (float)var4, var6, var7);
   }

   public void drawSmoothString(String var1, double var2, float var4, int var5) {
      if (var1 != null) {
         var1 = C149.filter(var1);
         if (this.m1052(var1)) {
            this.m1053(var1, var2, var4, var5, false);
            return;
         }
      }

      this.drawString(var1, var2, var4, var5, false, 8.2F, true);
   }

   public void drawSmoothStringWithShadow(String var1, double var2, float var4, int var5) {
      if (var1 != null) {
         var1 = C149.filter(var1);
         if (this.m1052(var1)) {
            Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(var1, (float)var2, var4, var5);
            return;
         }
      }

      this.drawString(var1, var2 + 0.5, var4 + 0.5F, var5, true, 8.2F, true);
      this.drawString(var1, var2, var4, var5, false, 8.2F, true);
   }

   @Override
   public int drawCenteredString(String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2 - this.getStringWidth(var1) / 2.0F, var3, var4);
   }

   @Override
   public void drawCenteredString(String var1, float var2, float var3, Color var4) {
      this.drawCenteredString(var1, var2, var3, var4.getRGB());
   }

   public void drawCenteredStringWithShadow(String var1, float var2, float var3, int var4) {
      this.drawStringWithShadow(var1, var2 - this.getStringWidth(var1) / 2.0F, var3, var4);
   }

   @Override
   public int drawStringWithShadow(String var1, float var2, float var3, int var4) {
      if (var1 != null) {
         var1 = C149.filter(var1);
         if (this.m1052(var1)) {
            return Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(var1, var2, var3, var4);
         }
      }

      this.drawString(var1, var2 + 0.5F, var3 + 0.5F, var4, true, 8.2F, false);
      return (int)this.drawString(var1, var2, var3, var4, false, 8.2F, false);
   }

   @Override
   public void drawStringWithShadow(String var1, float var2, float var3, Color var4) {
      this.drawStringWithShadow(var1, var2, var3, var4.getRGB());
   }

   @Override
   public int drawString(String var1, float var2, float var3, int var4, boolean var5) {
      return var5 ? this.drawStringWithShadow(var1, var2, var3, var4) : (int)this.drawString(var1, var2, var3, var4, false, 8.2F, false);
   }

   @Override
   public int drawString(String var1, float var2, float var3, int var4) {
      return this.drawString(var1, var2, var3, var4, false);
   }

   @Override
   public void drawString(String var1, float var2, float var3, Color var4) {
      this.drawString(var1, var2, var3, var4.getRGB(), false);
   }

   public float drawString(String var1, double var2, double var4, int var6, boolean var7, float var8, boolean var9) {
      if (var1 == null) {
         return 0.0F;
      } else {
         var1 = C149.filter(var1);
         if (this.m1052(var1)) {
            return this.m1053(var1, var2, var4, var6, var7);
         } else {
            if (var7) {
               var6 = (var6 & 16579836) >> 2 | var6 & 0xFF000000;
            }

            GlStateManager.pushMatrix();
            GlStateManager.scale(0.5, 0.5, 0.5);
            C258.startBlend();
            C333.resetColor();
            C333.color(var6);
            GlStateManager.enableTexture2D();
            GlStateManager.bindTexture(this.f1252.f1449.getGlTextureId());
            if (var9) {
               GL11.glTexParameteri(3553, 10241, 9729);
               GL11.glTexParameteri(3553, 10240, 9729);
            } else {
               GL11.glTexParameteri(3553, 10241, 9728);
               GL11.glTexParameteri(3553, 10240, 9728);
            }

            float var10 = this.m1054(var1, var2, var4, var8, var6, var7);
            GL11.glHint(3155, 4352);
            GlStateManager.popMatrix();
            C333.resetColor();
            GlStateManager.bindTexture(0);
            return var10;
         }
      }
   }

   private float m1054(String var1, double var2, double var4, float var6, int var7, boolean var8) {
      var2 = (var2 - 1.0) * 2.0;
      var4 = (var4 - 3.0) * 2.0;
      C213.FontData var9 = this.f1252;
      float var10 = (var7 >> 24 & 0xFF) / 255.0F;
      boolean var11 = false;
      boolean var12 = false;
      boolean var13 = false;
      boolean var14 = false;

      for (int var15 = 0; var15 < var1.length(); var15++) {
         char var16 = var1.charAt(var15);
         if (var16 == 167) {
            int var17 = 21;

            try {
               var17 = "0123456789abcdefklmnor".indexOf(var1.charAt(var15 + 1));
            } catch (Exception var19) {
               var19.printStackTrace();
            }

            if (var17 < 16) {
               var11 = false;
               var12 = false;
               var14 = false;
               var13 = false;
               GlStateManager.bindTexture(this.f1252.f1449.getGlTextureId());
               var9 = this.f1252;
               if (var17 < 0) {
                  var17 = 15;
               }

               if (var8) {
                  var17 += 16;
               }

               C333.color(f1248[var17], var10);
            } else {
               switch (var17) {
                  case 17:
                     if (this.hasBoldFont()) {
                        var11 = true;
                        if (var12) {
                           GlStateManager.bindTexture(this.f1251.f1253.f1449.getGlTextureId());
                           var9 = this.f1251.f1253;
                        } else {
                           GlStateManager.bindTexture(this.f1251.f1252.f1449.getGlTextureId());
                           var9 = this.f1251.f1252;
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
                        GlStateManager.bindTexture(this.f1251.f1253.f1449.getGlTextureId());
                        var9 = this.f1251.f1253;
                        break;
                     }

                     GlStateManager.bindTexture(this.f1253.f1449.getGlTextureId());
                     var9 = this.f1253;
                     break;
                  default:
                     var11 = false;
                     var12 = false;
                     var14 = false;
                     var13 = false;
                     C333.color(var7);
                     GlStateManager.bindTexture(this.f1252.f1449.getGlTextureId());
                     var9 = this.f1252;
               }
            }

            var15++;
         } else if (var16 < var9.f1447.length) {
            this.drawLetter(var2, var4, var9, var13, var14, var16);
            var2 += C42.roundToHalf(var9.f1447[var16].f2933 - 8.2F);
         }
      }

      return (float)(var2 / 2.0);
   }

   public void drawLetter(double var1, double var3, C213.FontData var5, boolean var6, boolean var7, char var8) {
      GL11.glBegin(4);
      C213.CharData var9 = var5.f1447[var8];
      this.drawQuad(
         (float)var1, (float)var3, var9.f2933, var9.f2934, var9.f2935, var9.f2936, var5.f1450.getFirst().intValue(), var5.f1450.getSecond().intValue()
      );
      GL11.glEnd();
      if (var6) {
         this.m1058(var1, var3 + var9.f2934 / 2, var1 + var9.f2933 - 8.0, var3 + var9.f2934 / 2);
      }

      if (var7) {
         this.m1058(var1 + 2.5, var3 + var9.f2934 - 1.0, var1 + var9.f2933 - 6.0, var3 + var9.f2934 - 1.0);
      }
   }

   protected void drawQuad(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = var5 / var7;
      float var10 = var6 / var8;
      float var11 = var3 / var7;
      float var12 = var4 / var8;
      GL11.glTexCoord2f(var9 + var11, var10);
      GL11.glVertex2d(var1 + var3, var2);
      GL11.glTexCoord2f(var9, var10);
      GL11.glVertex2d(var1, var2);
      GL11.glTexCoord2f(var9, var10 + var12);
      GL11.glVertex2d(var1, var2 + var4);
      GL11.glTexCoord2f(var9, var10 + var12);
      GL11.glVertex2d(var1, var2 + var4);
      GL11.glTexCoord2f(var9 + var11, var10 + var12);
      GL11.glVertex2d(var1 + var3, var2 + var4);
      GL11.glTexCoord2f(var9 + var11, var10);
      GL11.glVertex2d(var1 + var3, var2);
   }

   @Override
   public float getMiddleOfBox(float var1) {
      return var1 / 2.0F - this.getHeight() / 2.0F;
   }

   @Override
   public String trimStringToWidth(String var1, int var2) {
      return this.trimStringToWidth(var1, var2, false);
   }

   @Override
   public String trimStringToWidth(String var1, int var2, boolean var3) {
      if (var1 == null) {
         return "";
      } else if (this.m1052(var1)) {
         return Minecraft.getMinecraft().fontRendererObj.trimStringToWidth(var1, var2, var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         float var5 = 0.0F;
         int var6 = var3 ? var1.length() - 1 : 0;
         int var7 = var3 ? -1 : 1;
         boolean var8 = false;
         boolean var9 = false;

         for (int var10 = var6; var10 >= 0 && var10 < var1.length() && var5 < var2; var10 += var7) {
            char var11 = var1.charAt(var10);
            float var12 = this.m1055(var11);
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

            if (var5 > var2) {
               break;
            }

            if (var3) {
               var4.insert(0, var11);
            } else {
               var4.append(var11);
            }
         }

         return var4.toString();
      }
   }

   private float m1055(char var1) {
      if (var1 == 167) {
         return -1.0F;
      } else if (var1 == ' ') {
         return 2.0F;
      } else {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(var1);
         if (var1 > 0 && var2 != -1) {
            return this.f1252.f1447[var2].f2933 / 2.0F - 4.0F;
         } else if (var1 < this.f1252.f1447.length && this.f1252.f1447[var1].f2933 / 2.0F - 4.0F != 0.0F) {
            int var3 = (int)(this.f1252.f1447[var1].f2933 / 2.0F - 4.0F) >>> 4;
            int var4 = (int)(this.f1252.f1447[var1].f2933 / 2.0F - 4.0F) & 15;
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
      return (this.f1254 - 8) / 2;
   }

   @Override
   public float getStringWidth(String var1) {
      return (float)this.getStringWidth(var1, 8.2F);
   }

   public double getStringWidth(String var1, float var2) {
      if (var1 == null) {
         return 0.0;
      } else {
         var1 = C149.filter(var1);
         if (this.m1052(var1)) {
            return Minecraft.getMinecraft().fontRendererObj.getStringWidth(var1);
         } else {
            float var3 = 0.0F;
            C213.CharData[] var4 = this.f1252.f1447;

            for (int var5 = 0; var5 < var1.length(); var5++) {
               char var6 = var1.charAt(var5);
               if (var6 == 167) {
                  int var7 = "0123456789abcdefklmnor".indexOf(var1.charAt(var5 + 1));
                  switch (var7) {
                     case 17:
                        if (this.hasBoldFont()) {
                           var4 = this.f1251.f1252.f1447;
                        }
                        break;
                     case 20:
                        var4 = this.f1252.f1447;
                        break;
                     default:
                        var4 = this.f1252.f1447;
                  }

                  var5++;
               } else if (var6 < var4.length) {
                  var3 += var4[var6].f2933 - var2;
               }
            }

            return var3 / 2.0F;
         }
      }
   }

   public boolean hasBoldFont() {
      return this.f1251 != null;
   }

   public List<String> getWrappedLines(String var1, float var2, float var3, float var4) {
      this.m1057(var1, var2, var3);
      return this.f1256;
   }

   public float drawWrappedText(String var1, float var2, float var3, int var4, float var5, float var6) {
      this.m1057(var1, var2, var5);
      float var7 = var3;

      for (String var9 : this.f1256) {
         C333.resetColor();
         this.drawString(var9, var2, var7, var4);
         var7 += this.getHeight() + var6;
      }

      return var7 - var3;
   }

   public C357<Float, Float> drawNewLineText(String var1, float var2, float var3, int var4, float var5) {
      this.m1056(var1, var2);
      String var6 = "";
      float var7 = var3;

      for (String var9 : this.f1256) {
         if (this.getStringWidth(var9) > this.getStringWidth(var6)) {
            var6 = var9;
         }

         C333.resetColor();
         this.drawString(var9, var2, var7, var4);
         var7 += this.getHeight() + var5;
      }

      return C357.of(this.getStringWidth(var6), var7 - var3);
   }

   private void m1056(String var1, float var2) {
      this.f1256.clear();
      this.f1256.addAll(Arrays.asList(var1.trim().split("\n")));
   }

   private void m1057(String var1, float var2, float var3) {
      this.f1256.clear();
      String[] var4 = var1.trim().split(" ");
      StringBuilder var5 = new StringBuilder();

      for (String var9 : var4) {
         float var10 = this.getStringWidth(var5 + " " + var9);
         if (var2 + var10 >= var2 + var3) {
            this.f1256.add(var5.toString());
            var5 = new StringBuilder(var9).append(" ");
         } else {
            var5.append(var9).append(" ");
         }
      }

      this.f1256.add(var5.toString());
   }

   private void m1058(double var1, double var3, double var5, double var7) {
      GL11.glDisable(3553);
      GL11.glLineWidth(1.0F);
      GL11.glBegin(1);
      GL11.glVertex2d(var1, var3);
      GL11.glVertex2d(var5, var7);
      GL11.glEnd();
      GL11.glEnable(3553);
   }

   private void m1059() {
      if (f1248 == null) {
         f1248 = new int[32];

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

            f1248[var1] = (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF;
         }
      }
   }

   private void m1060(C213.FontData var1, Font var2, Graphics2D var3) {
      this.m1061(var1, var2, var3, false);
   }

   private void m1061(C213.FontData var1, Font var2, Graphics2D var3, boolean var4) {
      int var5 = 0;
      int var6 = 0;
      int var7 = 1;
      int var8 = 0;
      FontMetrics var9 = var3.getFontMetrics();
      if (var4) {
         BufferedImage var17 = new BufferedImage(var1.f1450.getFirst(), var1.f1450.getSecond(), 2);
         Graphics2D var18 = (Graphics2D)var17.getGraphics();
         var18.setFont(var2);
         var18.setColor(new Color(255, 255, 255, 0));
         var18.fillRect(0, 0, var1.f1450.getFirst(), var1.f1450.getSecond());
         var18.setColor(Color.WHITE);
         var18.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var18.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
         var18.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

         for (C213.CharData var15 : var1.f1447) {
            char var16 = (char)var8;
            var18.drawString(String.valueOf(var16), var15.f2935 + 2, var15.f2936 + var9.getAscent());
            var8++;
         }

         var1.f1449 = new DynamicTexture(var17);
      } else {
         while (var8 < var1.f1447.length) {
            char var10 = (char)var8;
            C213.CharData var11 = new C213.CharData();
            Rectangle2D var12 = var9.getStringBounds(String.valueOf(var10), var3);
            var11.f2933 = var12.getBounds().width + 8.2F;
            var11.f2934 = var12.getBounds().height;
            if (var6 + var11.f2933 >= var1.f1450.getFirst().intValue()) {
               var6 = 0;
               var7 += var5;
               var5 = 0;
            }

            if (var11.f2934 > var5) {
               var5 = var11.f2934;
            }

            var11.f2935 = var6;
            var11.f2936 = var7;
            if (var11.f2934 > this.f1254) {
               this.f1254 = var11.f2934;
            }

            var1.f1447[var8] = var11;
            var6 = (int)(var6 + var11.f2933);
            var1.f1450.setSecond(var7 + var9.getAscent());
            var8++;
         }

         this.m1061(var1, var2, var3, true);
      }
   }

   public void setBoldFont(C213 var1) {
      this.f1251 = var1;
   }

   public C213 getBoldFont() {
      return this.f1251;
   }

   private static class CharData {
      private float f2933;
      private int f2934;
      private int f2935;
      private int f2936;

      private CharData() {
      }
   }

   private static class FontData {
      private final C213.CharData[] f1447 = new C213.CharData[256];
      private final int f1448;
      private DynamicTexture f1449;
      private final C357<Integer, Integer> f1450 = C357.of(512, 0);

      public FontData(int var1) {
         this.f1448 = var1;
      }
   }
}
