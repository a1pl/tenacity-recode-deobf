package a.modules.impl.render;

import java.awt.Color;

public class C30 implements C292 {
   private float f138;
   private float f139;
   private float f140;
   public Color accentColor;
   public Color textColor = new Color(191, 191, 191);
   private Runnable f141;
   private boolean f142 = true;
   private C213 f143 = iconFont16;
   private final C148 f144 = new C324(250, 1.0);
   private String f145;
   private C24 f146;

   public C30(String var1) {
      this.f145 = var1;
   }

   public C30(String var1, String var2) {
      this.f145 = var1;
      this.f146 = new C24(var2);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      float var3 = this.f143.getStringWidth(this.f145);
      float var4 = this.f143.getHeight();
      boolean var5 = C165.isHovering(this.f138 - 3.0F, this.f139 - 3.0F, var3 + 6.0F, var4 + 6.0F, var1, var2);
      this.f144.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
      Color var6 = C132.interpolateColorC(this.textColor, this.accentColor, this.f144.getOutput().floatValue());
      this.f143.drawString(this.f145, this.f138, this.f139, C132.applyOpacity(var6, this.f140));
      if (this.f146 != null) {
         C359.INSTANCE.getSideGui().addTooltip(this.f146);
         this.f146.setHovering(var5);
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C165.isHovering(this.f138 - 3.0F, this.f139 - 3.0F, iconFont16.getStringWidth(this.f145) + 6.0F, iconFont16.getHeight() + 6, var1, var2);
      if (this.f142 && var3 == 0 && var4 && this.f141 != null) {
         this.f141.run();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public float getWidth() {
      return this.f143.getStringWidth(this.f145);
   }

   public float getHeight() {
      return this.f143.getHeight();
   }

   public void setTooltip(String var1) {
      if (this.f146 == null) {
         this.f146 = new C24(var1);
      } else {
         this.f146.setTip(var1);
      }
   }

   public void setX(float var1) {
      this.f138 = var1;
   }

   public void setY(float var1) {
      this.f139 = var1;
   }

   public void setAlpha(float var1) {
      this.f140 = var1;
   }

   public void setAccentColor(Color var1) {
      this.accentColor = var1;
   }

   public void setTextColor(Color var1) {
      this.textColor = var1;
   }

   public void setClickAction(Runnable var1) {
      this.f141 = var1;
   }

   public void setClickable(boolean var1) {
      this.f142 = var1;
   }

   public void setIconFont(C213 var1) {
      this.f143 = var1;
   }

   public void setIcon(String var1) {
      this.f145 = var1;
   }

   public float getX() {
      return this.f138;
   }

   public float getY() {
      return this.f139;
   }

   public float getAlpha() {
      return this.f140;
   }

   public String getIcon() {
      return this.f145;
   }
}
