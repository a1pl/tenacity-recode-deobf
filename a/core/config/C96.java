package a.core.config;

import com.google.gson.JsonObject;
import java.awt.Color;

public class C96 extends C41 {
   private float f2921 = 0.0F;
   private float f2922 = 1.0F;
   private float f2923 = 1.0F;
   private C96.Rainbow f2924 = null;

   public C96(String var1, Color var2) {
      this.name = var1;
      this.setColor(var2);
   }

   public Color getColor() {
      return this.isRainbow() ? this.getRainbow().getColor() : Color.getHSBColor(this.f2921, this.f2922, this.f2923);
   }

   public Color getAltColor() {
      return this.isRainbow() ? this.getRainbow().getColor(40) : C132.darker(this.getColor(), 0.6F);
   }

   public void setColor(Color var1) {
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.f2921 = var2[0];
      this.f2922 = var2[1];
      this.f2923 = var2[2];
      C430.notifyChange();
   }

   public void setColor(float var1, float var2, float var3) {
      this.f2921 = var1;
      this.f2922 = var2;
      this.f2923 = var3;
      C430.notifyChange();
   }

   public double getHue() {
      return this.f2921;
   }

   public void setHue(float var1) {
      this.f2921 = var1;
   }

   public double getSaturation() {
      return this.f2922;
   }

   public void setSaturation(float var1) {
      this.f2922 = var1;
   }

   public double getBrightness() {
      return this.f2923;
   }

   public void setBrightness(float var1) {
      this.f2923 = var1;
   }

   public String getHexCode() {
      Color var1 = this.getColor();
      return String.format("%02x%02x%02x", var1.getRed(), var1.getGreen(), var1.getBlue());
   }

   public C96.Rainbow getRainbow() {
      return this.f2924;
   }

   public void setRainbow(boolean var1) {
      if (var1) {
         this.f2924 = new C96.Rainbow();
      } else {
         this.f2924 = null;
      }

      C430.notifyChange();
   }

   public boolean isRainbow() {
      return this.f2924 != null;
   }

   @Override
   public Object getConfigValue() {
      return this.isRainbow() ? this.getRainbow().getJsonObject() : this.getColor().getRGB();
   }

   public static class Rainbow {
      private float f562 = 1.0F;
      private int f563 = 15;

      public Color getColor() {
         return this.getColor(0);
      }

      public Color getColor(int var1) {
         return C132.rainbow(this.f563, var1, this.f562, 1.0F, 1.0F);
      }

      public JsonObject getJsonObject() {
         JsonObject var1 = new JsonObject();
         var1.addProperty("saturation", this.f562);
         var1.addProperty("speed", this.f563);
         return var1;
      }

      public float getSaturation() {
         return Math.max(0.0F, Math.min(1.0F, this.f562));
      }

      public void setSaturation(float var1) {
         this.f562 = var1;
      }

      public int getSpeed() {
         return this.f563;
      }

      public void setSpeed(int var1) {
         this.f563 = var1;
      }
   }
}
