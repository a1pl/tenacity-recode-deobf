package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class C314 extends C72 {
   private static final C60 f1857 = new C60("Radius", 2.5, 10.0, 1.0, 0.25);
   private boolean f1858 = false;
   private final List<C314.Circle> f1859 = new ArrayList<>();
   private final List<C314.Circle> f1860 = new ArrayList<>();

   public C314() {
      super("JumpCircle", C16.RENDER, "Draws a circle when you land on the ground.");
      this.addSettings(f1857);
   }

   @Override
   public void onMotionEvent(C108 var1) {
      if (var1.isPre()) {
         if (!var1.isOnGround()) {
            this.f1858 = true;
         } else if (var1.isOnGround() && this.f1858) {
            this.f1859.add(new C314.Circle(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
            this.f1858 = false;
         }
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      for (C314.Circle var3 : this.f1859) {
         var3.drawCircle();
         if (var3.f2951 != null && var3.f2951.finished(C155.BACKWARDS)) {
            this.f1860.add(var3);
         }
      }

      for (C314.Circle var5 : this.f1860) {
         this.f1859.remove(var5);
      }
   }

   private static class Circle {
      private final float f2947;
      private final float f2948;
      private final float f2949;
      private final C148 f2950;
      private final C148 f2951;

      public Circle(double var1, double var3, double var5) {
         this.f2947 = (float)var1;
         this.f2948 = (float)var3;
         this.f2949 = (float)var5;
         this.f2951 = new C324(600, 1.0);
         this.f2950 = new C324(1000, C314.f1857.getValue());
      }

      public void drawCircle() {
         C179 var1 = C296.getClientColors();
         if (this.f2950.getOutput() > C314.f1857.getValue() * 0.7F) {
            this.f2951.setDirection(C155.BACKWARDS);
         }

         GL11.glPushMatrix();
         C333.setAlphaLimit(0.0F);
         float var2 = this.f2950.getOutput().floatValue();
         float var3 = this.f2951.getOutput().floatValue();
         C258.setup2DRendering();
         GL11.glDisable(2929);
         GL11.glDepthMask(false);
         GL11.glShadeModel(7425);
         double var4 = MathHelper.PI2;
         double var6 = this.f2947 - C387.mc.getRenderManager().renderPosX;
         double var8 = this.f2948 - C387.mc.getRenderManager().renderPosY;
         double var10 = this.f2949 - C387.mc.getRenderManager().renderPosZ;
         GL11.glBegin(5);
         int var12 = ((Color)var1.getSecond()).getRGB();
         int var13 = ((Color)var1.getFirst()).getRGB();
         float var14 = (float)Math.max(0.0, var2 - 0.3F * (var2 / this.f2950.getEndPoint()));

         for (int var15 = 0; var15 <= 90; var15++) {
            float var16 = (float)Math.sin(var15 * 4 * (MathHelper.PI / 180.0F));
            int var17 = C132.interpolateColor(var12, var13, Math.abs(var16));
            C333.color(var17, var3 * 0.6F);
            GL11.glVertex3d(var6 + var2 * Math.cos(var15 * var4 / 45.0), var8, var10 + var2 * Math.sin(var15 * var4 / 45.0));
            C333.color(var17, var3 * 0.15F);
            GL11.glVertex3d(var6 + var14 * Math.cos(var15 * var4 / 45.0), var8, var10 + var14 * Math.sin(var15 * var4 / 45.0));
         }

         GL11.glEnd();
         GL11.glShadeModel(7424);
         GL11.glDepthMask(true);
         GL11.glEnable(2929);
         C258.end2DRendering();
         GL11.glPopMatrix();
         C333.resetColor();
         C333.color(-1);
      }
   }
}
