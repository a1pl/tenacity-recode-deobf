package a.core.render.colors;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL20;

public class C317 implements C387 {
   private static final C449 f1911 = new C449("Tenacity/Shaders/gaussian.frag");
   private static Framebuffer f1912 = new Framebuffer(1, 1, false);

   private static void m1961(float var0, float var1, float var2) {
      f1911.setUniformi("textureIn", 0);
      f1911.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
      f1911.setUniformf("direction", var0, var1);
      f1911.setUniformf("radius", var2);
      FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

      for (int var4 = 0; var4 <= var2; var4++) {
         var3.put(C42.calculateGaussianValue(var4, var2 / 2.0F));
      }

      ((Buffer)var3).rewind();
      GL20.glUniform1(f1911.getUniform("weights"), var3);
   }

   public static void startBlur() {
      C414.initStencilToWrite();
   }

   public static void endBlur(float var0, float var1) {
      C414.readStencilBuffer(1);
      f1912 = C333.createFrameBuffer(f1912);
      f1912.framebufferClear();
      f1912.bindFramebuffer(false);
      f1911.init();

      try {
         m1961(var1, 0.0F, var0);
         C333.bindTexture(mc.getFramebuffer().framebufferTexture);
         C449.drawQuads();
         f1912.unbindFramebuffer();
      } finally {
         f1911.unload();
      }

      mc.getFramebuffer().bindFramebuffer(false);
      f1911.init();

      try {
         m1961(0.0F, var1, var0);
         C333.bindTexture(f1912.framebufferTexture);
         C449.drawQuads();
      } finally {
         f1911.unload();
      }

      C414.uninitStencilBuffer();
      C333.resetColor();
      GlStateManager.bindTexture(0);
   }
}
