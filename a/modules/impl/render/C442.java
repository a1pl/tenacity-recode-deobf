package a.modules.impl.render;

import java.awt.Color;

public class C442 implements C292 {
   private float f2740;
   private float f2741;
   private float f2742;
   private Color f2743;
   private C213 f2744 = iconFont20;
   private boolean f2745 = false;
   private boolean f2746;
   private final C148 f2747 = new C324(200, 1.0);
   private final String f2748;
   private final String f2749;

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f2743 = C132.applyOpacity(this.f2743, this.f2742);
      this.f2746 = C424.isHovering(this.f2740 - 2.0F, this.f2741 - 2.0F, this.getWidth() + 4.0F, this.getHeight() + 4.0F, var1, var2);
      this.f2747.setDirection(this.f2746 ? C155.FORWARDS : C155.BACKWARDS);
      if (this.f2745) {
         if (!this.f2747.isDone() || this.f2746) {
            this.f2744.drawString(this.f2748, this.f2740, this.f2741, C132.applyOpacity(this.f2743, this.f2742));
         }

         this.f2744
            .drawString(this.f2749, this.f2740, this.f2741, C132.applyOpacity(this.f2743, (1.0F - 0.45F * this.f2747.getOutput().floatValue()) * this.f2742));
      } else {
         this.f2744
            .drawString(
               this.f2748,
               this.f2740,
               this.f2741,
               C132.applyOpacity(C132.interpolateColorC(Color.WHITE, this.f2743, this.f2747.getOutput().floatValue()), this.f2742)
            );
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f2746) {
         this.f2745 = !this.f2745;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public float getWidth() {
      return this.f2744.getStringWidth(this.f2745 ? this.f2749 : this.f2748);
   }

   public float getHeight() {
      return this.f2744.getHeight();
   }

   public float getX() {
      return this.f2740;
   }

   public float getY() {
      return this.f2741;
   }

   public float getAlpha() {
      return this.f2742;
   }

   public Color getAccentColor() {
      return this.f2743;
   }

   public C213 getIconFont() {
      return this.f2744;
   }

   public boolean isEnabled() {
      return this.f2745;
   }

   public boolean isHovering() {
      return this.f2746;
   }

   public C148 getHoverAnimation() {
      return this.f2747;
   }

   public String getDisabledIcon() {
      return this.f2748;
   }

   public String getEnabledIcon() {
      return this.f2749;
   }

   public void setX(float var1) {
      this.f2740 = var1;
   }

   public void setY(float var1) {
      this.f2741 = var1;
   }

   public void setAlpha(float var1) {
      this.f2742 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f2743 = var1;
   }

   public void setIconFont(C213 var1) {
      this.f2744 = var1;
   }

   public void setEnabled(boolean var1) {
      this.f2745 = var1;
   }

   public void setHovering(boolean var1) {
      this.f2746 = var1;
   }

   public C442(String var1, String var2) {
      this.f2748 = var1;
      this.f2749 = var2;
   }
}
