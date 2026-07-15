package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class C133 extends C72 {
   private final C295 f743 = new C295("Show in first person", false);
   private final C295 f744 = new C295("All players", false);
   private final C52 f745 = new C52("Color Mode", "Sync", "Sync", "Custom");
   private final C96 f746 = new C96("Color", Color.WHITE);

   public C133() {
      super("ChinaHat", C16.RENDER, "epic hat");
      this.f746.addParent(this.f745, var0 -> var0.is("Custom"));
      this.addSettings(this.f743, this.f744, this.f745, this.f746);
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      if (mc.thePlayer != null && mc.theWorld != null) {
         float var2 = var1.getTicks();
         double var3 = mc.getRenderManager().renderPosX;
         double var5 = mc.getRenderManager().renderPosY;
         double var7 = mc.getRenderManager().renderPosZ;
         GL11.glShadeModel(7425);
         GlStateManager.enableBlend();
         GlStateManager.enableAlpha();
         GlStateManager.disableCull();
         GlStateManager.disableDepth();
         GlStateManager.disableLighting();
         GlStateManager.disableTexture2D();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         OpenGlHelper.glBlendFunc(770, 771, 1, 0);

         for (EntityPlayer var10 : mc.theWorld.playerEntities) {
            boolean var11 = var10 == mc.thePlayer;
            if ((this.f744.isEnabled() || var11)
               && (!var11 || this.f743.isEnabled() || mc.gameSettings.thirdPersonView != 0)
               && !var10.isDead
               && !var10.isInvisible()
               && (var11 || C169.isInView(var10) && mc.thePlayer.canEntityBeSeen(var10))) {
               GL11.glPushMatrix();
               double var12 = var10.lastTickPosX + (var10.posX - var10.lastTickPosX) * var2 - var3;
               double var14 = var10.lastTickPosY + (var10.posY - var10.lastTickPosY) * var2 - var5;
               double var16 = var10.lastTickPosZ + (var10.posZ - var10.lastTickPosZ) * var2 - var7;
               AxisAlignedBB var18 = var10.getEntityBoundingBox();
               boolean var19 = C366.enabled && mc.gameSettings.thirdPersonView != 0;
               double var20 = (var19 ? -C366.getYOffset() : 0.0) + var18.maxY - var18.minY + 0.02;
               double var22 = var18.maxX - var18.minX;
               float var24 = (float)C42.interpolate(var10.prevRotationYawHead, var10.rotationYawHead, var2);
               if (C359.INSTANCE.isEnabled(C86.class) || C359.INSTANCE.isEnabled(C5.class)) {
                  var24 = (float)C42.interpolate(
                     MathHelper.wrapAngleTo180_float(var10.prevRotationYawHead), MathHelper.wrapAngleTo180_float(var10.rotationYawHead), var2
                  );
               }

               float var25 = (float)C42.interpolate(var10.prevRotationPitchHead, var10.rotationPitchHead, var2);
               GL11.glTranslated(0.0, var14 + var20, 0.0);
               GL11.glEnable(2848);
               GL11.glHint(3154, 4354);
               if (var11) {
                  GL11.glRotated(var24, 0.0, -1.0, 0.0);
               }

               GL11.glRotated(var25 / 3.0, 1.0, 0.0, 0.0);
               GL11.glTranslated(0.0, 0.0, var25 / 270.0);
               GL11.glLineWidth(2.0F);
               GL11.glBegin(2);

               for (int var26 = 0; var26 <= 180; var26++) {
                  int var27 = this.m552(var26 * 4, 0.5F).getRGB();
                  C333.color(var27);
                  GL11.glVertex3d(
                     var12 - Math.sin(var26 * MathHelper.PI2 / 90.0F) * var22,
                     -(var10.isSneaking() ? 0.2 : 0.0) - 0.002,
                     var16 + Math.cos(var26 * MathHelper.PI2 / 90.0F) * var22
                  );
               }

               GL11.glEnd();
               GL11.glBegin(6);
               int var29 = this.m552(4, 0.7F).getRGB();
               C333.color(var29);
               GL11.glVertex3d(var12, 0.3 - (var10.isSneaking() ? 0.23 : 0.0), var16);

               for (int var30 = 0; var30 <= 180; var30++) {
                  int var28 = this.m552(var30 * 4, 0.2F).getRGB();
                  C333.color(var28);
                  GL11.glVertex3d(
                     var12 - Math.sin(var30 * MathHelper.PI2 / 90.0F) * var22,
                     -(var10.isSneaking() ? 0.23F : 0.0F),
                     var16 + Math.cos(var30 * MathHelper.PI2 / 90.0F) * var22
                  );
               }

               GL11.glVertex3d(var12, 0.3 - (var10.isSneaking() ? 0.23 : 0.0), var16);
               GL11.glEnd();
               GL11.glPopMatrix();
            }
         }

         C333.resetColor();
         GlStateManager.enableCull();
         GlStateManager.enableDepth();
         GlStateManager.enableTexture2D();
         GlStateManager.disableBlend();
         GL11.glDisable(2848);
         GL11.glShadeModel(7424);
      }
   }

   private Color m552(int var1, float var2) {
      Color var3;
      if (this.f745.is("Custom")) {
         var3 = this.f746.isRainbow() ? this.f746.getRainbow().getColor(var1) : this.f746.getColor();
      } else {
         C179 var4 = C296.getClientColors();
         if (C296.isRainbowTheme()) {
            var3 = C296.color1.getRainbow().getColor(var1);
         } else {
            var3 = C132.interpolateColorsBackAndForth(7, var1, (Color)var4.getFirst(), (Color)var4.getSecond(), false);
         }
      }

      return C132.applyOpacity(var3, var2);
   }
}
