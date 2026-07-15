package net.minecraft.client.gui;

import a.modules.impl.render.C333;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ServerListEntryNormal implements GuiListExtended.IGuiListEntry {
   private static final Logger logger = LogManager.getLogger();
   private static final ThreadPoolExecutor field_148302_b = new ScheduledThreadPoolExecutor(
      5, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build()
   );
   private static final ResourceLocation UNKNOWN_SERVER = new ResourceLocation("textures/misc/unknown_server.png");
   private static final ResourceLocation SERVER_SELECTION_BUTTONS = new ResourceLocation("textures/gui/server_selection.png");
   private final GuiMultiplayer owner;
   private final Minecraft mc;
   private final ServerData server;
   private final ResourceLocation serverIcon;
   private String field_148299_g;
   private DynamicTexture field_148305_h;
   private long field_148298_f;

   protected ServerListEntryNormal(GuiMultiplayer var1, ServerData var2) {
      this.owner = var1;
      this.server = var2;
      this.mc = Minecraft.getMinecraft();
      this.serverIcon = new ResourceLocation("servers/" + var2.serverIP + "/icon");
      this.field_148305_h = (DynamicTexture)this.mc.getTextureManager().getTexture(this.serverIcon);
   }

   @Override
   public void drawEntry(int var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (!this.server.field_78841_f) {
         this.server.field_78841_f = true;
         this.server.pingToServer = -2L;
         this.server.serverMOTD = "";
         this.server.populationInfo = "";
         field_148302_b.submit(() -> {
            try {
               this.owner.getOldServerPinger().ping(this.server);
            } catch (UnknownHostException var1x) {
               this.server.pingToServer = -1L;
               this.server.serverMOTD = EnumChatFormatting.DARK_RED + "Can't resolve hostname";
            } catch (Exception var2x) {
               this.server.pingToServer = -1L;
               this.server.serverMOTD = EnumChatFormatting.DARK_RED + "Can't connect to server.";
            }
         });
      }

      if (this.server.serverIP.equals("smp.norules.wtf") || this.server.serverIP.equals("play.norules.wtf")) {
         C333.scaleStart(var2 - 20, var3, 2.0F);
         this.mc.fontRendererObj.drawString("§6★", var2 - 20, var3, -1);
         C333.scaleEnd();
      }

      boolean var9 = this.server.version > 47;
      boolean var10 = this.server.version < 47;
      boolean var11 = var9 || var10;
      this.mc.fontRendererObj.drawString(this.server.serverName, var2 + 32 + 3, var3 + 1, 16777215);
      List var12 = this.mc.fontRendererObj.listFormattedStringToWidth(this.server.serverMOTD, var4 - 32 - 2);

      for (int var13 = 0; var13 < Math.min(var12.size(), 2); var13++) {
         this.mc.fontRendererObj.drawString((String)var12.get(var13), var2 + 32 + 3, var3 + 12 + this.mc.fontRendererObj.FONT_HEIGHT * var13, 8421504);
      }

      String var23 = var11 ? EnumChatFormatting.DARK_RED + this.server.gameVersion : this.server.populationInfo;
      int var14 = (int)this.mc.fontRendererObj.getStringWidth(var23);
      this.mc.fontRendererObj.drawString(var23, var2 + var4 - var14 - 15 - 2, var3 + 1, 8421504);
      byte var15 = 0;
      String var16 = null;
      int var17;
      String var18;
      if (var11) {
         var17 = 5;
         var18 = var9 ? "Client out of date!" : "Server out of date!";
         var16 = this.server.playerList;
      } else if (this.server.field_78841_f && this.server.pingToServer != -2L) {
         if (this.server.pingToServer < 0L) {
            var17 = 5;
         } else if (this.server.pingToServer < 150L) {
            var17 = 0;
         } else if (this.server.pingToServer < 300L) {
            var17 = 1;
         } else if (this.server.pingToServer < 600L) {
            var17 = 2;
         } else if (this.server.pingToServer < 1000L) {
            var17 = 3;
         } else {
            var17 = 4;
         }

         if (this.server.pingToServer < 0L) {
            var18 = "(no connection)";
         } else {
            var18 = this.server.pingToServer + "ms";
            var16 = this.server.playerList;
         }
      } else {
         var15 = 1;
         var17 = (int)(Minecraft.getSystemTime() / 100L + var1 * 2L & 7L);
         if (var17 > 4) {
            var17 = 8 - var17;
         }

         var18 = "Pinging...";
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.getTextureManager().bindTexture(Gui.icons);
      Gui.drawModalRectWithCustomSizedTexture(var2 + var4 - 15, var3, var15 * 10, 176 + var17 * 8, 10.0F, 8.0F, 256.0F, 256.0F);
      if (this.server.getBase64EncodedIconData() != null && !this.server.getBase64EncodedIconData().equals(this.field_148299_g)) {
         this.field_148299_g = this.server.getBase64EncodedIconData();
         this.prepareServerIcon();
         this.owner.getServerList().saveServerList();
      }

      if (this.field_148305_h != null) {
         this.drawTextureAt(var2, var3, this.serverIcon);
      } else {
         this.drawTextureAt(var2, var3, UNKNOWN_SERVER);
      }

      int var19 = var6 - var2;
      int var20 = var7 - var3;
      if (var19 >= var4 - 15 && var19 <= var4 - 5 && var20 >= 0 && var20 <= 8) {
         this.owner.setHoveringText(var18);
      } else if (var19 >= var4 - var14 - 15 - 2 && var19 <= var4 - 15 - 2 && var20 >= 0 && var20 <= 8) {
         this.owner.setHoveringText(var16);
      }

      if (this.mc.gameSettings.touchscreen || var8) {
         this.mc.getTextureManager().bindTexture(SERVER_SELECTION_BUTTONS);
         Gui.drawRect(var2, var3, var2 + 32, var3 + 32, -1601138544);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         int var21 = var6 - var2;
         int var22 = var7 - var3;
         if (this.func_178013_b()) {
            if (var21 < 32 && var21 > 16) {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 0.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 0.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }

         if (this.owner.func_175392_a(this, var1)) {
            if (var21 < 16 && var22 < 16) {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 96.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 96.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }

         if (this.owner.func_175394_b(this, var1)) {
            if (var21 < 16 && var22 > 16) {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 64.0F, 32.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            } else {
               Gui.drawModalRectWithCustomSizedTexture(var2, var3, 64.0F, 0.0F, 32.0F, 32.0F, 256.0F, 256.0F);
            }
         }
      }
   }

   protected void drawTextureAt(int var1, int var2, ResourceLocation var3) {
      this.mc.getTextureManager().bindTexture(var3);
      GlStateManager.enableBlend();
      Gui.drawModalRectWithCustomSizedTexture(var1, var2, 0.0F, 0.0F, 32.0F, 32.0F, 32.0F, 32.0F);
      GlStateManager.disableBlend();
   }

   private boolean func_178013_b() {
      return true;
   }

   private void prepareServerIcon() {
      // Corpseflower: linearized CFG fallback; structured decompilation failed
      // Corpseflower: original error: java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      // Corpseflower: block_1 (entry):
         // Corpseflower: 0: aload 0
         // Corpseflower: 1: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 4: invokevirtual net/minecraft/client/multiplayer/ServerData.getBase64EncodedIconData ()Ljava/lang/String;
         // Corpseflower: 7: ifnonnull 20
         // Corpseflower: targets: block_3, block_2
      // Corpseflower: block_2:
         // Corpseflower: 0a: aload 0
         // Corpseflower: 0b: getfield net/minecraft/client/gui/ServerListEntryNormal.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 0e: invokevirtual net/minecraft/client/Minecraft.getTextureManager ()Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: 11: aload 0
         // Corpseflower: 12: getfield net/minecraft/client/gui/ServerListEntryNormal.serverIcon Lnet/minecraft/util/ResourceLocation;
         // Corpseflower: 15: invokevirtual net/minecraft/client/renderer/texture/TextureManager.deleteTexture (Lnet/minecraft/util/ResourceLocation;)V
         // Corpseflower: 18: aload 0
         // Corpseflower: 19: aconst_null
         // Corpseflower: 1a: putfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: targets: block_34
      // Corpseflower: block_3:
         // Corpseflower: 20: aload 0
         // Corpseflower: 21: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 24: invokevirtual net/minecraft/client/multiplayer/ServerData.getBase64EncodedIconData ()Ljava/lang/String;
         // Corpseflower: 27: getstatic com/google/common/base/Charsets.UTF_8 Ljava/nio/charset/Charset;
         // Corpseflower: 2a: invokestatic io/netty/buffer/Unpooled.copiedBuffer (Ljava/lang/CharSequence;Ljava/nio/charset/Charset;)Lio/netty/buffer/ByteBuf;
         // Corpseflower: 2d: astore 1
         // Corpseflower: 2e: aload 1
         // Corpseflower: 2f: invokestatic io/netty/handler/codec/base64/Base64.decode (Lio/netty/buffer/ByteBuf;)Lio/netty/buffer/ByteBuf;
         // Corpseflower: 32: astore 2
         // Corpseflower: targets: block_4
      // Corpseflower: block_4:
         // Corpseflower: 33: new io/netty/buffer/ByteBufInputStream
         // Corpseflower: 36: dup
         // Corpseflower: 37: aload 2
         // Corpseflower: 38: invokespecial io/netty/buffer/ByteBufInputStream.<init> (Lio/netty/buffer/ByteBuf;)V
         // Corpseflower: 3b: invokestatic net/minecraft/client/renderer/texture/TextureUtil.readBufferedImage (Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;
         // Corpseflower: 3e: astore 3
         // Corpseflower: 3f: aload 3
         // Corpseflower: 40: invokevirtual java/awt/image/BufferedImage.getWidth ()I
         // Corpseflower: 43: bipush 64
         // Corpseflower: 45: if_icmpne 4c
         // Corpseflower: targets: block_6, block_5, exception -> block_26, exception -> block_29
      // Corpseflower: block_5:
         // Corpseflower: 48: bipush 1
         // Corpseflower: targets: block_7
      // Corpseflower: block_6:
         // Corpseflower: 4c: bipush 0
         // Corpseflower: targets: block_7
      // Corpseflower: block_7:
         // Corpseflower: 4d: ldc_w "Must be 64 pixels wide"
         // Corpseflower: 50: bipush 0
         // Corpseflower: 51: anewarray 4
         // Corpseflower: 54: invokestatic org/apache/commons/lang3/Validate.validState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: 57: aload 3
         // Corpseflower: 58: invokevirtual java/awt/image/BufferedImage.getHeight ()I
         // Corpseflower: 5b: bipush 64
         // Corpseflower: 5d: if_icmpne 64
         // Corpseflower: targets: block_9, block_8, exception -> block_25, exception -> block_28
      // Corpseflower: block_8:
         // Corpseflower: 60: bipush 1
         // Corpseflower: targets: block_10
      // Corpseflower: block_9:
         // Corpseflower: 64: bipush 0
         // Corpseflower: targets: block_10
      // Corpseflower: block_10:
         // Corpseflower: 65: ldc_w "Must be 64 pixels high"
         // Corpseflower: 68: bipush 0
         // Corpseflower: 69: anewarray 4
         // Corpseflower: 6c: invokestatic org/apache/commons/lang3/Validate.validState (ZLjava/lang/String;[Ljava/lang/Object;)V
         // Corpseflower: targets: block_32, exception -> block_22, exception -> block_24
      // Corpseflower: block_11:
         // Corpseflower: 6f: aload 1
         // Corpseflower: 70: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 73: pop
         // Corpseflower: 74: aload 2
         // Corpseflower: 75: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 78: pop
         // Corpseflower: 79: aload 0
         // Corpseflower: e0: getfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: e1: ifnonnull 10a
         // Corpseflower: targets: block_19, block_18
      // Corpseflower: block_13:
         // Corpseflower: c3: aload 1
         // Corpseflower: c4: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: c7: pop
         // Corpseflower: c8: aload 2
         // Corpseflower: c9: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: cc: pop
         // Corpseflower: cd: return
         // Corpseflower: targets: exit
      // Corpseflower: block_18:
         // Corpseflower: 0e7: aload 0
         // Corpseflower: 0e8: new net/minecraft/client/renderer/texture/DynamicTexture
         // Corpseflower: 0eb: dup
         // Corpseflower: 0ec: aload 3
         // Corpseflower: 0ed: invokevirtual java/awt/image/BufferedImage.getWidth ()I
         // Corpseflower: 0f0: aload 3
         // Corpseflower: 0f1: invokevirtual java/awt/image/BufferedImage.getHeight ()I
         // Corpseflower: 0f4: invokespecial net/minecraft/client/renderer/texture/DynamicTexture.<init> (II)V
         // Corpseflower: 0f7: putfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: 0fa: aload 0
         // Corpseflower: 0fb: getfield net/minecraft/client/gui/ServerListEntryNormal.mc Lnet/minecraft/client/Minecraft;
         // Corpseflower: 0fe: invokevirtual net/minecraft/client/Minecraft.getTextureManager ()Lnet/minecraft/client/renderer/texture/TextureManager;
         // Corpseflower: 101: aload 0
         // Corpseflower: 102: getfield net/minecraft/client/gui/ServerListEntryNormal.serverIcon Lnet/minecraft/util/ResourceLocation;
         // Corpseflower: 105: aload 0
         // Corpseflower: 106: getfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: 109: invokevirtual net/minecraft/client/renderer/texture/TextureManager.loadTexture (Lnet/minecraft/util/ResourceLocation;Lnet/minecraft/client/renderer/texture/ITextureObject;)Z
         // Corpseflower: 10c: pop
         // Corpseflower: targets: block_19
      // Corpseflower: block_19:
         // Corpseflower: 10d: aload 3
         // Corpseflower: 10e: bipush 0
         // Corpseflower: 10f: bipush 0
         // Corpseflower: 110: aload 3
         // Corpseflower: 111: invokevirtual java/awt/image/BufferedImage.getWidth ()I
         // Corpseflower: 114: aload 3
         // Corpseflower: 115: invokevirtual java/awt/image/BufferedImage.getHeight ()I
         // Corpseflower: 118: aload 0
         // Corpseflower: 119: getfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: 11c: invokevirtual net/minecraft/client/renderer/texture/DynamicTexture.getTextureData ()[I
         // Corpseflower: 11f: bipush 0
         // Corpseflower: 120: aload 3
         // Corpseflower: 121: invokevirtual java/awt/image/BufferedImage.getWidth ()I
         // Corpseflower: 124: invokevirtual java/awt/image/BufferedImage.getRGB (IIII[III)[I
         // Corpseflower: 127: pop
         // Corpseflower: 128: aload 0
         // Corpseflower: 129: getfield net/minecraft/client/gui/ServerListEntryNormal.field_148305_h Lnet/minecraft/client/renderer/texture/DynamicTexture;
         // Corpseflower: 12c: invokevirtual net/minecraft/client/renderer/texture/DynamicTexture.updateDynamicTexture ()V
         // Corpseflower: targets: block_34
      // Corpseflower: block_20:
         // Corpseflower: 12f: return
         // Corpseflower: targets: exit
      // Corpseflower: block_22:
         // Corpseflower: 7c: astore 4
         // Corpseflower: 7e: getstatic net/minecraft/client/gui/ServerListEntryNormal.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 81: new java/lang/StringBuilder
         // Corpseflower: 84: dup
         // Corpseflower: 85: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 88: ldc_w "Invalid icon for server "
         // Corpseflower: 8b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 8e: aload 0
         // Corpseflower: 8f: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 92: getfield net/minecraft/client/multiplayer/ServerData.serverName Ljava/lang/String;
         // Corpseflower: 95: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 98: ldc_w " ("
         // Corpseflower: 9b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 9e: aload 0
         // Corpseflower: 9f: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: a2: getfield net/minecraft/client/multiplayer/ServerData.serverIP Ljava/lang/String;
         // Corpseflower: a5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: a8: ldc_w ")"
         // Corpseflower: ab: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: ae: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: b1: aload 4
         // Corpseflower: b3: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: b8: aload 0
         // Corpseflower: b9: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: bc: aconst_null
         // Corpseflower: bd: checkcast java/lang/String
         // Corpseflower: c0: invokevirtual net/minecraft/client/multiplayer/ServerData.setBase64EncodedIconData (Ljava/lang/String;)V
         // Corpseflower: targets: block_33, exception -> block_27
      // Corpseflower: block_24:
         // Corpseflower: d0: astore 5
         // Corpseflower: d2: aload 1
         // Corpseflower: d3: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: d6: pop
         // Corpseflower: d7: aload 2
         // Corpseflower: d8: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: db: pop
         // Corpseflower: dc: aload 5
         // Corpseflower: de: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_25:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/gui/ServerListEntryNormal.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Invalid icon for server "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: getfield net/minecraft/client/multiplayer/ServerData.serverName Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc_w " ("
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: getfield net/minecraft/client/multiplayer/ServerData.serverIP Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc_w ")"
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: checkcast java/lang/String
         // Corpseflower: 0: invokevirtual net/minecraft/client/multiplayer/ServerData.setBase64EncodedIconData (Ljava/lang/String;)V
         // Corpseflower: targets: block_33, exception -> block_24
      // Corpseflower: block_26:
         // Corpseflower: 0: astore 4
         // Corpseflower: 0: getstatic net/minecraft/client/gui/ServerListEntryNormal.logger Lorg/apache/logging/log4j/Logger;
         // Corpseflower: 0: new java/lang/StringBuilder
         // Corpseflower: 0: dup
         // Corpseflower: 0: invokespecial java/lang/StringBuilder.<init> ()V
         // Corpseflower: 0: ldc_w "Invalid icon for server "
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: getfield net/minecraft/client/multiplayer/ServerData.serverName Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc_w " ("
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: getfield net/minecraft/client/multiplayer/ServerData.serverIP Ljava/lang/String;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: ldc_w ")"
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
         // Corpseflower: 0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
         // Corpseflower: 0: aload 4
         // Corpseflower: 0: invokeinterface org/apache/logging/log4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
         // Corpseflower: 0: aload 0
         // Corpseflower: 0: getfield net/minecraft/client/gui/ServerListEntryNormal.server Lnet/minecraft/client/multiplayer/ServerData;
         // Corpseflower: 0: aconst_null
         // Corpseflower: 0: checkcast java/lang/String
         // Corpseflower: 0: invokevirtual net/minecraft/client/multiplayer/ServerData.setBase64EncodedIconData (Ljava/lang/String;)V
         // Corpseflower: targets: block_33, exception -> block_24
      // Corpseflower: block_27:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_28:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_29:
         // Corpseflower: 0: astore 5
         // Corpseflower: 0: aload 1
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 2
         // Corpseflower: 0: invokevirtual io/netty/buffer/ByteBuf.release ()Z
         // Corpseflower: 0: pop
         // Corpseflower: 0: aload 5
         // Corpseflower: 0: athrow
         // Corpseflower: targets: exit
      // Corpseflower: block_30:
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: nop
         // Corpseflower: 0: iload 7
         // Corpseflower: 0: lookupswitch -5 3 0 -4 1 -3 2 -2
         // Corpseflower: targets: block_31, block_11, block_13, block_20
      // Corpseflower: block_31:
         // Corpseflower: 0: nop
         // Corpseflower: targets: block_32
      // Corpseflower: block_32:
         // Corpseflower: 0: iconst_0
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_30
      // Corpseflower: block_33:
         // Corpseflower: 0: iconst_1
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_30
      // Corpseflower: block_34:
         // Corpseflower: 0: iconst_2
         // Corpseflower: 0: istore 7
         // Corpseflower: targets: block_30
      throw new IllegalStateException("Corpseflower linearized fallback");
   }

   @Override
   public boolean mousePressed(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (var5 <= 32) {
         if (var5 < 32 && var5 > 16 && this.func_178013_b()) {
            this.owner.selectServer(var1);
            this.owner.connectToSelected();
            return true;
         }

         if (var5 < 16 && var6 < 16 && this.owner.func_175392_a(this, var1)) {
            this.owner.func_175391_a(this, var1, GuiScreen.isShiftKeyDown());
            return true;
         }

         if (var5 < 16 && var6 > 16 && this.owner.func_175394_b(this, var1)) {
            this.owner.func_175393_b(this, var1, GuiScreen.isShiftKeyDown());
            return true;
         }
      }

      this.owner.selectServer(var1);
      if (Minecraft.getSystemTime() - this.field_148298_f < 250L) {
         this.owner.connectToSelected();
      }

      this.field_148298_f = Minecraft.getSystemTime();
      return false;
   }

   @Override
   public void setSelected(int var1, int var2, int var3) {
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3, int var4, int var5, int var6) {
   }

   public ServerData getServerData() {
      return this.server;
   }
}
