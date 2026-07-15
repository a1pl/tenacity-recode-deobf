package a.core.render.fonts;

import java.awt.Color;
import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class C161 implements C292 {
   private float f906;
   private float f907;
   private float f908;
   private float f909;
   private float f910;
   private boolean f911 = false;
   private Color f912 = new Color(39, 39, 39);
   private String f913;
   private final Map<String, C148> f914;
   private final C456 f915 = new C456();

   public C161(String... var1) {
      this.f914 = Arrays.stream(var1).collect(Collectors.toMap(Function.identity(), var0 -> new C324(250, 1.0)));
      this.f913 = var1[0];
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      float var3 = this.f914.size() * this.f908;
      Color var4 = C132.applyOpacity(Color.WHITE, this.f910);
      this.f911 = C424.isHovering(this.f906, this.f907, var3, this.f909, var1, var2);
      C438.drawRound(this.f906, this.f907, var3, this.f909, 5.0F, C132.applyOpacity(this.f912, this.f910));
      Color var5 = C132.applyOpacity(C296.getClientColors().getFirst(), this.getAlpha());
      float var6 = this.f915.getOutput();
      C438.drawRound(this.f906 + var6, this.f907, this.f908, this.f909, 5.0F, var5);
      int var7 = 0;

      for (Entry var9 : this.f914.entrySet()) {
         float var10 = this.f906 + var7;
         boolean var11 = ((String)var9.getKey()).equals(this.f913);
         C148 var12 = (C148)var9.getValue();
         if (var11) {
            this.f915.animate(var7, 18);
         }

         boolean var13 = C165.isHovering(var10, this.f907, var3, this.f909, var1, var2);
         var12.setDirection(var13 ? C155.FORWARDS : C155.BACKWARDS);
         float var14 = 0.5F + 0.3F * var12.getOutput().floatValue();
         tenacityFont24.drawCenteredString(
            (String)var9.getKey(),
            this.f906 + this.f908 / 2.0F + var7,
            this.f907 + tenacityFont24.getMiddleOfBox(this.f909),
            C132.applyOpacity(var11 ? var4 : C132.applyOpacity(var4, var14), this.getAlpha())
         );
         var7 = (int)(var7 + this.f908);
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      int var4 = 0;

      for (Entry var6 : this.f914.entrySet()) {
         float var7 = this.f906 + var4;
         boolean var8 = C165.isHovering(var7, this.f907, this.f908, this.f909, var1, var2);
         if (var8) {
            this.f913 = (String)var6.getKey();
         }

         var4 = (int)(var4 + this.f908);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public float getTotalWidth() {
      return this.f914.size() * this.f908;
   }

   public float getX() {
      return this.f906;
   }

   public float getY() {
      return this.f907;
   }

   public float getRectWidth() {
      return this.f908;
   }

   public float getRectHeight() {
      return this.f909;
   }

   public float getAlpha() {
      return this.f910;
   }

   public void setX(float var1) {
      this.f906 = var1;
   }

   public void setY(float var1) {
      this.f907 = var1;
   }

   public void setRectWidth(float var1) {
      this.f908 = var1;
   }

   public void setRectHeight(float var1) {
      this.f909 = var1;
   }

   public void setAlpha(float var1) {
      this.f910 = var1;
   }

   public boolean isHovering() {
      return this.f911;
   }

   public void setBackgroundColor(Color var1) {
      this.f912 = var1;
   }

   public String getCurrentButton() {
      return this.f913;
   }
}
