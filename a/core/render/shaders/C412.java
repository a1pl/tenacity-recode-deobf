package a.core.render.shaders;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public final class C412 {
   private final Minecraft f2563 = Minecraft.getMinecraft();
   private Framebuffer f2564;
   private Framebuffer f2565;

   public void render(float var1) {
      if (OpenGlHelper.isFramebufferEnabled()) {
         int var2 = this.f2563.getFramebuffer().framebufferWidth;
         int var3 = this.f2563.getFramebuffer().framebufferHeight;
         this.f2564 = m2653(this.f2564, var2, var3);
         this.f2565 = m2653(this.f2565, var2, var3);
         GlStateManager.matrixMode(5889);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, var2, var3, 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         GlStateManager.translate(0.0F, 0.0F, -2000.0F);
         this.f2565.framebufferClear();
         this.f2565.bindFramebuffer(true);
         OpenGlHelper.glBlendFunc(770, 771, 1, 1);
         GlStateManager.disableLighting();
         GlStateManager.disableFog();
         GlStateManager.disableBlend();
         this.f2563.getFramebuffer().bindFramebufferTexture();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         m2654(var2, var3, 0.0F, 1.0F);
         GlStateManager.enableBlend();
         this.f2564.bindFramebufferTexture();
         GlStateManager.color(1.0F, 1.0F, 1.0F, var1);
         m2654(var2, var3, 1.0F, 0.0F);
         this.f2563.getFramebuffer().bindFramebuffer(true);
         this.f2565.bindFramebufferTexture();
         GlStateManager.color(1.0F, 1.0F, 1.0F, var1 + 1.0F);
         OpenGlHelper.glBlendFunc(770, 771, 1, 771);
         m2654(var2, var3, 0.0F, 1.0F);
         Framebuffer var4 = this.f2564;
         this.f2564 = this.f2565;
         this.f2565 = var4;
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
         GlStateManager.popMatrix();
         GlStateManager.matrixMode(5889);
         GlStateManager.popMatrix();
         GlStateManager.matrixMode(5888);
      }
   }

   public void cleanup() {
      if (this.f2564 != null) {
         this.f2564.deleteFramebuffer();
      }

      if (this.f2565 != null) {
         this.f2565.deleteFramebuffer();
      }

      this.f2564 = null;
      this.f2565 = null;
   }

   private static Framebuffer m2653(Framebuffer var0, int var1, int var2) {
      if (var0 == null) {
         var0 = new Framebuffer(var1, var2, true);
         var0.setFramebufferFilter(9728);
      } else if (var0.framebufferWidth != var1 || var0.framebufferHeight != var2) {
         var0.createBindFramebuffer(var1, var2);
         var0.setFramebufferFilter(9728);
      }

      return var0;
   }

   private static void m2654(float var0, float var1, float var2, float var3) {
      GlStateManager.enableTexture2D();
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      var5.begin(7, DefaultVertexFormats.POSITION_TEX);
      var5.pos(0.0, var1, 0.0).tex(0.0, var3).endVertex();
      var5.pos(var0, var1, 0.0).tex(1.0, var3).endVertex();
      var5.pos(var0, 0.0, 0.0).tex(1.0, var2).endVertex();
      var5.pos(0.0, 0.0, 0.0).tex(0.0, var2).endVertex();
      var4.draw();
   }
}
