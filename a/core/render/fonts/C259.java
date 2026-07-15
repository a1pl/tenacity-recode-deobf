package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class C259 extends C477 {
   private boolean f1517;
   public final List<C259.Particle> particles = new ArrayList<>();
   private final C311 f1518 = new C311();
   private final C456 f1519 = new C456();
   private final C456 f1520 = new C456();

   public C259() {
      super("New Tenacity");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      double var5 = mc.thePlayer.getHealth() + mc.thePlayer.getAbsorptionAmount();
      double var7 = var4.getHealth() + var4.getAbsorptionAmount();
      double var9 = C42.round(var5 - var7, 1);
      String var11 = (var9 > 0.0 ? "+" : "") + var9;
      int var12 = (int)tenacityFont18.getStringWidth(var11);
      int var13 = (int)(tenacityFont20.getStringWidth("Name: " + var4.getName()) * 0.9);
      int var15 = Math.max(var13 + 45, 126 + var12 + 9);
      this.setWidth(var15);
      this.setHeight(45.0F);
      int var16 = C132.applyOpacity(-1, var3);
      C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 6.0F, new Color(0, 0, 0, (int)(110.0F * var3)));
      int var17 = (int)(var4.hurtTime * 0.32F);
      float var18 = (var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount());
      float var19 = (this.getWidth() - 9.0F) * var18;
      this.f1519.animate(var19, 18);
      this.f1520.animate(var19, 40);
      C258.startBlend();
      if (this.f1520.getOutput() > this.f1519.getOutput()) {
         C438.drawGradientHorizontal(
            var1 + 4.5F,
            var2 + 36.0F,
            this.f1520.getOutput(),
            4.5F,
            2.0F,
            C132.applyOpacity(this.colorWheel.getColor1().darker().darker(), var3 * 0.5F),
            C132.applyOpacity(this.colorWheel.getColor2().darker().darker(), var3 * 0.5F)
         );
      }

      C438.drawGradientHorizontal(
         var1 + 4.5F,
         var2 + 36.0F,
         this.f1519.getOutput(),
         4.5F,
         2.0F,
         C132.applyOpacity(this.colorWheel.getColor1(), var3),
         C132.applyOpacity(this.colorWheel.getColor2(), var3)
      );

      for (C259.Particle var21 : this.particles) {
         var21.x = var1 + 18.0F;
         var21.y = var2 + 18.0F;
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (var21.opacity > 4.0F) {
            var21.render2D();
         }
      }

      if (var4 instanceof AbstractClientPlayer) {
         double var26 = -(var4.hurtTime * 23);
         C333.color(C132.applyOpacity(new Color(255, (int)(255.0 + var26), (int)(255.0 + var26)), var3).getRGB());
         this.renderPlayer2D(var1 + 4.5F + var17 / 2.0F, var2 + 4.5F + var17 / 2.0F, 27 - var17, 27 - var17, (AbstractClientPlayer)var4);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      if (this.f1518.hasTimeElapsed(16L, true)) {
         for (C259.Particle var29 : this.particles) {
            var29.updatePosition();
            if (var29.opacity < 1.0F) {
               this.particles.remove(var29);
            }
         }
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      tenacityFont20.drawString("Name: " + var4.getName(), var1 + 36.0F, var2 + 7.0F, var16);
      GlStateManager.pushMatrix();
      GlStateManager.scale(0.9F, 0.9F, 0.9F);
      RenderHelper.enableGUIStandardItemLighting();
      float var28 = (var1 + 36.0F) / 0.9F;
      float var30 = (var2 + 16.0F) / 0.9F;
      ItemStack var22 = var4.getHeldItem();
      if (var22 != null) {
         mc.getRenderItem().renderItemAndEffectIntoGUI(var22, (int)var28, (int)var30);
         var28 += 18.0F;
      }

      for (int var23 = 3; var23 >= 0; var23--) {
         ItemStack var24 = var4.getEquipmentInSlot(var23 + 1);
         if (var24 != null) {
            mc.getRenderItem().renderItemAndEffectIntoGUI(var24, (int)var28, (int)var30);
            var28 += 18.0F;
         }
      }

      RenderHelper.disableStandardItemLighting();
      GlStateManager.popMatrix();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      int var31 = var9 > 0.0 ? C132.applyOpacity(Color.GREEN, var3).getRGB() : (var9 < 0.0 ? C132.applyOpacity(Color.RED, var3).getRGB() : var16);
      tenacityFont18.drawString(var11, var1 + this.getWidth() - var12 - 4.5F, var2 + 16.5F, var31);
      if (var4.hurtTime == 9 && !this.f1517) {
         for (int var32 = 0; var32 <= 15; var32++) {
            C259.Particle var25 = new C259.Particle();
            var25.init(
               var1 + 18.0F,
               var2 + 18.0F,
               (float)((Math.random() - 0.5) * 2.0 * 1.26),
               (float)((Math.random() - 0.5) * 2.0 * 1.26),
               (float)(Math.random() * 3.6),
               var32 % 2 == 0 ? this.colorWheel.getColor1() : this.colorWheel.getColor2()
            );
            this.particles.add(var25);
         }

         this.f1517 = true;
      }

      if (var4.hurtTime == 8) {
         this.f1517 = false;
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
