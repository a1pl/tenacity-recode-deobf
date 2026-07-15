package net.minecraft.client.gui;

import a.modules.impl.render.C359;
import a.modules.impl.render.C57;
import java.io.IOException;
import java.net.URI;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.demo.DemoWorldServer;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.WorldInfo;
import net.optifine.CustomPanorama;
import net.optifine.CustomPanoramaProperties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Project;

public class GuiMainMenu extends GuiScreen implements GuiYesNoCallback {
   private static final AtomicInteger field_175373_f = new AtomicInteger(0);
   private static final Logger logger = LogManager.getLogger();
   private static final Random RANDOM = new Random();
   private float updateCounter;
   private String splashText;
   private GuiButton buttonResetDemo;
   private int panoramaTimer;
   private DynamicTexture viewportTexture;
   private boolean field_175375_v;
   private final Object threadLock;
   private String openGLWarning1;
   private String openGLWarning2;
   private String openGLWarningLink;
   private static final ResourceLocation splashTexts = new ResourceLocation("texts/splashes.txt");
   private static final ResourceLocation minecraftTitleTextures = new ResourceLocation("textures/gui/title/minecraft.png");
   private static final ResourceLocation[] titlePanoramaPaths = new ResourceLocation[]{
      new ResourceLocation("textures/gui/title/background/panorama_0.png"),
      new ResourceLocation("textures/gui/title/background/panorama_1.png"),
      new ResourceLocation("textures/gui/title/background/panorama_2.png"),
      new ResourceLocation("textures/gui/title/background/panorama_3.png"),
      new ResourceLocation("textures/gui/title/background/panorama_4.png"),
      new ResourceLocation("textures/gui/title/background/panorama_5.png")
   };
   public static final String field_96138_a = "Please click " + EnumChatFormatting.UNDERLINE + "here" + EnumChatFormatting.RESET + " for more information.";
   private int field_92024_r;
   private int field_92023_s;
   private int field_92022_t;
   private int field_92021_u;
   private int field_92020_v;
   private int field_92019_w;
   private ResourceLocation backgroundTexture;
   private GuiScreen M;
   private GuiButton modButton;
   private GuiScreen modUpdateNotification;

   public GuiMainMenu() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 00: aload 0
         // Corpseflower: 01: invokespecial net/minecraft/client/gui/GuiScreen.<init> ()V
         // Corpseflower: 04: aload 0
         // Corpseflower: 05: bipush 1
         // Corpseflower: 06: putfield net/minecraft/client/gui/GuiMainMenu.field_175375_v Z
         // Corpseflower: 09: aload 0
         // Corpseflower: 0a: new java/lang/Object
         // Corpseflower: 0d: dup
         // Corpseflower: 0e: invokespecial java/lang/Object.<init> ()V
         // Corpseflower: 11: putfield net/minecraft/client/gui/GuiMainMenu.threadLock Ljava/lang/Object;
         // Corpseflower: 14: aload 0
         // Corpseflower: 15: getstatic net/minecraft/client/gui/GuiMainMenu.field_96138_a Ljava/lang/String;
         // Corpseflower: 18: putfield net/minecraft/client/gui/GuiMainMenu.openGLWarning2 Ljava/lang/String;
         // Corpseflower: 1b: aload 0
         // Corpseflower: 1c: ldc "missingno"
         // Corpseflower: 1e: putfield net/minecraft/client/gui/GuiMainMenu.splashText Ljava/lang/String;
         // Corpseflower: 21: aconst_null
         // Corpseflower: 22: astore 2
         // Corpseflower: targets: block_2
      // Corpseflower: block_2:
         // Corpseflower: 23: invokestatic com/google/common/collect/Lists.newArrayList ()Ljava/util/ArrayList;
         // Corpseflower: 26: astore 3
         // Corpseflower: 27: new java/io/BufferedReader
         // Corpseflower: 2a: dup
         // Corpseflower: 2b: new java/io/InputStreamReader
         // Corpseflower: 2e: dup
         // Corpseflower: 2f: invokestatic net/minecraft/client/Minecraft.getMinecraft ()Lnet/minecraft/client/Minecraft;
         // Corpseflower: 32: invokevirtual net/minecraft/client/Minecraft.getResourceManager ()Lnet/minecraft/client/resources/IResourceManager;
         // Corpseflower: 35: getstatic net/minecraft/client/gui/GuiMainMenu.splashTexts Lnet/minecraft/util/ResourceLocation;
         // Corpseflower: 38: invokeinterface net/minecraft/client/resources/IResourceManager.getResource (Lnet/minecraft/util/ResourceLocation;)Lnet/minecraft/client/resources/IResource; 2
         // Corpseflower: 3d: invokeinterface net/minecraft/client/resources/IResource.getInputStream ()Ljava/io/InputStream; 1
         // Corpseflower: 42: getstatic org/apache/commons/io/Charsets.UTF_8 Ljava/nio/charset/Charset;
         // Corpseflower: 45: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;Ljava/nio/charset/Charset;)V
         // Corpseflower: 48: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
         // Corpseflower: 4b: astore 2
         // Corpseflower: targets: block_3, exception -> block_30, exception -> block_32
      // Corpseflower: block_3:
         // Corpseflower: 4c: aload 2
         // Corpseflower: 4d: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
         // Corpseflower: 50: dup
         // Corpseflower: 51: astore 4
         // Corpseflower: 53: ifnull 71
         // Corpseflower: targets: block_6, block_4, exception -> block_30, exception -> block_32
      // Corpseflower: block_4:
         // Corpseflower: 56: aload 4
         // Corpseflower: 58: invokevirtual java/lang/String.trim ()Ljava/lang/String;
         // Corpseflower: 5b: astore 4
         // Corpseflower: 5d: aload 4
         // Corpseflower: 5f: invokevirtual java/lang/String.isEmpty ()Z
         // Corpseflower: 62: ifne 4c
         // Corpseflower: targets: block_3, block_5, exception -> block_30, exception -> block_32
      // Corpseflower: block_5:
         // Corpseflower: 65: aload 3
         // Corpseflower: 66: aload 4
         // Corpseflower: 68: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
         // Corpseflower: 6d: pop
         // Corpseflower: targets: block_3, exception -> block_30, exception -> block_32
      // Corpseflower: block_6:
         // Corpseflower: 71: aload 3
         // Corpseflower: 72: invokeinterface java/util/List.isEmpty ()Z 1
         // Corpseflower: 77: ifne a2
         // Corpseflower: targets: block_9, block_7, exception -> block_30, exception -> block_32
      // Corpseflower: block_7:
         // Corpseflower: 7a: aload 0
         // Corpseflower: 7b: aload 3
         // Corpseflower: 7c: getstatic net/minecraft/client/gui/GuiMainMenu.RANDOM Ljava/util/Random;
         // Corpseflower: 7f: aload 3
         // Corpseflower: 80: invokeinterface java/util/List.size ()I 1
         // Corpseflower: 85: invokevirtual java/util/Random.nextInt (I)I
         // Corpseflower: 88: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // Corpseflower: 8d: checkcast java/lang/String
         // Corpseflower: 90: putfield net/minecraft/client/gui/GuiMainMenu.splashText Ljava/lang/String;
         // Corpseflower: 93: aload 0
         // Corpseflower: 94: getfield net/minecraft/client/gui/GuiMainMenu.splashText Ljava/lang/String;
         // Corpseflower: 97: invokevirtual java/lang/String.hashCode ()I
         // Corpseflower: 9a: ldc 125780783
         // Corpseflower: 9c: if_icmpeq 7a
         // Corpseflower: targets: block_7, block_9, exception -> block_30, exception -> block_32
      // Corpseflower: block_9:
         // Corpseflower: a2: aload 2
         // Corpseflower: a3: ifnull d2
         // Corpseflower: targets: block_38, block_10
      // Corpseflower: block_10:
         // Corpseflower: a6: aload 2
         // Corpseflower: a7: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: targets: block_38
      // Corpseflower: block_14:
         // Corpseflower: b6: aload 2
         // Corpseflower: b7: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: targets: block_38
      // Corpseflower: block_19:
         // Corpseflower: c7: aload 2
         // Corpseflower: c8: invokevirtual java/io/BufferedReader.close ()V
         // Corpseflower: targets: block_37
      // Corpseflower: block_22:
         // Corpseflower: cf: aload 5
         // Corpseflower: d1: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_23:
         // Corpseflower: d2: aload 0
         // Corpseflower: d3: getstatic net/minecraft/client/gui/GuiMainMenu.RANDOM Ljava/util/Random;
         // Corpseflower: d6: invokevirtual java/util/Random.nextFloat ()F
         // Corpseflower: d9: putfield net/minecraft/client/gui/GuiMainMenu.updateCounter F
         // Corpseflower: dc: aload 0
         // Corpseflower: dd: ldc ""
         // Corpseflower: df: putfield net/minecraft/client/gui/GuiMainMenu.openGLWarning1 Ljava/lang/String;
         // Corpseflower: e2: invokestatic org/lwjgl/opengl/GLContext.getCapabilities ()Lorg/lwjgl/opengl/ContextCapabilities;
         // Corpseflower: e5: getfield org/lwjgl/opengl/ContextCapabilities.OpenGL20 Z
         // Corpseflower: e8: ifne 111
         // Corpseflower: targets: block_26, block_24
      // Corpseflower: block_24:
         // Corpseflower: eb: invokestatic net/minecraft/client/renderer/OpenGlHelper.areShadersSupported ()Z
         // Corpseflower: ee: ifne 111
         // Corpseflower: targets: block_26, block_25
      // Corpseflower: block_25:
         // Corpseflower: 0f1: aload 0
         // Corpseflower: 0f2: ldc "title.oldgl1"
         // Corpseflower: 0f4: bipush 0
         // Corpseflower: 0f5: anewarray 56
         // Corpseflower: 0f8: invokestatic net/minecraft/client/resources/I18n.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
         // Corpseflower: 0fb: putfield net/minecraft/client/gui/GuiMainMenu.openGLWarning1 Ljava/lang/String;
         // Corpseflower: 0fe: aload 0
         // Corpseflower: 0ff: ldc "title.oldgl2"
         // Corpseflower: 101: bipush 0
         // Corpseflower: 102: anewarray 56
         // Corpseflower: 105: invokestatic net/minecraft/client/resources/I18n.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
         // Corpseflower: 108: putfield net/minecraft/client/gui/GuiMainMenu.openGLWarning2 Ljava/lang/String;
         // Corpseflower: 10b: aload 0
         // Corpseflower: 10c: ldc "https://help.mojang.com/customer/portal/articles/325948?ref=game"
         // Corpseflower: 10e: putfield net/minecraft/client/gui/GuiMainMenu.openGLWarningLink Ljava/lang/String;
         // Corpseflower: targets: block_26
      // Corpseflower: block_26:
         // Corpseflower: 111: return
         // Corpseflower: targets: exit
      // Corpseflower: block_29:
         // Corpseflower: ad: pop
         // Corpseflower: targets: block_38
      // Corpseflower: block_30:
         // Corpseflower: b1: pop
         // Corpseflower: b2: aload 2
         // Corpseflower: b3: ifnull d2
         // Corpseflower: targets: block_38, block_14
      // Corpseflower: block_31:
         // Corpseflower: bd: pop
         // Corpseflower: targets: block_38
      // Corpseflower: block_32:
         // Corpseflower: c1: astore 5
         // Corpseflower: c3: aload 2
         // Corpseflower: c4: ifnull cf
         // Corpseflower: targets: block_37, block_36
      // Corpseflower: block_33:
         // Corpseflower: ce: pop
         // Corpseflower: targets: block_37
      // Corpseflower: block_34:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 6
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_35, block_19, block_22, block_23
      // Corpseflower: block_35:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_36
      // Corpseflower: block_36:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_34
      // Corpseflower: block_37:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_34
      // Corpseflower: block_38:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 6
         // Corpseflower: targets: block_34
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   private boolean a() {
      return false;
   }

   @Override
   public void updateScreen() {
      this.panoramaTimer++;
      if (this.a()) {
         this.M.updateScreen();
      }
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   protected void keyTyped(char var1, int var2) throws IOException {
   }

   @Override
   public void initGui() {
      mc.displayGuiScreen(new C57());
      this.viewportTexture = new DynamicTexture(256, 256);
      this.backgroundTexture = mc.getTextureManager().getDynamicTextureLocation("background", this.viewportTexture);
      Calendar var1 = Calendar.getInstance();
      var1.setTime(new Date());
      if (var1.get(2) + 1 == 12 && var1.get(5) == 24) {
         this.splashText = "Merry X-mas!";
      } else if (var1.get(2) + 1 == 1 && var1.get(5) == 1) {
         this.splashText = "Happy new year!";
      } else if (var1.get(2) + 1 == 10 && var1.get(5) == 31) {
         this.splashText = "OOoooOOOoooo! Spooky!";
      }

      int var3 = this.height / 4 + 48;
      if (mc.isDemo()) {
         this.addDemoButtons(var3, 24);
      } else {
         this.addSingleplayerMultiplayerButtons(var3, 24);
      }

      this.buttonList.add(new GuiButton(0, this.width / 2 - 100, var3 + 72 + 12, 98, 20, I18n.format("menu.options")));
      this.buttonList.add(new GuiButton(4, this.width / 2 + 2, var3 + 72 + 12, 98, 20, I18n.format("menu.quit")));
      this.buttonList.add(new GuiButtonLanguage(5, this.width / 2 - 124, var3 + 72 + 12));
      synchronized (this.threadLock) {
         this.field_92023_s = (int)this.fontRendererObj.getStringWidth(this.openGLWarning1);
         this.field_92024_r = (int)this.fontRendererObj.getStringWidth(this.openGLWarning2);
         int var5 = Math.max(this.field_92023_s, this.field_92024_r);
         this.field_92022_t = (this.width - var5) / 2;
         this.field_92021_u = this.buttonList.get(0).yPosition - 24;
         this.field_92020_v = this.field_92022_t + var5;
         this.field_92019_w = this.field_92021_u + 24;
      }

      if (this.a()) {
         this.M.a(this.width, this.height);
         this.M.initGui();
      }
   }

   private void addSingleplayerMultiplayerButtons(int var1, int var2) {
      this.buttonList.add(new GuiButton(1, this.width / 2 - 100, var1, I18n.format("menu.singleplayer")));
      this.buttonList.add(new GuiButton(2, this.width / 2 - 100, var1 + var2 * 1, I18n.format("menu.multiplayer")));
      this.buttonList.add(new GuiButton(3, this.width / 2 - 100, var1 + var2 * 2, "high quality alt manager"));
   }

   private void addDemoButtons(int var1, int var2) {
      this.buttonList.add(new GuiButton(11, this.width / 2 - 100, var1, I18n.format("menu.playdemo")));
      this.buttonList.add(this.buttonResetDemo = new GuiButton(12, this.width / 2 - 100, var1 + var2 * 1, I18n.format("menu.resetdemo")));
      ISaveFormat var3 = mc.getSaveLoader();
      WorldInfo var4 = var3.getWorldInfo("Demo_World");
      if (var4 == null) {
         this.buttonResetDemo.enabled = false;
      }
   }

   @Override
   protected void actionPerformed(GuiButton var1) throws IOException {
      if (var1.id == 0) {
         mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings));
      }

      if (var1.id == 5) {
         mc.displayGuiScreen(new GuiLanguage(this, mc.gameSettings, mc.getLanguageManager()));
      }

      if (var1.id == 1) {
         mc.displayGuiScreen(new GuiSelectWorld(this));
      }

      if (var1.id == 2) {
         mc.displayGuiScreen(new GuiMultiplayer(this));
      }

      if (var1.id == 3) {
         mc.displayGuiScreen(C359.INSTANCE.getAltManager());
      }

      if (var1.id == 4) {
         mc.shutdown();
      }

      if (var1.id == 11) {
         mc.launchIntegratedServer("Demo_World", "Demo_World", DemoWorldServer.demoWorldSettings);
      }

      if (var1.id == 12) {
         ISaveFormat var2 = mc.getSaveLoader();
         WorldInfo var3 = var2.getWorldInfo("Demo_World");
         if (var3 != null) {
            GuiYesNo var4 = GuiSelectWorld.makeDeleteWorldYesNo(this, var3.getWorldName(), 12);
            mc.displayGuiScreen(var4);
         }
      }
   }

   @Override
   public void confirmClicked(boolean var1, int var2) {
      if (var1 && var2 == 12) {
         ISaveFormat var6 = mc.getSaveLoader();
         var6.flushCache();
         var6.deleteWorldDirectory("Demo_World");
         mc.displayGuiScreen(this);
      } else if (var2 == 13) {
         if (var1) {
            try {
               Class var3 = Class.forName("java.awt.Desktop");
               Object var4 = var3.getMethod("getDesktop").invoke(null);
               var3.getMethod("browse", URI.class).invoke(var4, new URI(this.openGLWarningLink));
            } catch (Throwable var5) {
               logger.error("Couldn't open link", var5);
            }
         }

         mc.displayGuiScreen(this);
      }
   }

   private void drawPanorama(int var1, int var2, float var3) {
      Tessellator var4 = Tessellator.getInstance();
      WorldRenderer var5 = var4.getWorldRenderer();
      GlStateManager.matrixMode(5889);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      Project.gluPerspective(120.0F, 1.0F, 0.05F, 10.0F);
      GlStateManager.matrixMode(5888);
      GlStateManager.pushMatrix();
      GlStateManager.loadIdentity();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.enableBlend();
      GlStateManager.disableAlpha();
      GlStateManager.disableCull();
      GlStateManager.depthMask(false);
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      int var7 = 64;
      CustomPanoramaProperties var8 = CustomPanorama.getCustomPanoramaProperties();
      if (var8 != null) {
         var7 = var8.getBlur1();
      }

      for (int var9 = 0; var9 < var7; var9++) {
         GlStateManager.pushMatrix();
         float var10 = (var9 % 8 / 8.0F - 0.5F) / 64.0F;
         float var11 = (var9 / 8 / 8.0F - 0.5F) / 64.0F;
         GlStateManager.translate(var10, var11, 0.0F);
         GlStateManager.rotate(MathHelper.sin((this.panoramaTimer + var3) / 400.0F) * 25.0F + 20.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(-(this.panoramaTimer + var3) * 0.1F, 0.0F, 1.0F, 0.0F);

         for (int var13 = 0; var13 < 6; var13++) {
            GlStateManager.pushMatrix();
            if (var13 == 1) {
               GlStateManager.rotate(90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 2) {
               GlStateManager.rotate(180.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 3) {
               GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
            }

            if (var13 == 4) {
               GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
            }

            if (var13 == 5) {
               GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
            }

            ResourceLocation[] var14 = titlePanoramaPaths;
            if (var8 != null) {
               var14 = var8.getPanoramaLocations();
            }

            mc.getTextureManager().bindTexture(var14[var13]);
            var5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
            int var15 = 255 / (var9 + 1);
            var5.pos(-1.0, -1.0, 1.0).tex(0.0, 0.0).color(255, 255, 255, var15).endVertex();
            var5.pos(1.0, -1.0, 1.0).tex(1.0, 0.0).color(255, 255, 255, var15).endVertex();
            var5.pos(1.0, 1.0, 1.0).tex(1.0, 1.0).color(255, 255, 255, var15).endVertex();
            var5.pos(-1.0, 1.0, 1.0).tex(0.0, 1.0).color(255, 255, 255, var15).endVertex();
            var4.draw();
            GlStateManager.popMatrix();
         }

         GlStateManager.popMatrix();
         GlStateManager.colorMask(true, true, true, false);
      }

      var5.setTranslation(0.0, 0.0, 0.0);
      GlStateManager.colorMask(true, true, true, true);
      GlStateManager.matrixMode(5889);
      GlStateManager.popMatrix();
      GlStateManager.matrixMode(5888);
      GlStateManager.popMatrix();
      GlStateManager.depthMask(true);
      GlStateManager.enableCull();
      GlStateManager.enableDepth();
   }

   private void rotateAndBlurSkybox(float var1) {
      mc.getTextureManager().bindTexture(this.backgroundTexture);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, 256, 256);
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.colorMask(true, true, true, false);
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      var3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      GlStateManager.disableAlpha();
      int var5 = 3;
      CustomPanoramaProperties var6 = CustomPanorama.getCustomPanoramaProperties();
      if (var6 != null) {
         var5 = var6.getBlur2();
      }

      for (int var7 = 0; var7 < var5; var7++) {
         float var8 = 1.0F / (var7 + 1);
         int var9 = this.width;
         int var10 = this.height;
         float var11 = (var7 - 1) / 256.0F;
         var3.pos(var9, var10, zLevel).tex(0.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(var9, 0.0, zLevel).tex(1.0F + var11, 1.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(0.0, 0.0, zLevel).tex(1.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
         var3.pos(0.0, var10, zLevel).tex(0.0F + var11, 0.0).color(1.0F, 1.0F, 1.0F, var8).endVertex();
      }

      var2.draw();
      GlStateManager.enableAlpha();
      GlStateManager.colorMask(true, true, true, true);
   }

   private void renderSkybox(int var1, int var2, float var3) {
      mc.getFramebuffer().unbindFramebuffer();
      GlStateManager.viewport(0, 0, 256, 256);
      this.drawPanorama(var1, var2, var3);
      this.rotateAndBlurSkybox(var3);
      int var4 = 3;
      CustomPanoramaProperties var5 = CustomPanorama.getCustomPanoramaProperties();
      if (var5 != null) {
         var4 = var5.getBlur3();
      }

      for (int var6 = 0; var6 < var4; var6++) {
         this.rotateAndBlurSkybox(var3);
         this.rotateAndBlurSkybox(var3);
      }

      mc.getFramebuffer().bindFramebuffer(true);
      GlStateManager.viewport(0, 0, mc.displayWidth, mc.displayHeight);
      float var13 = this.width > this.height ? 120.0F / this.width : 120.0F / this.height;
      float var7 = this.height * var13 / 256.0F;
      float var8 = this.width * var13 / 256.0F;
      int var9 = this.width;
      int var10 = this.height;
      Tessellator var11 = Tessellator.getInstance();
      WorldRenderer var12 = var11.getWorldRenderer();
      var12.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR);
      var12.pos(0.0, var10, zLevel).tex(0.5F - var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(var9, var10, zLevel).tex(0.5F - var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(var9, 0.0, zLevel).tex(0.5F + var7, 0.5F - var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var12.pos(0.0, 0.0, zLevel).tex(0.5F + var7, 0.5F + var8).color(1.0F, 1.0F, 1.0F, 1.0F).endVertex();
      var11.draw();
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      GlStateManager.disableAlpha();
      this.renderSkybox(var1, var2, var3);
      GlStateManager.enableAlpha();
      Tessellator var4 = Tessellator.getInstance();
      var4.getWorldRenderer();
      int var7 = this.width / 2 - 137;
      int var9 = -2130706433;
      int var10 = 16777215;
      int var11 = 0;
      int var12 = Integer.MIN_VALUE;
      CustomPanoramaProperties var13 = CustomPanorama.getCustomPanoramaProperties();
      if (var13 != null) {
         var9 = var13.getOverlay1Top();
         var10 = var13.getOverlay1Bottom();
         var11 = var13.getOverlay2Top();
         var12 = var13.getOverlay2Bottom();
      }

      if (var9 != 0 || var10 != 0) {
         drawGradientRect(0.0, 0.0, this.width, this.height, var9, var10);
      }

      if (var11 != 0 || var12 != 0) {
         drawGradientRect(0.0, 0.0, this.width, this.height, var11, var12);
      }

      mc.getTextureManager().bindTexture(minecraftTitleTextures);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (this.updateCounter < 1.0E-4) {
         this.drawTexturedModalRect(var7 + 0, 30, 0, 0, 99, 44);
         this.drawTexturedModalRect(var7 + 99, 30, 129, 0, 27, 44);
         this.drawTexturedModalRect(var7 + 99 + 26, 30, 126, 0, 3, 44);
         this.drawTexturedModalRect(var7 + 99 + 26 + 3, 30, 99, 0, 26, 44);
         this.drawTexturedModalRect(var7 + 155, 30, 0, 45, 155, 44);
      } else {
         this.drawTexturedModalRect(var7 + 0, 30, 0, 0, 155, 44);
         this.drawTexturedModalRect(var7 + 155, 30, 0, 45, 155, 44);
      }

      GlStateManager.pushMatrix();
      GlStateManager.translate((float)(this.width / 2 + 90), 70.0F, 0.0F);
      GlStateManager.rotate(-20.0F, 0.0F, 0.0F, 1.0F);
      float var14 = 1.8F - MathHelper.abs(MathHelper.sin((float)(Minecraft.getSystemTime() % 1000L) / 1000.0F * (float) Math.PI * 2.0F) * 0.1F);
      var14 = var14 * 100.0F / (this.fontRendererObj.getStringWidth(this.splashText) + 32.0F);
      GlStateManager.scale(var14, var14, var14);
      this.drawCenteredString(this.fontRendererObj, this.splashText, 0, -8, -256);
      GlStateManager.popMatrix();
      String var15 = "Minecraft 1.8.9";
      if (mc.isDemo()) {
         var15 = "Minecraft 1.8.9" + " Demo";
      }

      this.drawString(this.fontRendererObj, var15, 2, this.height - 10, -1);
      this.drawString(
         this.fontRendererObj,
         "Copyright Mojang AB. Do not distribute!",
         (int)(this.width - this.fontRendererObj.getStringWidth("Copyright Mojang AB. Do not distribute!") - 2.0F),
         this.height - 10,
         -1
      );
      if (this.openGLWarning1 != null && this.openGLWarning1.length() > 0) {
         drawRect(this.field_92022_t - 2, this.field_92021_u - 2, this.field_92020_v + 2, this.field_92019_w - 1, 1428160512);
         this.drawString(this.fontRendererObj, this.openGLWarning1, this.field_92022_t, this.field_92021_u, -1);
         this.drawString(this.fontRendererObj, this.openGLWarning2, (this.width - this.field_92024_r) / 2, this.buttonList.get(0).yPosition - 12, -1);
      }

      super.drawScreen(var1, var2, var3);
      if (this.a()) {
         this.M.drawScreen(var1, var2, var3);
      }

      if (this.modUpdateNotification != null) {
         this.modUpdateNotification.drawScreen(var1, var2, var3);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) throws IOException {
      super.mouseClicked(var1, var2, var3);
      synchronized (this.threadLock) {
         if (this.openGLWarning1.length() > 0
            && var1 >= this.field_92022_t
            && var1 <= this.field_92020_v
            && var2 >= this.field_92021_u
            && var2 <= this.field_92019_w) {
            GuiConfirmOpenLink var5 = new GuiConfirmOpenLink(this, this.openGLWarningLink, 13, true);
            var5.disableSecurityWarning();
            mc.displayGuiScreen(var5);
         }
      }

      if (this.a()) {
         this.M.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void onGuiClosed() {
      if (this.M != null) {
         this.M.onGuiClosed();
      }
   }
}
