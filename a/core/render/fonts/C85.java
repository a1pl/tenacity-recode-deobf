package a.core.render.fonts;

import java.awt.Color;

public class C85 implements C292 {
   private float f454;
   private float f455;
   private float f456;
   private boolean f457;
   private final String f458;
   private boolean f459;
   private final float f460 = 10.0F;
   private final C148 f461 = new C324(250, 1.0);

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      int var3 = C132.applyOpacity(-1, this.f456);
      tenacityFont16.drawString(
         this.f458, this.f454 - (tenacityFont16.getStringWidth(this.f458) + 5.0F), this.f455 + tenacityFont16.getMiddleOfBox(10.0F), var3
      );
      this.f461.setDirection(this.f457 ? C155.FORWARDS : C155.BACKWARDS);
      float var4 = this.f461.getOutput().floatValue();
      Color var5 = C132.interpolateColorC(C132.tripleColor(64), C359.INSTANCE.getSideGui().getGreenEnabledColor(), var4);
      C438.drawRound(this.f454, this.f455, 10.0F, 10.0F, 4.75F, var5);
      if (this.f457 || !this.f461.isDone()) {
         C333.scaleStart(this.f454 + this.getWH() / 2.0F, this.f455 + this.getWH() / 2.0F, var4);
         iconFont16.drawString("o", this.f454 + 1.0F, this.f455 + 3.5F, C132.applyOpacity(var3, var4));
         C333.scaleEnd();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (var3 == 0) {
         if (this.f459 && C424.isHovering(this.f454, this.f455, 10.0F, 10.0F, var1, var2)) {
            this.f457 = !this.f457;
         } else if (C165.isHovering(this.f454, this.f455, 10.0F, 10.0F, var1, var2)) {
            this.f457 = !this.f457;
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public float getActualX() {
      return this.f454 - (tenacityFont16.getStringWidth(this.f458) + 5.0F);
   }

   public boolean isEnabled() {
      return this.f457;
   }

   public String getName() {
      return this.f458;
   }

   public boolean isBypass() {
      return this.f459;
   }

   public float getWH() {
      return 10.0F;
   }

   public C148 getToggleAnimation() {
      return this.f461;
   }

   public void setEnabled(boolean var1) {
      this.f457 = var1;
   }

   public void setBypass(boolean var1) {
      this.f459 = var1;
   }

   public C85(String var1) {
      this.f458 = var1;
   }

   public float getX() {
      return this.f454;
   }

   public float getY() {
      return this.f455;
   }

   public float getAlpha() {
      return this.f456;
   }

   public void setX(float var1) {
      this.f454 = var1;
   }

   public void setY(float var1) {
      this.f455 = var1;
   }

   public void setAlpha(float var1) {
      this.f456 = var1;
   }
}
