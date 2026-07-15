package a.modules.impl.render;

import java.awt.Color;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.util.vector.Vector4f;

public class C0 extends C72 {
   private final C52 f0 = new C52(
      "Mode", "Tenacity", "Tenacity", "Old Tenacity", "Rise", "Exhibition", "Auto-Dox", "Akrien", "Astolfo", "Novoline", "Opal", "New Tenacity", "OldNovoline"
   );
   private final C295 f1 = new C295("Track Target", false);
   private final C52 f2 = new C52("Tracking Mode", "Middle", "Middle", "Top", "Left", "Right");
   public static boolean renderLayers = true;
   private final C411 f3 = new C411();
   private EntityLivingBase f4;
   private final C336 f5 = C359.INSTANCE.createDrag(this, "targetHud", 300.0F, 300.0F);
   private final C148 f6 = new C324(175, 0.5);
   private C86 f7;
   private Vector4f f8;

   public C0() {
      super("TargetHUD", C16.RENDER, "Displays info about the KillAura target");
      this.f2.addParent(this.f1, C381.BOOLEAN_CONDITION);
      this.addSettings(this.f0, this.f1, this.f2, this.f3.createModeSetting("Color Mode", "Dark"), this.f3.getColorSetting());
      C477.init();
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      if (this.f1.isEnabled() && this.f4 != null) {
         for (Entity var3 : mc.theWorld.loadedEntityList) {
            if (var3 instanceof EntityLivingBase) {
               EntityLivingBase var4 = (EntityLivingBase)var3;
               if (this.f4.equals(var4)) {
                  this.f8 = C169.getEntityPositionsOn2D(var3);
               }
            }
         }
      }
   }

   @Override
   public void onPreRenderEvent(C322 var1) {
      C477 var2 = C477.get(this.f0.getMode());
      this.f5.setWidth(var2.getWidth());
      this.f5.setHeight(var2.getHeight());
      if (this.f7 == null) {
         this.f7 = (C86)C359.INSTANCE.getModuleCollection().get(C86.class);
      }

      C328 var3 = C477.get(C328.class);
      if (!(mc.currentScreen instanceof GuiChat)) {
         if (!this.f7.isEnabled()) {
            this.f6.setDirection(C155.BACKWARDS);
            if (this.f6.finished(C155.BACKWARDS)) {
               var3.doxMap.clear();
            }
         }

         if (this.f4 == null && C86.target != null) {
            this.f4 = C86.target;
            this.f6.setDirection(C155.FORWARDS);
            if (!var3.doxMap.containsKey(this.f4)) {
               var3.doxMap.put(this.f4, new C59(this.f4));
            }
         } else if (C86.target == null || this.f4 != C86.target) {
            this.f6.setDirection(C155.BACKWARDS);
         }

         if (this.f6.finished(C155.BACKWARDS)) {
            C477.get(C91.class).particles.clear();
            this.f4 = null;
         }
      } else {
         this.f6.setDirection(C155.FORWARDS);
         this.f4 = mc.thePlayer;
         if (!var3.doxMap.containsKey(this.f4)) {
            var3.doxMap.put(this.f4, var3.thePlayerDox);
         }
      }

      if (this.f4 != null) {
         this.f3.setColorsForMode("Dark", C132.brighter(new Color(30, 30, 30), 0.65F));
         this.f3.setColors();
         var2.setColorWheel(this.f3);
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      this.setSuffix(this.f0.getMode());
      boolean var2 = this.f1.isEnabled() && this.f8 != null && this.f4 != mc.thePlayer;
      C477 var3 = C477.get(this.f0.getMode());
      if (this.f4 != null) {
         float var4 = 1.0F;
         float var5 = this.f5.getX();
         float var6 = this.f5.getY();
         if (var2) {
            float var7 = (this.f8.getZ() - this.f8.getX()) * 1.4F;
            var4 = Math.min(1.0F, var7 / var3.getWidth());
            C179 var8 = this.m0();
            var5 = (Float)var8.getFirst();
            var6 = (Float)var8.getSecond();
         }

         C333.scaleStart(var5 + this.f5.getWidth() / 2.0F, var6 + this.f5.getHeight() / 2.0F, (float)(0.5 + this.f6.getOutput().floatValue()) * var4);
         float var9 = Math.min(1.0F, this.f6.getOutput().floatValue() * 2.0F);
         var3.render(var5, var6, var9, this.f4);
         C333.scaleEnd();
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      float var2 = this.f5.getX();
      float var3 = this.f5.getY();
      float var4 = 1.0F;
      C477 var5 = C477.get(this.f0.getMode());
      if (this.f1.isEnabled() && this.f8 != null && this.f4 != mc.thePlayer) {
         C179 var6 = this.m0();
         var2 = (Float)var6.getFirst();
         var3 = (Float)var6.getSecond();
         float var7 = (this.f8.getZ() - this.f8.getX()) * 1.4F;
         var4 = Math.min(1.0F, var7 / var5.getWidth());
      }

      if (this.f4 != null) {
         boolean var8 = var1.getBloomOptions().getSetting("TargetHud").isEnabled();
         C333.scaleStart(var2 + this.f5.getWidth() / 2.0F, var3 + this.f5.getHeight() / 2.0F, (float)(0.5 + this.f6.getOutput().floatValue()) * var4);
         float var9 = Math.min(1.0F, this.f6.getOutput().floatValue() * 2.0F);
         var5.renderEffects(var2, var3, var9, var8);
         C333.scaleEnd();
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.f4 = null;
   }

   private C179<Float, Float> m0() {
      new ScaledResolution(mc);
      float var2 = this.f5.getWidth();
      float var3 = this.f5.getHeight();
      float var4 = this.f8.getX();
      float var5 = this.f8.getY();
      float var6 = this.f8.getZ() - this.f8.getX();
      float var7 = this.f8.getW() - this.f8.getY();
      float var8 = var4 + var6 / 2.0F - var2 / 2.0F;
      float var9 = var5 + var7 / 2.0F - var3 / 2.0F;
      String var10 = this.f2.getMode();
      switch (var10) {
         case "Middle":
            return C179.of(var8, var9);
         case "Top":
            return C179.of(var8, var5 - (var3 / 2.0F + var3 / 4.0F));
         case "Left":
            return C179.of(var4 - (var2 / 2.0F + var2 / 4.0F), var9);
         default:
            return C179.of(var4 + var6 - var2 / 4.0F, var9);
      }
   }
}
