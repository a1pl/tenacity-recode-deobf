package a.core.render.fonts;

import java.awt.Color;
import java.util.Arrays;
import java.util.List;

public class C45 implements C292 {
   private float f209;
   private float f210;
   private float f211;
   private float f212;
   private float f213;
   private Color f214;
   private final String f215;
   private String f216;
   private List<String> f217;
   private boolean f218 = false;
   private boolean f219 = false;
   private final C148 f220 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f221 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C456 f222 = new C456();
   private final C148 f223 = new C324(250, 1.0).setDirection(C155.BACKWARDS);

   public C45(String var1, String... var2) {
      this.f215 = var1;
      this.f216 = var2[0];
      this.f217 = Arrays.asList(var2);
   }

   public C45(String var1) {
      this.f215 = var1;
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      boolean var3 = C165.isHovering(this.f209, this.f210, this.f211, this.f212, var1, var2);
      if (this.f219) {
         var3 = C424.isHovering(this.f209, this.f210, this.f211, this.f212, var1, var2);
      }

      this.f221.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      Color var4 = C132.applyOpacity(Color.WHITE, this.f213);
      this.f220.setDirection(this.f218 ? C155.FORWARDS : C155.BACKWARDS);
      float var5 = this.f220.getOutput().floatValue();
      if (!this.f220.isDone() || this.f218) {
         float var6 = this.getY() + (this.getHeight() + 4.0F) * var5;
         float var7 = this.f217.size() * this.getHeight();
         C438.drawRound(this.getX(), var6, this.getWidth(), var7, 3.0F, C132.tripleColor(17, this.getAlpha() * var5));
         boolean var8 = var2 < var6 || var2 > var6 + var7 || var1 < this.getX() || var1 > this.getX() + this.getWidth();
         this.f223.setDirection(var8 ? C155.BACKWARDS : C155.FORWARDS);
         this.f223.setDuration(var8 ? 200 : 350);
         C438.drawRound(
            this.getX(),
            this.f222.getOutput(),
            this.getWidth(),
            this.getHeight(),
            3.0F,
            C132.tripleColor(26, this.getAlpha() * this.f223.getOutput().floatValue() * var5)
         );
         int var9 = 0;

         for (String var11 : this.f217) {
            boolean var12 = C165.isHovering(this.getX(), var6 + var9, this.getWidth(), this.getHeight(), var1, var2);
            if (this.f219) {
               var12 = C424.isHovering(this.getX(), var6 + var9, this.getWidth(), this.getHeight(), var1, var2);
            }

            if (var12) {
               this.f222.animate(var6 + var9, 18);
            }

            Color var13 = this.f216.equals(var11) ? this.f214 : var4;
            tenacityFont18.drawString(var11, this.getX() + 5.0F, var6 + var9 + tenacityFont18.getMiddleOfBox(this.getHeight()), C132.applyOpacity(var13, var5));
            var9 = (int)(var9 + this.getHeight());
         }
      }

      C438.drawRound(
         this.getX(),
         this.getY(),
         this.getWidth(),
         this.getHeight(),
         3.0F,
         C132.tripleColor(17 + (int)(3.0F * this.f221.getOutput().floatValue()), this.getAlpha())
      );
      tenacityFont18.drawString("§l" + this.f215 + ":§r " + this.f216, this.getX() + 4.0F, this.getY() + tenacityFont18.getMiddleOfBox(this.getHeight()), var4);
      float var14 = this.getX() + this.getWidth() - 10.0F;
      float var15 = this.getY() + iconFont16.getMiddleOfBox(this.getHeight());
      C333.rotateStart(var14, var15, iconFont20.getStringWidth("z"), iconFont20.getHeight(), 180.0F * this.f220.getOutput().floatValue());
      iconFont20.drawString("z", this.getX() + this.getWidth() - 10.0F, this.getY() + iconFont20.getMiddleOfBox(this.getHeight()) + 1.0F, var4);
      C333.rotateEnd();
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C165.isHovering(this.f209, this.f210, this.f211, this.f212, var1, var2);
      if (this.f219) {
         var4 = C424.isHovering(this.f209, this.f210, this.f211, this.f212, var1, var2);
      }

      if (var4 && var3 == 1) {
         this.f218 = !this.f218;
      }

      if (this.f218) {
         float var5 = this.getY() + (this.getHeight() + 4.0F);
         int var6 = 0;

         for (String var8 : this.f217) {
            boolean var9 = C165.isHovering(this.getX(), var5 + var6, this.getWidth(), this.getHeight(), var1, var2);
            if (this.f219) {
               var9 = C424.isHovering(this.getX(), var5 + var6, this.getWidth(), this.getHeight(), var1, var2);
            }

            if (var9 && var3 == 0) {
               this.f216 = var8;
               this.f218 = false;
            }

            var6 = (int)(var6 + this.getHeight());
         }
      }
   }

   public boolean isClosed() {
      return this.f220.finished(C155.BACKWARDS);
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void setupOptions(String... var1) {
      this.f217 = Arrays.asList(var1);
      this.f216 = var1[0];
   }

   public float getX() {
      return this.f209;
   }

   public float getY() {
      return this.f210;
   }

   public float getWidth() {
      return this.f211;
   }

   public float getHeight() {
      return this.f212;
   }

   public float getAlpha() {
      return this.f213;
   }

   public void setX(float var1) {
      this.f209 = var1;
   }

   public void setY(float var1) {
      this.f210 = var1;
   }

   public void setWidth(float var1) {
      this.f211 = var1;
   }

   public void setHeight(float var1) {
      this.f212 = var1;
   }

   public void setAlpha(float var1) {
      this.f213 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f214 = var1;
   }

   public String getSelection() {
      return this.f216;
   }

   public void setBypass(boolean var1) {
      this.f219 = var1;
   }
}
