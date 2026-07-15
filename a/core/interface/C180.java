package a.core.interface;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import org.lwjgl.opengl.GL11;

public class C180 implements C387 {
   public static C449 kawaseDown = new C449("kawaseDownBloom");
   public static C449 kawaseUp = new C449("kawaseUpBloom");
   public static Framebuffer framebuffer = new Framebuffer(1, 1, true);
   private static int f1029;
   private static final List<Framebuffer> f1030 = new ArrayList<>();

   private static void m927(float param0) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: getstatic a/C180.f1030 Ljava/util/List;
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
         // Corpseflower: 27: getstatic a/C180.f1030 Ljava/util/List;
         // Corpseflower: 2a: invokeinterface java/util/List.clear ()V 1
         // Corpseflower: 2f: getstatic a/C180.f1030 Ljava/util/List;
         // Corpseflower: 3f: aconst_null
         // Corpseflower: 42: bipush 1
         // Corpseflower: 43: invokestatic a/C333.createFrameBuffer (Lnet/minecraft/client/shader/Framebuffer;Z)Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 44: dup
         // Corpseflower: 47: putstatic a/C180.framebuffer Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 48: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 4b: pop
         // Corpseflower: 50: bipush 1
         // Corpseflower: 51: istore 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_12:
         // Corpseflower: 53: iload 1
         // Corpseflower: 54: i2f
         // Corpseflower: 55: fload 0
         // Corpseflower: 56: fcmpg
         // Corpseflower: 57: ifgt bd
         // Corpseflower: targets: block_14, block_13
      // Corpseflower: block_13:
         // Corpseflower: 5a: new net/minecraft/client/shader/Framebuffer
         // Corpseflower: 5d: dup
         // Corpseflower: 5e: getstatic a/C180.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 61: getfield net/minecraft/client/Minecraft.displayWidth I
         // Corpseflower: 64: i2d
         // Corpseflower: 65: ldc2_w 2.0
         // Corpseflower: 68: iload 1
         // Corpseflower: 69: i2d
         // Corpseflower: 6a: invokestatic java/lang/Math.pow (DD)D
         // Corpseflower: 6d: ddiv
         // Corpseflower: 6e: d2i
         // Corpseflower: 6f: getstatic a/C180.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 72: getfield net/minecraft/client/Minecraft.displayHeight I
         // Corpseflower: 75: i2d
         // Corpseflower: 76: ldc2_w 2.0
         // Corpseflower: 79: iload 1
         // Corpseflower: 7a: i2d
         // Corpseflower: 7b: invokestatic java/lang/Math.pow (DD)D
         // Corpseflower: 7e: ddiv
         // Corpseflower: 7f: d2i
         // Corpseflower: 80: bipush 1
         // Corpseflower: 81: invokespecial net/minecraft/client/shader/Framebuffer.<init> (IIZ)V
         // Corpseflower: 84: astore 2
         // Corpseflower: 85: aload 2
         // Corpseflower: 86: sipush 9729
         // Corpseflower: 89: invokevirtual net/minecraft/client/shader/Framebuffer.setFramebufferFilter (I)V
         // Corpseflower: 8c: aload 2
         // Corpseflower: 8d: getfield net/minecraft/client/shader/Framebuffer.framebufferTexture I
         // Corpseflower: 90: invokestatic net/minecraft/client/renderer/GlStateManager.bindTexture (I)V
         // Corpseflower: 93: sipush 3553
         // Corpseflower: 96: sipush 10242
         // Corpseflower: 99: ldc 33648
         // Corpseflower: 9b: invokestatic org/lwjgl/opengl/GL11.glTexParameteri (III)V
         // Corpseflower: 9e: sipush 3553
         // Corpseflower: a1: sipush 10243
         // Corpseflower: a4: ldc 33648
         // Corpseflower: a6: invokestatic org/lwjgl/opengl/GL11.glTexParameteri (III)V
         // Corpseflower: a9: bipush 0
         // Corpseflower: aa: invokestatic net/minecraft/client/renderer/GlStateManager.bindTexture (I)V
         // Corpseflower: ad: getstatic a/C180.f1030 Ljava/util/List;
         // Corpseflower: b0: aload 2
         // Corpseflower: b1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: b6: pop
         // Corpseflower: b7: iinc 1 1
         // Corpseflower: targets: block_12
      // Corpseflower: block_14:
         // Corpseflower: bd: return
         // Corpseflower: targets: exit
      // Corpseflower: block_16:
         // Corpseflower: 23: pop
         // Corpseflower: targets: block_2
      // Corpseflower: block_17:
         // Corpseflower: 32: astore 4
         // Corpseflower: 34: getstatic a/C180.f1030 Ljava/util/List;
         // Corpseflower: 37: invokeinterface java/util/List.clear ()V 1
         // Corpseflower: 3c: aload 4
         // Corpseflower: 3e: athrow
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   public static void renderBlur(int var0, int var1, int var2) {
      if (f1029 != var1 || framebuffer.framebufferWidth != mc.displayWidth || framebuffer.framebufferHeight != mc.displayHeight) {
         m927(var1);
         f1029 = var1;
      }

      C333.setAlphaLimit(0.0F);
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(1, 1);
      GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
      m928(f1030.get(1), var0, kawaseDown, var2);

      for (int var3 = 1; var3 < var1; var3++) {
         m928(f1030.get(var3 + 1), f1030.get(var3).framebufferTexture, kawaseDown, var2);
      }

      for (int var7 = var1; var7 > 1; var7--) {
         m928(f1030.get(var7 - 1), f1030.get(var7).framebufferTexture, kawaseUp, var2);
      }

      Framebuffer var8 = f1030.get(0);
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
         GlStateManager.setActiveTexture(34000);
         C333.bindTexture(var0);
         GlStateManager.setActiveTexture(33984);
         C333.bindTexture(f1030.get(1).framebufferTexture);
         C449.drawQuads();
      } finally {
         kawaseUp.unload();
      }

      GlStateManager.clearColor(0.0F, 0.0F, 0.0F, 0.0F);
      mc.getFramebuffer().bindFramebuffer(false);
      C333.bindTexture(f1030.get(0).framebufferTexture);
      C333.setAlphaLimit(0.0F);
      C258.startBlend();
      C449.drawQuads();
      GlStateManager.bindTexture(0);
      C333.setAlphaLimit(0.0F);
      C258.startBlend();
   }

   private static void m928(Framebuffer var0, int var1, C449 var2, float var3) {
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
