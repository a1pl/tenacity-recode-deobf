package a.core.render.colors;

import java.util.Random;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public class C177 {
   private C148 f1012;
   private C148 f1013 = new C324(10000, 1.0);
   private float f1014;
   private float f1015;
   private final float f1016;
   private final float f1017;
   private final float f1018;
   private final float f1019;
   private float f1020;
   private final C351 f1021;
   static int seed = 0;

   public C177(ScaledResolution var1, C351 var2) {
      Random var3 = new Random();
      this.f1021 = var2;
      float var4 = var1.getScaledWidth() + var3.nextFloat() * (var1.getScaledWidth() / 2.0F);
      float var5 = var3.nextFloat() * -var1.getScaledHeight();
      this.f1016 = var4 + var4 * (seed * 0.1F);
      this.f1017 = var5 + var5 * (seed * 0.1F);
      this.f1020 = var3.nextFloat() * (var1.getScaledHeight() / 4.0F);
      this.f1018 = var2.getParticleType().equals(C219.BIG) ? 1.5F : 3.0F;
      this.f1019 = var3.nextFloat() * 360.0F;
      seed++;
      if (seed > 7) {
         seed = 0;
      }
   }

   public void draw() {
      if (this.f1012 == null) {
         this.f1012 = new C324(1000, 1.0);
      }

      this.f1013.setDirection(this.f1012.finished(C155.FORWARDS) ? C155.FORWARDS : C155.BACKWARDS);
      float var1 = this.f1021.getDimensions().getFirst().intValue() / 2.0F;
      float var2 = this.f1021.getDimensions().getSecond().intValue() / 2.0F;
      float var3 = this.f1014 + var1 / 2.0F;
      float var4 = this.f1015 + var2 / 2.0F;
      C333.resetColor();
      C333.setAlphaLimit(0.0F);
      C333.color(-1, this.f1012.getOutput().floatValue());
      GlStateManager.enableBlend();
      GL11.glPushMatrix();
      GL11.glTranslatef(var3, var4, 0.0F);
      GL11.glRotatef(this.f1019 * this.f1013.getOutput().floatValue(), 0.0F, 0.0F, 1.0F);
      GL11.glTranslatef(-var3, -var4, 0.0F);
      C333.drawImage(this.f1021.getLocation(), this.f1014, this.f1015, var1, var2);
      GL11.glPopMatrix();
   }

   public C148 getFadeInAnimation() {
      return this.f1012;
   }

   public C148 getRotateAnimation() {
      return this.f1013;
   }

   public float getX() {
      return this.f1014;
   }

   public float getY() {
      return this.f1015;
   }

   public float getInitialX() {
      return this.f1016;
   }

   public float getInitialY() {
      return this.f1017;
   }

   public float getSpeed() {
      return this.f1018;
   }

   public float getRotation() {
      return this.f1019;
   }

   public float getTicks() {
      return this.f1020;
   }

   public C351 getParticleImage() {
      return this.f1021;
   }

   public void setFadeInAnimation(C148 var1) {
      this.f1012 = var1;
   }

   public void setRotateAnimation(C148 var1) {
      this.f1013 = var1;
   }

   public void setX(float var1) {
      this.f1014 = var1;
   }

   public void setY(float var1) {
      this.f1015 = var1;
   }

   public void setTicks(float var1) {
      this.f1020 = var1;
   }
}
