package a.core.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;

public class C303 extends C121 {
   private float f1782;
   private float f1783;
   private float f1784;
   private float f1785;
   private float f1786;

   public void setStrafe(float var1) {
      this.f1782 = var1;
   }

   public void setForward(float var1) {
      this.f1783 = var1;
   }

   public void setFriction(float var1) {
      this.f1784 = var1;
   }

   public void setYaw(float var1) {
      this.f1785 = var1;
   }

   public void applyMotion(double var1, float var3) {
      float var4 = 1.0F - var3;
      EntityPlayerSP var5 = Minecraft.getMinecraft().thePlayer;
      var3 = (float)(var3 * 0.91);
      if (var5.onGround) {
         C287.setSpeed(var1);
      } else {
         var5.motionX = var5.getMotionX() * var3;
         var5.motionZ = var5.getMotionZ() * var3;
         this.f1784 = (float)var1 * var4;
      }
   }

   public float getStrafe() {
      return this.f1782;
   }

   public float getForward() {
      return this.f1783;
   }

   public float getFriction() {
      return this.f1784;
   }

   public float getYaw() {
      return this.f1785;
   }

   public float getPitch() {
      return this.f1786;
   }

   public C303(float var1, float var2, float var3, float var4, float var5) {
      this.f1782 = var1;
      this.f1783 = var2;
      this.f1784 = var3;
      this.f1785 = var4;
      this.f1786 = var5;
   }
}
