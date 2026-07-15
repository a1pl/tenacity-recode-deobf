package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C156 extends C72 {
   private final C295 f874 = new C295("Play Sound", false);
   private final C52 f875 = new C52("Sound", "Skeet", "Skeet");
   private final C60 f876 = new C60("Volume", 0.75, 1.0, 0.0, 0.05);
   private final C60 f877 = new C60("Spacing", 2.0, 10.0, 1.0, 0.5);
   private final C60 f878 = new C60("Thickness", 2.0, 10.0, 1.0, 0.5);
   private final C60 f879 = new C60("Length", 3.0, 10.0, 2.0, 0.5);
   private final C295 f880 = new C295("Outline", true);
   private final C52 f881 = new C52("Color Mode", "Sync", "Sync", "Custom");
   private final C96 f882 = new C96("Hit Color", new Color(255, 200, 0));
   private final C148 f883 = new C324(200, 1.0);
   private final ResourceLocation f884 = new ResourceLocation("Tenacity/Sounds/skeethit.wav");
   private Entity f885;

   public C156() {
      super("Hitmarkers", C16.RENDER, "Entity attack indicators");
      this.f875.addParent(this.f874, C381.BOOLEAN_CONDITION);
      this.f876.addParent(this.f874, C381.BOOLEAN_CONDITION);
      this.f882.addParent(this.f881, var0 -> var0.is("Custom"));
      this.addSettings(this.f874, this.f875, this.f876, this.f877, this.f878, this.f879, this.f880, this.f881, this.f882);
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      if (this.f883.finished(C155.FORWARDS)) {
         this.f883.changeDirection();
      }

      Color var2 = this.f882.getColor();
      if (this.f881.is("Sync")) {
         var2 = C296.getClientColors().getFirst();
      }

      var2 = C132.applyOpacity(var2, this.f883.getOutput().floatValue());
      if (this.f880.isEnabled()) {
         this.m738(
            this.f877.getValue().floatValue() - 0.25F,
            this.f878.getValue().floatValue() + 1.0F,
            this.f879.getValue().floatValue() + 0.5F,
            C132.applyOpacity(Color.BLACK, this.f883.getOutput().floatValue()).getRGB()
         );
      }

      this.m738(this.f877.getValue().floatValue(), this.f878.getValue().floatValue(), this.f879.getValue().floatValue(), var2.getRGB());
   }

   @Override
   public void onAttackEvent(C286 var1) {
      this.f883.setDirection(C155.FORWARDS);
      if (this.f874.isEnabled()) {
         this.f885 = var1.getTargetEntity();
      }
   }

   @Override
   public void onMotionEvent(C108 var1) {
      if (var1.isPre() && this.f874.isEnabled() && this.f885 != null && this.f885.hurtResistantTime == 19) {
         if (mc.thePlayer.getDistanceToEntity(this.f885) < 10.0F) {
            String var2 = this.f875.getMode();
            byte var3 = -1;
            switch (var2.hashCode()) {
               case 79940188:
                  if (var2.equals("Skeet")) {
                     var3 = 0;
                  }
               default:
                  switch (var3) {
                     case 0:
                        C47.playSound(this.f884, this.f876.getValue().floatValue());
                  }
            }
         }

         this.f885 = null;
      }
   }

   private void m738(float var1, float var2, float var3, int var4) {
      ScaledResolution var5 = new ScaledResolution(mc);
      float var6 = var5.getScaledWidth() / 2.0F;
      float var7 = var5.getScaledHeight() / 2.0F;
      float var8 = var6 - var1;
      float var9 = var7 - var1 - 0.5F;
      this.m739(var8, var9, var8 - var3, var9 - var3, var2, var4);
      float var10 = var6 + var1 + 1.0F;
      float var11 = var7 - var1 - 0.5F;
      this.m739(var10, var11, var10 + var3, var11 - var3, var2, var4);
      float var12 = var6 - var1;
      float var13 = var7 + var1 + 0.5F;
      this.m739(var12, var13, var12 - var3, var13 + var3, var2, var4);
      float var14 = var6 + var1 + 1.0F;
      float var15 = var7 + var1 + 0.5F;
      this.m739(var14, var15, var14 + var3, var15 + var3, var2, var4);
   }

   private void m739(float var1, float var2, float var3, float var4, float var5, int var6) {
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      C258.setup2DRendering();
      GL11.glLineWidth(var5);
      GL11.glEnable(2848);
      GL11.glHint(3154, 4354);
      C333.color(var6);
      GL11.glBegin(3);
      GL11.glVertex2f(var1, var2);
      GL11.glVertex2f(var3, var4);
      GL11.glEnd();
      GL11.glDisable(2848);
      C258.end2DRendering();
   }
}
