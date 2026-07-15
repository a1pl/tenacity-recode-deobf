package a.core.config;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class C60 extends C41 {
   private final double f288;
   private final double f289;
   private final double f290;
   private final double f291;
   @Expose
   @SerializedName("value")
   private Double value;

   public C60(String var1, double var2, double var4, double var6, double var8) {
      this.name = var1;
      this.f288 = var4;
      this.f289 = var6;
      this.value = var2;
      this.f291 = var2;
      this.f290 = var8;
   }

   private static double m186(double var0, double var2, double var4) {
      var0 = Math.max(var2, var0);
      return Math.min(var4, var0);
   }

   public double getMaxValue() {
      return this.f288;
   }

   public double getMinValue() {
      return this.f289;
   }

   public double getDefaultValue() {
      return this.f291;
   }

   public Double getValue() {
      return this.value;
   }

   public void setValue(double var1) {
      var1 = m186(var1, this.f289, this.f288);
      var1 = Math.round(var1 * (1.0 / this.f290)) / (1.0 / this.f290);
      this.value = var1;
      C430.notifyChange();
   }

   public double getIncrement() {
      return this.f290;
   }

   public Double getConfigValue() {
      return this.getValue();
   }
}
