package a.core.interface;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL13;

public class C191 implements C387 {
   public static C449 kawaseDown = new C449("kawaseDown");
   public static C449 kawaseUp = new C449("kawaseUp");
   public static Framebuffer framebuffer = new Framebuffer(1, 1, false);
   private static int f1092;
   private static final List<Framebuffer> f1093 = new ArrayList<>();

   public static void setupUniforms(float var0) {
      kawaseDown.setUniformf("offset", var0, var0);
      kawaseUp.setUniformf("offset", var0, var0);
   }

   private static void m948(float param0) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: getstatic a/C191.f1093 Ljava/util/List;
         // Corpseflower: 3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
         // Corpseflower: 8: astore 1
         // Corpseflower: targets: block_2, exception -> block_17
      // Corpseflower: block_2:
         // Corpseflower: 9: aload 1
         // Corpseflower: a: invokeinterface java/util/Iterator.hasNext ()Z 1
         // Corpseflower: f: ifeq 27
         // Corpseflower: targets: block_8, block_3, exception -> block_17
      // Corpseflower: block_3:
         // Corpseflower: 12: aload 1
         // Corpseflower: 13: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // Corpseflower: 18: checkcast net/minecraft/client/shader/Framebuffer
         // Corpseflower: 1b: astore 2
         // Corpseflower: targets: block_4, exception -> block_17
      // Corpseflower: block_4:
         // Corpseflower: 1c: aload 2
         // Corpseflower: 1d: invokevirtual net/minecraft/client/shader/Framebuffer.deleteFramebuffer ()V
         // Corpseflower: targets: block_2, exception -> block_16, exception -> block_17
      // Corpseflower: block_8:
         // Corpseflower: 27: getstatic a/C191.f1093 Ljava/util/List;
         // Corpseflower: 2a: invokeinterface java/util/List.clear ()V 1
         // Corpseflower: 2f: getstatic a/C191.f1093 Ljava/util/List;
         // Corpseflower: 3f: aconst_null
         // Corpseflower: 42: invokestatic a/C333.createFrameBuffer (Lnet/minecraft/client/shader/Framebuffer;)Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 43: dup
         // Corpseflower: 46: putstatic a/C191.framebuffer Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 47: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 4a: pop
         // Corpseflower: 4f: bipush 1
         // Corpseflower: 50: istore 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_12:
         // Corpseflower: 52: iload 1
         // Corpseflower: 53: i2f
         // Corpseflower: 54: fload 0
         // Corpseflower: 55: fcmpg
         // Corpseflower: 56: ifgt bc
         // Corpseflower: targets: block_14, block_13
      // Corpseflower: block_13:
         // Corpseflower: 59: new net/minecraft/client/shader/Framebuffer
         // Corpseflower: 5c: dup
         // Corpseflower: 5d: getstatic a/C191.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 60: getfield net/minecraft/client/Minecraft.displayWidth I
         // Corpseflower: 63: i2d
         // Corpseflower: 64: ldc2_w 2.0
         // Corpseflower: 67: iload 1
         // Corpseflower: 68: i2d
         // Corpseflower: 69: invokestatic java/lang/Math.pow (DD)D
         // Corpseflower: 6c: ddiv
         // Corpseflower: 6d: d2i
         // Corpseflower: 6e: getstatic a/C191.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 71: getfield net/minecraft/client/Minecraft.displayHeight I
         // Corpseflower: 74: i2d
         // Corpseflower: 75: ldc2_w 2.0
         // Corpseflower: 78: iload 1
         // Corpseflower: 79: i2d
         // Corpseflower: 7a: invokestatic java/lang/Math.pow (DD)D
         // Corpseflower: 7d: ddiv
         // Corpseflower: 7e: d2i
         // Corpseflower: 7f: bipush 0
         // Corpseflower: 80: invokespecial net/minecraft/client/shader/Framebuffer.<init> (IIZ)V
         // Corpseflower: 83: astore 2
         // Corpseflower: 84: aload 2
         // Corpseflower: 85: sipush 9729
         // Corpseflower: 88: invokevirtual net/minecraft/client/shader/Framebuffer.setFramebufferFilter (I)V
         // Corpseflower: 8b: aload 2
         // Corpseflower: 8c: getfield net/minecraft/client/shader/Framebuffer.framebufferTexture I
         // Corpseflower: 8f: invokestatic net/minecraft/client/renderer/GlStateManager.bindTexture (I)V
         // Corpseflower: 92: sipush 3553
         // Corpseflower: 95: sipush 10242
         // Corpseflower: 98: ldc 33648
         // Corpseflower: 9a: invokestatic org/lwjgl/opengl/GL11.glTexParameteri (III)V
         // Corpseflower: 9d: sipush 3553
         // Corpseflower: a0: sipush 10243
         // Corpseflower: a3: ldc 33648
         // Corpseflower: a5: invokestatic org/lwjgl/opengl/GL11.glTexParameteri (III)V
         // Corpseflower: a8: bipush 0
         // Corpseflower: a9: invokestatic net/minecraft/client/renderer/GlStateManager.bindTexture (I)V
         // Corpseflower: ac: getstatic a/C191.f1093 Ljava/util/List;
         // Corpseflower: af: aload 2
         // Corpseflower: b0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: b5: pop
         // Corpseflower: b6: iinc 1 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_14:
         // Corpseflower: bc: return
         // Corpseflower: targets: exit
      // Corpseflower: block_16:
         // Corpseflower: 23: pop
         // Corpseflower: targets: block_2
      // Corpseflower: block_17:
         // Corpseflower: 32: astore 4
         // Corpseflower: 34: getstatic a/C191.f1093 Ljava/util/List;
         // Corpseflower: 37: invokeinterface java/util/List.clear ()V 1
         // Corpseflower: 3c: aload 4
         // Corpseflower: 3e: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static void renderBlur(int var0, int var1, int var2) {
      if (f1092 != var1 || framebuffer.framebufferWidth != mc.displayWidth || framebuffer.framebufferHeight != mc.displayHeight) {
         m948(var1);
         f1092 = var1;
      }

      m949(f1093.get(1), mc.getFramebuffer().framebufferTexture, kawaseDown, var2);

      for (int var3 = 1; var3 < var1; var3++) {
         m949(f1093.get(var3 + 1), f1093.get(var3).framebufferTexture, kawaseDown, var2);
      }

      for (int var7 = var1; var7 > 1; var7--) {
         m949(f1093.get(var7 - 1), f1093.get(var7).framebufferTexture, kawaseUp, var2);
      }

      Framebuffer var8 = f1093.get(0);
      var8.framebufferClear();
      var8.bindFramebuffer(false);
      kawaseUp.init();

      try {
         kawaseUp.setUniformf("offset", var2, var2);
         kawaseUp.setUniformi("inTexture", 0);
         kawaseUp.setUniformi("check", 1);
         kawaseUp.setUniformi("textureToCheck", 16);
         kawaseUp.setUniformf("halfpixel", 1.0F / var8.framebufferWidth, 1.0F / var8.framebufferHeight);
         kawaseUp.setUniformf("iResolution", var8.framebufferWidth, var8.framebufferHeight);
         GL13.glActiveTexture(34000);
         C333.bindTexture(var0);
         GL13.glActiveTexture(33984);
         C333.bindTexture(f1093.get(1).framebufferTexture);
         C449.drawQuads();
      } finally {
         kawaseUp.unload();
      }

      mc.getFramebuffer().bindFramebuffer(true);
      C333.bindTexture(f1093.get(0).framebufferTexture);
      C333.setAlphaLimit(0.0F);
      C258.startBlend();
      C449.drawQuads();
      GlStateManager.bindTexture(0);
   }

   private static void m949(Framebuffer var0, int var1, C449 var2, float var3) {
      var0.framebufferClear();
      var0.bindFramebuffer(false);
      var2.init();

      try {
         C333.bindTexture(var1);
         var2.setUniformf("offset", var3, var3);
         var2.setUniformi("inTexture", 0);
         var2.setUniformi("check", 0);
         var2.setUniformf("halfpixel", 1.0F / var0.framebufferWidth, 1.0F / var0.framebufferHeight);
         var2.setUniformf("iResolution", var0.framebufferWidth, var0.framebufferHeight);
         C449.drawQuads();
      } finally {
         var2.unload();
      }
   }
}
