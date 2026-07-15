package a.core.render.fonts;

import java.awt.Color;

public class C305 implements C292 {
   private float f1792;
   private float f1793;
   private float f1794;
   private float f1795;
   private float f1796;
   private boolean f1797 = false;
   private final String f1798;
   private boolean f1799 = false;
   private C213 f1800;
   private Color f1801 = C132.tripleColor(55);
   private Runnable f1802;
   private final C148 f1803 = new C324(250, 1.0);

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      boolean var3 = C165.isHovering(this.f1792, this.f1793, this.f1794, this.f1795, var1, var2);
      if (this.f1797) {
         var3 = C424.isHovering(this.f1792, this.f1793, this.f1794, this.f1795, var1, var2);
      }

      this.f1803.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      Color var4 = C132.interpolateColorC(this.f1801, this.f1801.brighter(), this.f1803.getOutput().floatValue());
      C438.drawRound(this.f1792, this.f1793, this.f1794, this.f1795, 5.0F, C132.applyOpacity(var4, this.f1796));
      if (this.f1800 != null) {
         this.f1800
            .drawCenteredString(
               this.f1798, this.f1792 + this.f1794 / 2.0F, this.f1793 + this.f1800.getMiddleOfBox(this.f1795), C132.applyOpacity(-1, this.f1796)
            );
      } else if (this.f1799) {
         tenacityBoldFont18.drawCenteredString(
            this.f1798, this.f1792 + this.f1794 / 2.0F, this.f1793 + tenacityFont18.getMiddleOfBox(this.f1795), C132.applyOpacity(-1, this.f1796)
         );
      } else {
         tenacityFont18.drawCenteredString(
            this.f1798, this.f1792 + this.f1794 / 2.0F, this.f1793 + tenacityFont18.getMiddleOfBox(this.f1795), C132.applyOpacity(-1, this.f1796)
         );
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C165.isHovering(this.f1792, this.f1793, this.f1794, this.f1795, var1, var2);
      if (this.f1797) {
         var4 = C424.isHovering(this.f1792, this.f1793, this.f1794, this.f1795, var1, var2);
      }

      if (var4 && var3 == 0 && this.f1802 != null) {
         this.f1802.run();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void setX(float var1) {
      this.f1792 = var1;
   }

   public void setY(float var1) {
      this.f1793 = var1;
   }

   public void setWidth(float var1) {
      this.f1794 = var1;
   }

   public void setHeight(float var1) {
      this.f1795 = var1;
   }

   public void setAlpha(float var1) {
      this.f1796 = var1;
   }

   public void setBypass(boolean var1) {
      this.f1797 = var1;
   }

   public void setBold(boolean var1) {
      this.f1799 = var1;
   }

   public void setFont(C213 var1) {
      this.f1800 = var1;
   }

   public void setColor(Color var1) {
      this.f1801 = var1;
   }

   public void setClickAction(Runnable var1) {
      this.f1802 = var1;
   }

   public float getX() {
      return this.f1792;
   }

   public float getY() {
      return this.f1793;
   }

   public float getWidth() {
      return this.f1794;
   }

   public float getHeight() {
      return this.f1795;
   }

   public float getAlpha() {
      return this.f1796;
   }

   public boolean isBypass() {
      return this.f1797;
   }

   public String getName() {
      return this.f1798;
   }

   public boolean isBold() {
      return this.f1799;
   }

   public C213 getFont() {
      return this.f1800;
   }

   public Color getColor() {
      return this.f1801;
   }

   public Runnable getClickAction() {
      return this.f1802;
   }

   public C148 getHoverAnimation() {
      return this.f1803;
   }

   public C305(String var1) {
      this.f1798 = var1;
   }
}
