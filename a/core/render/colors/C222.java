package a.core.render.colors;

import java.awt.Color;

public abstract class C222 implements C292 {
   private float f1270;
   private float f1271;
   private float f1272;
   private float f1273;
   private float f1274;

   public Color getTextColor() {
      return C132.applyOpacity(Color.WHITE, this.f1274);
   }

   public Color getAccentColor() {
      return C132.applyOpacity(C296.getClientColors().getFirst(), this.f1274);
   }

   public float getX() {
      return this.f1270;
   }

   public float getY() {
      return this.f1271;
   }

   public float getWidth() {
      return this.f1272;
   }

   public float getHeight() {
      return this.f1273;
   }

   public float getAlpha() {
      return this.f1274;
   }

   public void setX(float var1) {
      this.f1270 = var1;
   }

   public void setY(float var1) {
      this.f1271 = var1;
   }

   public void setWidth(float var1) {
      this.f1272 = var1;
   }

   public void setHeight(float var1) {
      this.f1273 = var1;
   }

   public void setAlpha(float var1) {
      this.f1274 = var1;
   }
}
