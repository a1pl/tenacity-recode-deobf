package a.modules.impl.render;

import java.awt.Color;
import java.util.List;

public class C397 implements C292 {
   private final String f2458;
   private final String f2459;
   private float f2460;
   private float f2461;
   private float f2462;
   private float f2463;
   private float f2464;
   private float f2465 = 1.0F;
   private final C148 f2466 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f2467 = new C324(250, 1.0).setDirection(C155.BACKWARDS);

   public C397(String var1, String var2) {
      this.f2458 = var1;
      this.f2459 = var2;
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      Color var3 = C132.applyOpacity(Color.WHITE, this.f2464);
      boolean var4 = C424.isHovering(this.f2460, this.f2461, this.f2462, this.f2463, var1, var2);
      this.f2467.setDirection(var4 ? C155.FORWARDS : C155.BACKWARDS);
      this.f2467.setDuration(var4 ? 200 : 400);
      float var5 = 0.0F;
      if (!this.f2466.isDone() || this.f2466.finished(C155.FORWARDS)) {
         float var7 = this.f2466.getOutput().floatValue();
         List var8 = tenacityFont16.getWrappedLines(this.f2459, this.f2460 + 5.0F, this.f2462 - 5.0F, 3.0F);
         float var10 = var8.size() * (tenacityFont16.getHeight() + 3.0F) + 4.0F;
         float var11 = this.f2463 + var10 + 6.0F;
         C333.scissorStart(this.f2460 - 1.0F, this.f2461 + 5.0F, this.f2462 + 2.0F, var11 - 5.0F);
         float var12 = this.f2461 + this.f2463 + 3.0F - (3.0F + var10) * (1.0F - var7);
         C438.drawRound(this.f2460, var12, this.f2462, var10, 5.0F, C132.tripleColor(55, this.f2464));

         for (String var14 : var8) {
            tenacityFont16.drawString(var14, this.f2460 + 3.0F, var12 + 3.5F, var3);
            var12 += tenacityFont16.getHeight() + 3.0F;
         }

         C333.scissorEnd();
         var5 = (var10 + 3.0F) * var7 / this.f2463;
      }

      int var6 = (int)(5.0F * this.f2467.getOutput().floatValue());
      C438.drawRound(this.f2460, this.f2461, this.f2462, this.f2463, 5.0F, C132.tripleColor(37 + var6, this.f2464));
      tenacityBoldFont18.drawString(this.f2458, this.f2460 + 5.0F, this.f2461 + tenacityBoldFont18.getMiddleOfBox(this.f2463), var3);
      float var15 = this.f2460 + this.f2462 - (iconFont20.getStringWidth("z") + 5.0F);
      float var16 = this.f2461 + iconFont20.getMiddleOfBox(this.f2463) + 1.0F;
      C333.rotateStart(var15, var16, iconFont20.getStringWidth("z"), iconFont20.getHeight(), 180.0F * this.f2466.getOutput().floatValue());
      iconFont20.drawString("z", var15, var16, var3);
      C333.rotateEnd();
      this.f2465 = 1.0F + var5;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (C424.isHovering(this.f2460, this.f2461, this.f2462, this.f2463, var1, var2) && var3 == 1) {
         this.f2466.changeDirection();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public String getQuestion() {
      return this.f2458;
   }

   public String getAnswer() {
      return this.f2459;
   }

   public float getX() {
      return this.f2460;
   }

   public float getY() {
      return this.f2461;
   }

   public float getWidth() {
      return this.f2462;
   }

   public float getHeight() {
      return this.f2463;
   }

   public float getAlpha() {
      return this.f2464;
   }

   public float getCount() {
      return this.f2465;
   }

   public C148 getOpenAnimation() {
      return this.f2466;
   }

   public C148 getHoverAnimation() {
      return this.f2467;
   }

   public void setX(float var1) {
      this.f2460 = var1;
   }

   public void setY(float var1) {
      this.f2461 = var1;
   }

   public void setWidth(float var1) {
      this.f2462 = var1;
   }

   public void setHeight(float var1) {
      this.f2463 = var1;
   }

   public void setAlpha(float var1) {
      this.f2464 = var1;
   }

   public void setCount(float var1) {
      this.f2465 = var1;
   }
}
