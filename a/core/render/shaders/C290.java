package a.core.render.shaders;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;

public class C290 implements C387 {
   public static C449 gaussianBloom = new C449("Tenacity/Shaders/bloom.frag");
   public static Framebuffer framebuffer = new Framebuffer(1, 1, false);

   public static void renderBlur(int var0, int var1, int var2) {
      framebuffer = C333.createFrameBuffer(framebuffer);
      GlStateManager.enableAlpha();
      GlStateManager.alphaFunc(516, 0.0F);
      GlStateManager.enableBlend();
      OpenGlHelper.glBlendFunc(770, 771, 1, 0);
      FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

      for (int var4 = 0; var4 <= var1; var4++) {
         var3.put(C42.calculateGaussianValue(var4, var1));
      }

      ((Buffer)var3).rewind();
      C333.setAlphaLimit(0.0F);
      framebuffer.framebufferClear();
      framebuffer.bindFramebuffer(true);
      gaussianBloom.init();

      try {
         setupUniforms(var1, var2, 0, var3);
         C333.bindTexture(var0);
         C449.drawQuads();
         framebuffer.unbindFramebuffer();
      } finally {
         gaussianBloom.unload();
      }

      mc.getFramebuffer().bindFramebuffer(true);
      gaussianBloom.init();

      try {
         setupUniforms(var1, 0, var2, var3);
         GL13.glActiveTexture(34000);
         C333.bindTexture(var0);
         GL13.glActiveTexture(33984);
         C333.bindTexture(framebuffer.framebufferTexture);
         C449.drawQuads();
      } finally {
         gaussianBloom.unload();
      }

      GlStateManager.alphaFunc(516, 0.1F);
      GlStateManager.enableAlpha();
      GlStateManager.bindTexture(0);
   }

   public static void setupUniforms(int var0, int var1, int var2, FloatBuffer var3) {
      gaussianBloom.setUniformi("inTexture", 0);
      gaussianBloom.setUniformi("textureToCheck", 16);
      gaussianBloom.setUniformf("radius", var0);
      gaussianBloom.setUniformf("texelSize", 1.0F / mc.displayWidth, 1.0F / mc.displayHeight);
      gaussianBloom.setUniformf("direction", var1, var2);
      GL20.glUniform1(gaussianBloom.getUniform("weights"), var3);
   }
}
