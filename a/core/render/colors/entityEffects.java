package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;

public class C266 extends C72 {
   private final C214 f1543 = new C214("Valid Entities", new C295("Players", true), new C295("Animals", true), new C295("Mobs", true));
   private final C295 f1544 = new C295("Blur", true);
   private final C295 f1545 = new C295("Bloom", true);
   private final C295 f1546 = new C295("Black Bloom", true);
   private Framebuffer f1547 = new Framebuffer(1, 1, false);
   private final List<Entity> f1548 = new ArrayList<>();

   public C266() {
      super("Entity Effects", C16.RENDER, "Very unnecessary blur of entities");
      this.f1546.addParent(this.f1545, C381.BOOLEAN_CONDITION);
      this.addSettings(this.f1543, this.f1544, this.f1545, this.f1546);
   }

   @Override
   public void onEnable() {
      if (C359.INSTANCE.isEnabled(C215.class)) {
         super.onEnable();
      } else {
         C432.post(C134.WARNING, "Error", "Post Processing is not enabled");
         this.toggleSilent();
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      this.f1548.clear();

      for (Entity var3 : mc.theWorld.loadedEntityList) {
         if (this.m1337(var3) && C169.isInView(var3)) {
            this.f1548.add(var3);
         }
      }
   }

   @Override
   public void onRenderModelEvent(C162 var1) {
      if (var1.isPost() && this.f1548.contains(var1.getEntity())) {
         this.f1547.bindFramebuffer(false);
         C333.resetColor();
         GlStateManager.enableCull();
         C203.renderGlint = false;
         var1.drawModel();
         var1.drawLayers();
         C203.renderGlint = true;
         GlStateManager.disableCull();
         mc.getFramebuffer().bindFramebuffer(false);
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      if (var1.isBloom() ? this.f1545.isEnabled() : this.f1544.isEnabled()) {
         C333.setAlphaLimit(0.0F);
         C333.resetColor();
         C258.startBlend();
         if (var1.isBloom() && this.f1546.isEnabled()) {
            C333.color(Color.BLACK.getRGB());
         }

         C333.bindTexture(this.f1547.framebufferTexture);
         C449.drawQuads();
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      this.f1547 = C333.createFrameBuffer(this.f1547);
      this.f1547.framebufferClear();
      mc.getFramebuffer().bindFramebuffer(true);
   }

   private boolean m1337(Entity var1) {
      if (var1.isDead || var1.isInvisible()) {
         return false;
      } else if (this.f1543.getSetting("Players").isEnabled() && var1 instanceof EntityPlayer) {
         return var1 == mc.thePlayer ? mc.gameSettings.thirdPersonView != 0 : !var1.getDisplayName().getUnformattedText().contains("[NPC");
      } else {
         return this.f1543.getSetting("Animals").isEnabled() && var1 instanceof EntityAnimal
            ? true
            : this.f1543.getSetting("mobs").isEnabled() && var1 instanceof EntityMob;
      }
   }
}
