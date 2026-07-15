package net.minecraft.util;

import java.io.File;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ScreenShotHelper {
   private static final Logger logger = LogManager.getLogger();
   private static final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
   private static IntBuffer pixelBuffer;
   private static int[] pixelValues;

   public static IChatComponent saveScreenshot(File var0, int var1, int var2, Framebuffer var3) {
      return saveScreenshot(var0, (String)null, var1, var2, var3);
   }

   public static IChatComponent saveScreenshot(File param0, String param1, int param2, int param3, Framebuffer param4) {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: new java/io/File
         // Corpseflower: 03: dup
         // Corpseflower: 04: aload 0
         // Corpseflower: 05: ldc "screenshots"
         // Corpseflower: 07: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
         // Corpseflower: 0a: astore 5
         // Corpseflower: 0c: aload 5
         // Corpseflower: 0e: invokevirtual java/io/File.mkdir ()Z
         // Corpseflower: 11: pop
         // Corpseflower: 12: invokestatic net/minecraft/client/Minecraft.getMinecraft ()Lnet/minecraft/client/Minecraft;
         // Corpseflower: 15: astore 6
         // Corpseflower: 17: invokestatic net/minecraft/src/Config.getGameSettings ()Lnet/minecraft/client/settings/GameSettings;
         // Corpseflower: 1a: getfield net/minecraft/client/settings/GameSettings.guiScale I
         // Corpseflower: 1d: istore 7
         // Corpseflower: 1f: new net/minecraft/client/gui/ScaledResolution
         // Corpseflower: 22: dup
         // Corpseflower: 23: aload 6
         // Corpseflower: 25: invokespecial net/minecraft/client/gui/ScaledResolution.<init> (Lnet/minecraft/client/Minecraft;)V
         // Corpseflower: 28: astore 8
         // Corpseflower: 2a: aload 8
         // Corpseflower: 2c: invokevirtual net/minecraft/client/gui/ScaledResolution.getScaleFactor ()I
         // Corpseflower: 2f: istore 9
         // Corpseflower: 31: invokestatic net/minecraft/src/Config.getScreenshotSize ()I
         // Corpseflower: 34: istore 10
         // Corpseflower: 36: invokestatic net/minecraft/client/renderer/OpenGlHelper.isFramebufferEnabled ()Z
         // Corpseflower: 39: ifeq 46
         // Corpseflower: targets: block_4, block_2, exception -> block_33
      // Corpseflower: block_2:
         // Corpseflower: 3c: iload 10
         // Corpseflower: 3e: bipush 1
         // Corpseflower: 3f: if_icmple 46
         // Corpseflower: targets: block_4, block_3
      // Corpseflower: block_3:
         // Corpseflower: 42: bipush 1
         // Corpseflower: targets: block_5
      // Corpseflower: block_4:
         // Corpseflower: 46: bipush 0
         // Corpseflower: targets: block_5
      // Corpseflower: block_5:
         // Corpseflower: 47: istore 11
         // Corpseflower: 49: iload 11
         // Corpseflower: 4b: ifeq 84
         // Corpseflower: targets: block_7, block_6
      // Corpseflower: block_6:
         // Corpseflower: 4e: invokestatic net/minecraft/src/Config.getGameSettings ()Lnet/minecraft/client/settings/GameSettings;
         // Corpseflower: 51: iload 9
         // Corpseflower: 53: iload 10
         // Corpseflower: 55: imul
         // Corpseflower: 56: putfield net/minecraft/client/settings/GameSettings.guiScale I
         // Corpseflower: 59: iload 2
         // Corpseflower: 5a: iload 10
         // Corpseflower: 5c: imul
         // Corpseflower: 5d: iload 3
         // Corpseflower: 5e: iload 10
         // Corpseflower: 60: imul
         // Corpseflower: 61: invokestatic net/minecraft/util/ScreenShotHelper.resize (II)V
         // Corpseflower: 64: invokestatic net/minecraft/client/renderer/GlStateManager.pushMatrix ()V
         // Corpseflower: 67: sipush 16640
         // Corpseflower: 6a: invokestatic net/minecraft/client/renderer/GlStateManager.clear (I)V
         // Corpseflower: 6d: aload 6
         // Corpseflower: 6f: invokevirtual net/minecraft/client/Minecraft.getFramebuffer ()Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 72: bipush 1
         // Corpseflower: 73: invokevirtual net/minecraft/client/shader/Framebuffer.bindFramebuffer (Z)V
         // Corpseflower: 76: aload 6
         // Corpseflower: 78: getfield net/minecraft/client/Minecraft.entityRenderer Lnet/minecraft/client/renderer/EntityRenderer;
         // Corpseflower: 7b: getstatic net/minecraft/src/Config.renderPartialTicks F
         // Corpseflower: 7e: invokestatic java/lang/System.nanoTime ()J
         // Corpseflower: 81: invokevirtual net/minecraft/client/renderer/EntityRenderer.updateCameraAndRender (FJ)V
         // Corpseflower: targets: block_7, exception -> block_39
      // Corpseflower: block_7:
         // Corpseflower: 84: invokestatic net/minecraft/client/renderer/OpenGlHelper.isFramebufferEnabled ()Z
         // Corpseflower: 87: ifeq 96
         // Corpseflower: targets: block_9, block_8, exception -> block_42
      // Corpseflower: block_8:
         // Corpseflower: 8a: aload 4
         // Corpseflower: 8c: getfield net/minecraft/client/shader/Framebuffer.framebufferTextureWidth I
         // Corpseflower: 8f: istore 2
         // Corpseflower: 90: aload 4
         // Corpseflower: 92: getfield net/minecraft/client/shader/Framebuffer.framebufferTextureHeight I
         // Corpseflower: 95: istore 3
         // Corpseflower: targets: block_9, exception -> block_42
      // Corpseflower: block_9:
         // Corpseflower: 96: iload 2
         // Corpseflower: 97: iload 3
         // Corpseflower: 98: imul
         // Corpseflower: 99: istore 12
         // Corpseflower: 9b: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: 9e: ifnull ac
         // Corpseflower: targets: block_11, block_10
      // Corpseflower: block_10:
         // Corpseflower: a1: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: a4: invokevirtual java/nio/IntBuffer.capacity ()I
         // Corpseflower: a7: iload 12
         // Corpseflower: a9: if_icmpge bb
         // Corpseflower: targets: block_12, block_11, exception -> block_40
      // Corpseflower: block_11:
         // Corpseflower: ac: iload 12
         // Corpseflower: ae: invokestatic org/lwjgl/BufferUtils.createIntBuffer (I)Ljava/nio/IntBuffer;
         // Corpseflower: b1: putstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: b4: iload 12
         // Corpseflower: b6: newarray 10
         // Corpseflower: b8: putstatic net/minecraft/util/ScreenShotHelper.pixelValues [I
         // Corpseflower: targets: block_12, exception -> block_37
      // Corpseflower: block_12:
         // Corpseflower: bb: sipush 3333
         // Corpseflower: be: bipush 1
         // Corpseflower: bf: invokestatic org/lwjgl/opengl/GL11.glPixelStorei (II)V
         // Corpseflower: c2: sipush 3317
         // Corpseflower: c5: bipush 1
         // Corpseflower: c6: invokestatic org/lwjgl/opengl/GL11.glPixelStorei (II)V
         // Corpseflower: c9: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: cc: invokevirtual java/nio/IntBuffer.clear ()Ljava/nio/Buffer;
         // Corpseflower: cf: pop
         // Corpseflower: d0: invokestatic net/minecraft/client/renderer/OpenGlHelper.isFramebufferEnabled ()Z
         // Corpseflower: d3: ifeq ef
         // Corpseflower: targets: block_14, block_13, exception -> block_38
      // Corpseflower: block_13:
         // Corpseflower: d6: aload 4
         // Corpseflower: d8: getfield net/minecraft/client/shader/Framebuffer.framebufferTexture I
         // Corpseflower: db: invokestatic net/minecraft/client/renderer/GlStateManager.bindTexture (I)V
         // Corpseflower: de: sipush 3553
         // Corpseflower: e1: bipush 0
         // Corpseflower: e2: ldc 32993
         // Corpseflower: e4: ldc 33639
         // Corpseflower: e6: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: e9: invokestatic org/lwjgl/opengl/GL11.glGetTexImage (IIIILjava/nio/IntBuffer;)V
         // Corpseflower: targets: block_15, exception -> block_38
      // Corpseflower: block_14:
         // Corpseflower: ef: bipush 0
         // Corpseflower: f0: bipush 0
         // Corpseflower: f1: iload 2
         // Corpseflower: f2: iload 3
         // Corpseflower: f3: ldc 32993
         // Corpseflower: f5: ldc 33639
         // Corpseflower: f7: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: fa: invokestatic org/lwjgl/opengl/GL11.glReadPixels (IIIIIILjava/nio/IntBuffer;)V
         // Corpseflower: targets: block_15, exception -> block_38
      // Corpseflower: block_15:
         // Corpseflower: 0fd: getstatic net/minecraft/util/ScreenShotHelper.pixelBuffer Ljava/nio/IntBuffer;
         // Corpseflower: 100: getstatic net/minecraft/util/ScreenShotHelper.pixelValues [I
         // Corpseflower: 103: invokevirtual java/nio/IntBuffer.get ([I)Ljava/nio/IntBuffer;
         // Corpseflower: 106: pop
         // Corpseflower: 107: getstatic net/minecraft/util/ScreenShotHelper.pixelValues [I
         // Corpseflower: 10a: iload 2
         // Corpseflower: 10b: iload 3
         // Corpseflower: 10c: invokestatic net/minecraft/client/renderer/texture/TextureUtil.processPixelValues ([III)V
         // Corpseflower: 10f: invokestatic net/minecraft/client/renderer/OpenGlHelper.isFramebufferEnabled ()Z
         // Corpseflower: 112: ifeq 17b
         // Corpseflower: targets: block_23, block_16, exception -> block_38
      // Corpseflower: block_16:
         // Corpseflower: 115: new java/awt/image/BufferedImage
         // Corpseflower: 118: dup
         // Corpseflower: 119: aload 4
         // Corpseflower: 11b: getfield net/minecraft/client/shader/Framebuffer.framebufferWidth I
         // Corpseflower: 11e: aload 4
         // Corpseflower: 120: getfield net/minecraft/client/shader/Framebuffer.framebufferHeight I
         // Corpseflower: 123: bipush 1
         // Corpseflower: 124: invokespecial java/awt/image/BufferedImage.<init> (III)V
         // Corpseflower: 127: astore 13
         // Corpseflower: 129: aload 4
         // Corpseflower: 12b: getfield net/minecraft/client/shader/Framebuffer.framebufferTextureHeight I
         // Corpseflower: 12e: aload 4
         // Corpseflower: 130: getfield net/minecraft/client/shader/Framebuffer.framebufferHeight I
         // Corpseflower: 133: isub
         // Corpseflower: 134: istore 14
         // Corpseflower: 136: iload 14
         // Corpseflower: 138: istore 15
         // Corpseflower: targets: block_17, exception -> block_38
      // Corpseflower: block_17:
         // Corpseflower: 13a: iload 15
         // Corpseflower: 13c: aload 4
         // Corpseflower: 13e: getfield net/minecraft/client/shader/Framebuffer.framebufferTextureHeight I
         // Corpseflower: 141: if_icmpge 178
         // Corpseflower: targets: block_24, block_18, exception -> block_35
      // Corpseflower: block_18:
         // Corpseflower: 144: bipush 0
         // Corpseflower: 145: istore 16
         // Corpseflower: targets: block_19
      // Corpseflower: block_19:
         // Corpseflower: 147: iload 16
         // Corpseflower: 149: aload 4
         // Corpseflower: 14b: getfield net/minecraft/client/shader/Framebuffer.framebufferWidth I
         // Corpseflower: 14e: if_icmpge 172
         // Corpseflower: targets: block_21, block_20, exception -> block_41
      // Corpseflower: block_20:
         // Corpseflower: 151: aload 13
         // Corpseflower: 153: iload 16
         // Corpseflower: 155: iload 15
         // Corpseflower: 157: iload 14
         // Corpseflower: 159: isub
         // Corpseflower: 15a: getstatic net/minecraft/util/ScreenShotHelper.pixelValues [I
         // Corpseflower: 15d: iload 15
         // Corpseflower: 15f: aload 4
         // Corpseflower: 161: getfield net/minecraft/client/shader/Framebuffer.framebufferTextureWidth I
         // Corpseflower: 164: imul
         // Corpseflower: 165: iload 16
         // Corpseflower: 167: iadd
         // Corpseflower: 168: iaload
         // Corpseflower: 169: invokevirtual java/awt/image/BufferedImage.setRGB (III)V
         // Corpseflower: 16c: iinc 16 1
         // Corpseflower: targets: block_19, exception -> block_41
      // Corpseflower: block_21:
         // Corpseflower: 172: iinc 15 1
         // Corpseflower: targets: block_17
      // Corpseflower: block_23:
         // Corpseflower: 17b: new java/awt/image/BufferedImage
         // Corpseflower: 17e: dup
         // Corpseflower: 17f: iload 2
         // Corpseflower: 180: iload 3
         // Corpseflower: 181: bipush 1
         // Corpseflower: 182: invokespecial java/awt/image/BufferedImage.<init> (III)V
         // Corpseflower: 185: astore 13
         // Corpseflower: 187: aload 13
         // Corpseflower: 189: bipush 0
         // Corpseflower: 18a: bipush 0
         // Corpseflower: 18b: iload 2
         // Corpseflower: 18c: iload 3
         // Corpseflower: 18d: getstatic net/minecraft/util/ScreenShotHelper.pixelValues [I
         // Corpseflower: 190: bipush 0
         // Corpseflower: 191: iload 2
         // Corpseflower: 192: invokevirtual java/awt/image/BufferedImage.setRGB (IIII[III)V
         // Corpseflower: targets: block_24, exception -> block_38
      // Corpseflower: block_24:
         // Corpseflower: 195: iload 11
         // Corpseflower: 197: ifeq 1b2
         // Corpseflower: targets: block_26, block_25
      // Corpseflower: block_25:
         // Corpseflower: 19a: aload 6
         // Corpseflower: 19c: invokevirtual net/minecraft/client/Minecraft.getFramebuffer ()Lnet/minecraft/client/shader/Framebuffer;
         // Corpseflower: 19f: invokevirtual net/minecraft/client/shader/Framebuffer.unbindFramebuffer ()V
         // Corpseflower: 1a2: invokestatic net/minecraft/client/renderer/GlStateManager.popMatrix ()V
         // Corpseflower: 1a5: invokestatic net/minecraft/src/Config.getGameSettings ()Lnet/minecraft/client/settings/GameSettings;
         // Corpseflower: 1a8: iload 7
         // Corpseflower: 1aa: putfield net/minecraft/client/settings/GameSettings.guiScale I
         // Corpseflower: 1ad: iload 2
         // Corpseflower: 1ae: iload 3
         // Corpseflower: 1af: invokestatic net/minecraft/util/ScreenShotHelper.resize (II)V
         // Corpseflower: targets: block_26, exception -> block_43
      // Corpseflower: block_26:
         // Corpseflower: 1b2: aload 1
         // Corpseflower: 1b3: ifnonnull 1c0
         // Corpseflower: targets: block_28, block_27
      // Corpseflower: block_27:
         // Corpseflower: 1b6: aload 5
         // Corpseflower: 1b8: invokestatic net/minecraft/util/ScreenShotHelper.getTimestampedPNGFileForDirectory (Ljava/io/File;)Ljava/io/File;
         // Corpseflower: 1bb: astore 14
         // Corpseflower: targets: block_29, exception -> block_34
      // Corpseflower: block_28:
         // Corpseflower: 1c0: new java/io/File
         // Corpseflower: 1c3: dup
         // Corpseflower: 1c4: aload 5
         // Corpseflower: 1c6: aload 1
         // Corpseflower: 1c7: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
         // Corpseflower: 1ca: astore 14
         // Corpseflower: targets: block_29, exception -> block_36
      // Corpseflower: block_29:
         // Corpseflower: 1cc: aload 14
         // Corpseflower: 1ce: invokevirtual java/io/File.getCanonicalFile ()Ljava/io/File;
         // Corpseflower: 1d1: astore 14
         // Corpseflower: 1d3: aload 13
         // Corpseflower: 1d5: ldc "png"
         // Corpseflower: 1d7: aload 14
         // Corpseflower: 1d9: invokestatic javax/imageio/ImageIO.write (Ljava/awt/image/RenderedImage;Ljava/lang/String;Ljava/io/File;)Z
         // Corpseflower: 1dc: pop
         // Corpseflower: 1dd: new net/minecraft/util/ChatComponentText
         // Corpseflower: 1e0: dup
         // Corpseflower: 1e1: aload 14
         // Corpseflower: 1e3: invokevirtual java/io/File.getName ()Ljava/lang/String;
         // Corpseflower: 1e6: invokespecial net/minecraft/util/ChatComponentText.<init> (Ljava/lang/String;)V
         // Corpseflower: 1e9: astore 15
         // Corpseflower: 1eb: aload 15
         // Corpseflower: 1ed: invokeinterface net/minecraft/util/IChatComponent.getChatStyle ()Lnet/minecraft/util/ChatStyle; 1
         // Corpseflower: 1f2: new net/minecraft/event/ClickEvent
         // Corpseflower: 1f5: dup
         // Corpseflower: 1f6: getstatic net/minecraft/event/ClickEvent$Action.OPEN_FILE Lnet/minecraft/event/ClickEvent$Action;
         // Corpseflower: 1f9: aload 14
         // Corpseflower: 1fb: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
         // Corpseflower: 1fe: invokespecial net/minecraft/event/ClickEvent.<init> (Lnet/minecraft/event/ClickEvent$Action;Ljava/lang/String;)V
         // Corpseflower: 201: invokevirtual net/minecraft/util/ChatStyle.setChatClickEvent (Lnet/minecraft/event/ClickEvent;)Lnet/minecraft/util/ChatStyle;
         // Corpseflower: 204: pop
         // Corpseflower: 205: aload 15
         // Corpseflower: 207: invokeinterface net/minecraft/util/IChatComponent.getChatStyle ()Lnet/minecraft/util/ChatStyle; 1
         // Corpseflower: 20c: bipush 1
         // Corpseflower: 20d: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
         // Corpseflower: 210: invokevirtual net/minecraft/util/ChatStyle.setUnderlined (Ljava/lang/Boolean;)Lnet/minecraft/util/ChatStyle;
         // Corpseflower: 213: pop
         // Corpseflower: 214: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 217: dup
         // Corpseflower: 218: ldc_w "screenshot.success"
         // Corpseflower: 21b: bipush 1
         // Corpseflower: 21c: anewarray 4
         // Corpseflower: 21f: dup
         // Corpseflower: 220: bipush 0
         // Corpseflower: 221: aload 15
         // Corpseflower: 223: aastore
         // Corpseflower: 224: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 227: areturn
         // Corpseflower: targets: exit, exception -> block_33
      // Corpseflower: block_33:
         // Corpseflower: 228: astore 5
         // Corpseflower: 22a: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 22d: ldc_w "Couldn't save screenshot"
         // Corpseflower: 230: aload 5
         // Corpseflower: 232: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 237: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 23a: dup
         // Corpseflower: 23b: ldc_w "screenshot.failure"
         // Corpseflower: 23e: bipush 1
         // Corpseflower: 23f: anewarray 4
         // Corpseflower: 242: dup
         // Corpseflower: 243: bipush 0
         // Corpseflower: 244: aload 5
         // Corpseflower: 246: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 249: aastore
         // Corpseflower: 24a: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 24d: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_34:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_35:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_36:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_37:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_38:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_39:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_40:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_41:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_42:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      // Corpseflower: block_43:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: getstatic net/minecraft/util/ScreenShotHelper.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: ldc_w "Couldn't save screenshot"
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.warn (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: new net/minecraft/util/ChatComponentTranslation
         // Corpseflower: 0: dup
         // Corpseflower: 0: ldc_w "screenshot.failure"
         // Corpseflower: 0: bipush 1
         // Corpseflower: 0: anewarray 4
         // Corpseflower: 0: dup
         // Corpseflower: 0: bipush 0
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
         // Corpseflower: 0: aastore
         // Corpseflower: 0: invokespecial net/minecraft/util/ChatComponentTranslation.<init> (Ljava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 0: areturn
         // Corpseflower: targets: exit
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private static File getTimestampedPNGFileForDirectory(File var0) {
      String var1 = dateFormat.format(new Date()).toString();
      int var2 = 1;

      while (true) {
         File var3 = new File(var0, var1 + (var2 == 1 ? "" : "_" + var2) + ".png");
         if (!var3.exists()) {
            return var3;
         }

         var2++;
      }
   }

   private static void resize(int var0, int var1) {
      Minecraft var2 = Minecraft.getMinecraft();
      var2.displayWidth = Math.max(1, var0);
      var2.displayHeight = Math.max(1, var1);
      if (var2.currentScreen != null) {
         ScaledResolution var3 = new ScaledResolution(var2);
         var2.currentScreen.onResize(var2, var3.getScaledWidth(), var3.getScaledHeight());
      }

      updateFramebufferSize();
   }

   private static void updateFramebufferSize() {
      Minecraft var0 = Minecraft.getMinecraft();
      var0.getFramebuffer().createBindFramebuffer(var0.displayWidth, var0.displayHeight);
      if (var0.entityRenderer != null) {
         var0.entityRenderer.updateShaderGroupSize(var0.displayWidth, var0.displayHeight);
      }
   }
}
