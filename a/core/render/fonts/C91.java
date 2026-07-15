package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;

public class C91 extends C477 {
   private boolean f1071;
   public final List<C91.Particle> particles = new ArrayList<>();
   private final C311 f1072 = new C311();
   private final C456 f1073 = new C456();

   public C91() {
      super("Rise");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      this.setWidth(Math.max(128.0F, tenacityFont20.getStringWidth("Name: " + var4.getName()) + 60.0F));
      this.setHeight(50.0F);
      int var5 = C132.applyOpacity(-1, var3);
      C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 6.0F, new Color(0, 0, 0, (int)(110.0F * var3)));
      int var6 = (int)(var4.hurtTime * 0.35F);
      float var7 = (var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount());
      float var8 = (this.getWidth() - 28.0F) * var7;
      this.f1073.animate(var8, 18);
      C258.startBlend();
      C475.drawGradientLR(var1 + 5.0F, var2 + 40.0F, this.f1073.getOutput(), 5.0F, var3, this.colorWheel.getColor1(), this.colorWheel.getColor2());

      for (C91.Particle var10 : this.particles) {
         var10.x = var1 + 20.0F;
         var10.y = var2 + 20.0F;
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var10.opacity > 4.0F) {
            var10.render2D();
         }
      }

      if (var4 instanceof AbstractClientPlayer) {
         double var13 = -(var4.hurtTime * 23);
         C333.color(C132.applyOpacity(new Color(255, (int)(255.0 + var13), (int)(255.0 + var13)), var3).getRGB());
         this.renderPlayer2D(var1 + 5.0F + var6 / 2.0F, var2 + 5.0F + var6 / 2.0F, 30 - var6, 30 - var6, (AbstractClientPlayer)var4);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      if (this.f1072.hasTimeElapsed(16L, true)) {
         for (C91.Particle var16 : this.particles) {
            var16.updatePosition();
            if (var16.opacity < 1.0F) {
               this.particles.remove(var16);
            }
         }
      }

      double var15 = C42.round((double)(var4.getHealth() + var4.getAbsorptionAmount()), 1);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      tenacityFont18.drawString(String.valueOf(var15), var1 + this.f1073.getOutput() + 8.0F, var2 + 38.0F, var5);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      tenacityFont20.drawString("Name: " + var4.getName(), var1 + 40.0F, var2 + 10.0F, var5);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      tenacityFont20.drawString(
         "Distance: " + C42.round((double)mc.thePlayer.getDistanceToEntity(var4), 1) + " Hurt: " + var4.hurtTime, var1 + 40.0F, var2 + 22.0F, var5
      );
      if (var4.hurtTime == 9 && !this.f1071) {
         for (int var11 = 0; var11 <= 15; var11++) {
            C91.Particle var12 = new C91.Particle();
            var12.init(
               var1 + 20.0F,
               var2 + 20.0F,
               (float)((Math.random() - 0.5) * 2.0 * 1.4),
               (float)((Math.random() - 0.5) * 2.0 * 1.4),
               (float)(Math.random() * 4.0),
               var11 % 2 == 0 ? this.colorWheel.getColor1() : this.colorWheel.getColor2()
            );
            this.particles.add(var12);
         }

         this.f1071 = true;
      }

      if (var4.hurtTime == 8) {
         this.f1071 = false;
      }
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      if (var4) {
         C438.drawGradientRound(
            var1,
            var2,
            this.getWidth(),
            this.getHeight(),
            6.0F,
            C132.applyOpacity(this.colorWheel.getColor1(), var3),
            C132.applyOpacity(this.colorWheel.getColor4(), var3),
            C132.applyOpacity(this.colorWheel.getColor2(), var3),
            C132.applyOpacity(this.colorWheel.getColor3(), var3)
         );
      } else {
         C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 6.0F, C132.applyOpacity(Color.BLACK, var3));
      }
   }

   public static class Particle {
      public float x;
      public float y;
      public float adjustedX;
      public float adjustedY;
      public float deltaX;
      public float deltaY;
      public float size;
      public float opacity;
      public Color color;

      public void render2D() {
         C438.drawRound(
            this.x + this.adjustedX,
            this.y + this.adjustedY,
            this.size,
            this.size,
            this.size / 2.0F - 0.5F,
            C132.applyOpacity(this.color, this.opacity / 255.0F)
         );
      }

      public void updatePosition() {
         for (int var1 = 1; var1 <= 2; var1++) {
            this.adjustedX = this.adjustedX + this.deltaX;
            this.adjustedY = this.adjustedY + this.deltaY;
            this.deltaY = (float)(this.deltaY * 0.97);
            this.deltaX = (float)(this.deltaX * 0.97);
            this.opacity--;
            if (this.opacity < 1.0F) {
               this.opacity = 1.0F;
            }
         }
      }

      public void init(float var1, float var2, float var3, float var4, float var5, Color var6) {
         this.x = var1;
         this.y = var2;
         this.deltaX = var3;
         this.deltaY = var4;
         this.size = var5;
         this.opacity = 254.0F;
         this.color = var6;
      }
   }
}
