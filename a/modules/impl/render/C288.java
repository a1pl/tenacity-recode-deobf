package a.modules.impl.render;

import java.awt.Color;
import java.util.function.BiConsumer;

public abstract class C288 implements C292 {
   private float f1704;
   private float f1705;
   private float f1706;
   private float f1707;
   private float f1708;
   private final String f1709;
   private BiConsumer<String, String> f1710;
   private C189.TriConsumer<String, String, String> f1711;

   @Override
   public void drawScreen(int var1, int var2) {
      C438.drawRound(this.f1704, this.f1705, this.f1706, this.f1707, 5.0F, C132.tripleColor(37, this.f1708));
      tenacityBoldFont40.drawString(this.f1709, this.f1704 + 5.0F, this.f1705 + 3.0F, this.getTextColor());
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (!C424.isHovering(this.f1704, this.f1705, this.f1706, this.f1707, var1, var2)) {
         C359.INSTANCE.getSideGui().displayForm(null);
      }
   }

   public float getSpacing() {
      return 8.0F;
   }

   public Color getTextColor() {
      return C132.applyOpacity(Color.WHITE, this.f1708);
   }

   public Color getAccentColor() {
      return C132.applyOpacity(C296.getClientColors().getFirst(), this.f1708);
   }

   public abstract void clear();

   public float getX() {
      return this.f1704;
   }

   public float getY() {
      return this.f1705;
   }

   public float getWidth() {
      return this.f1706;
   }

   public float getHeight() {
      return this.f1707;
   }

   public float getAlpha() {
      return this.f1708;
   }

   public String getTitle() {
      return this.f1709;
   }

   public BiConsumer<String, String> getUploadAction() {
      return this.f1710;
   }

   public C189.TriConsumer<String, String, String> getTriUploadAction() {
      return this.f1711;
   }

   public void setX(float var1) {
      this.f1704 = var1;
   }

   public void setY(float var1) {
      this.f1705 = var1;
   }

   public void setWidth(float var1) {
      this.f1706 = var1;
   }

   public void setHeight(float var1) {
      this.f1707 = var1;
   }

   public void setAlpha(float var1) {
      this.f1708 = var1;
   }

   public void setUploadAction(BiConsumer<String, String> var1) {
      this.f1710 = var1;
   }

   public void setTriUploadAction(C189.TriConsumer<String, String, String> var1) {
      this.f1711 = var1;
   }

   public C288(String var1) {
      this.f1709 = var1;
   }
}
