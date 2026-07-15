package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;

public final class C284 extends C72 {
   private final C52 f1678 = new C52("Mode", "Rise", "Rise", "Line");
   private final C60 f1679 = new C60("Particle Amount", 15.0, 500.0, 1.0, 1.0);
   private final C295 f1680 = new C295("Walls", true);
   private final C52 f1681 = new C52("Color Mode", "Sync", "Sync", "Custom");
   private final C96 f1682 = new C96("Color", Color.WHITE);
   private final List<Vec3> f1683 = new ArrayList<>();

   public C284() {
      super("Breadcrumbs", C16.RENDER, "shows where you've walked");
      this.f1682.addParent(this.f1681, var0 -> var0.is("Custom"));
      this.f1680.addParent(this.f1678, var0 -> var0.getMode().equals("Rise"));
      this.addSettings(this.f1678, this.f1679, this.f1680, this.f1681, this.f1682);
   }

   @Override
   public void onMotionEvent(C108 var1) {
      if (var1.isPre()) {
         if (mc.thePlayer.lastTickPosX != mc.thePlayer.posX || mc.thePlayer.lastTickPosY != mc.thePlayer.posY || mc.thePlayer.lastTickPosZ != mc.thePlayer.posZ
            )
          {
            this.f1683.add(new Vec3(mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ));
         }

         while (this.f1683.size() > this.f1679.getValue()) {
            this.f1683.remove(0);
         }
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      int var2 = 0;
      C179 var3 = this.f1681.is("Custom") ? C179.of(this.f1682.getColor(), this.f1682.getAltColor()) : C296.getClientColors();
      String var4 = this.f1678.getMode();
      switch (var4) {
         case "Rise":
            if (this.f1680.isEnabled()) {
               GlStateManager.disableDepth();
            }

            GL11.glEnable(3042);
            GL11.glDisable(3553);
            GL11.glEnable(2848);
            GL11.glBlendFunc(770, 771);

            for (Vec3 var7 : this.f1683) {
               var2++;
               boolean var8 = true;
               double var9 = var7.xCoord - mc.getRenderManager().renderPosX;
               double var11 = var7.yCoord - mc.getRenderManager().renderPosY;
               double var13 = var7.zCoord - mc.getRenderManager().renderPosZ;
               double var15 = mc.thePlayer.getDistance(var7.xCoord, var7.yCoord - 1.0, var7.zCoord);
               int var17 = (int)(var15 * 4.0 + 10.0);
               if (var17 > 350) {
                  var17 = 350;
               }

               if (var2 % 10 != 0 && var15 > 25.0) {
                  var8 = false;
               }

               if (var2 % 3 == 0 && var15 > 15.0) {
                  var8 = false;
               }

               if (var8) {
                  GL11.glPushMatrix();
                  GL11.glTranslated(var9, var11, var13);
                  GL11.glScalef(-0.06F, -0.06F, -0.06F);
                  GL11.glRotated(-mc.getRenderManager().playerViewY, 0.0, 1.0, 0.0);
                  GL11.glRotated(mc.getRenderManager().playerViewX, 1.0, 0.0, 0.0);
                  Color var19 = C132.interpolateColorsBackAndForth(7, 3 + var2 * 20, (Color)var3.getFirst(), (Color)var3.getSecond(), false);
                  if (this.f1681.is("Custom") && this.f1682.isRainbow()) {
                     var19 = this.f1682.getRainbow().getColor(3 + var2 * 20);
                  }

                  C333.drawFilledCircleNoGL(0, -2, 0.7, C132.applyOpacity(var19.getRGB(), 0.6F), var17);
                  if (var15 < 4.0) {
                     C333.drawFilledCircleNoGL(0, -2, 1.4, C132.applyOpacity(var19.getRGB(), 0.25F), var17);
                  }

                  if (var15 < 20.0) {
                     C333.drawFilledCircleNoGL(0, -2, 2.3, C132.applyOpacity(var19.getRGB(), 0.15F), var17);
                  }

                  GL11.glScalef(0.8F, 0.8F, 0.8F);
                  GL11.glPopMatrix();
               }
            }

            GL11.glDisable(2848);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            if (this.f1680.isEnabled()) {
               GlStateManager.enableDepth();
            }

            GL11.glColor3d(255.0, 255.0, 255.0);
            break;
         case "Line":
            this.renderLine(this.f1683, var3);
      }
   }

   @Override
   public void onEnable() {
      this.f1683.clear();
      super.onEnable();
   }

   @Override
   public void onDisable() {
      this.f1683.clear();
      super.onDisable();
   }

   public void renderLine(List<Vec3> var1) {
      this.renderLine(var1, C179.of(Color.WHITE));
   }

   public void renderLine(List<Vec3> var1, C179<Color, Color> var2) {
      GlStateManager.disableDepth();
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.setup2DRendering();
      C258.startBlend();
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      GL11.glShadeModel(7425);
      GL11.glLineWidth(3.0F);
      GL11.glBegin(3);
      boolean var3 = this.f1681.is("Custom") && this.f1682.isRainbow();
      int var4 = 0;
      int var5 = 200;

      for (Vec3 var8 : var1) {
         if (15 > var4) {
            var5 = var4 * 13;
         }

         C333.resetColor();
         if (!var3 && !C296.isRainbowTheme()) {
            C333.color(C132.interpolateColorsBackAndForth(15, var4 * 5, (Color)var2.getFirst(), (Color)var2.getSecond(), false).getRGB(), var5 / 255.0F);
         } else if (var3) {
            C333.color(this.f1682.getRainbow().getColor(var4 * 2).getRGB(), var5 / 255.0F);
         } else {
            C333.color(C296.color1.getRainbow().getColor(var4 * 2).getRGB(), var5 / 255.0F);
         }

         double var9 = var8.xCoord - mc.getRenderManager().renderPosX;
         double var11 = var8.yCoord - mc.getRenderManager().renderPosY;
         double var13 = var8.zCoord - mc.getRenderManager().renderPosZ;
         GL11.glVertex3d(var9, var11, var13);
         var4++;
      }

      GL11.glEnd();
      GL11.glDisable(2848);
      C258.end2DRendering();
      GlStateManager.enableDepth();
   }
}
