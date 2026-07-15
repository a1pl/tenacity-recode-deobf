package a.core.config;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class C32 extends C41 {
   private final double f169;
   private final double f170;
   private final double f171;
   private final double f172;
   private final double f173;
   @Expose
   @SerializedName("lower")
   private Double lowerValue;
   @Expose
   @SerializedName("upper")
   private Double upperValue;

   public C32(String var1, double var2, double var4, double var6, double var8, double var10) {
      this.name = var1;
      this.f169 = var8;
      this.f170 = var6;
      this.lowerValue = var2;
      this.upperValue = var4;
      this.f172 = var2;
      this.f173 = var4;
      this.f171 = var10;
   }

   private static double m139(double var0, double var2, double var4) {
      var0 = Math.max(var2, var0);
      return Math.min(var4, var0);
   }

   public double getMaxValue() {
      return this.f169;
   }

   public double getMinValue() {
      return this.f170;
   }

   public double getDefaultLower() {
      return this.f172;
   }

   public double getDefaultUpper() {
      return this.f173;
   }

   public Double getLowerValue() {
      return this.lowerValue;
   }

   public Double getUpperValue() {
      return this.upperValue;
   }

   public void setLowerValue(double var1) {
      var1 = m139(var1, this.f170, this.f169);
      var1 = Math.round(var1 * (1.0 / this.f171)) / (1.0 / this.f171);
      this.lowerValue = var1;
      if (this.lowerValue > this.upperValue) {
         this.upperValue = this.lowerValue;
      }

      C430.notifyChange();
   }

   public void setUpperValue(double var1) {
      var1 = m139(var1, this.f170, this.f169);
      var1 = Math.round(var1 * (1.0 / this.f171)) / (1.0 / this.f171);
      this.upperValue = var1;
      if (this.upperValue < this.lowerValue) {
         this.lowerValue = this.upperValue;
      }

      C430.notifyChange();
   }

   public double getIncrement() {
      return this.f171;
   }

   public Number getRandomBetween() {
      if (this.lowerValue.equals(this.upperValue)) {
         return this.lowerValue;
      } else {
         double var1 = Math.random() * Math.random();
         double var3 = this.upperValue - this.lowerValue;
         double var5 = this.lowerValue + var1 * var3;
         var5 = Math.round(var5 * (1.0 / this.f171)) / (1.0 / this.f171);
         return var5;
      }
   }

   @Override
   public Object getConfigValue() {
      return new double[]{this.lowerValue, this.upperValue};
   }
}
