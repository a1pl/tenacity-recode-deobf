package a.modules.impl.render;

import java.awt.Color;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C296 extends C72 {
   private final C466 f1744 = new C466("Client Name");
   private final C52 f1745 = new C52("Watermark Mode", "Tenacity", "Tenacity", "Plain Text", "Neverlose", "Tenasense", "Tenabition", "Logo", "None");
   public static final C96 color1 = new C96("Color 1", new Color(-6281004));
   public static final C96 color2 = new C96("Color 2", new Color(-16774913));
   public static final C52 theme = C429.getModeSetting("Theme Selection", "Tenacity");
   public static final C295 customFont = new C295("Custom Font", true);
   private static final C214 f1746 = new C214(
      "Info Options", new C295("Show Ping", false), new C295("Semi-Bold Info", true), new C295("White Info", false), new C295("Info Shadow", true)
   );
   public static final C214 hudCustomization = new C214(
      "HUD Options",
      new C295("Radial Gradients", true),
      new C295("Potion HUD", true),
      new C295("Armor HUD", true),
      new C295("Render Cape", true),
      new C295("Lowercase", false)
   );
   private static final C214 f1747 = new C214(
      "Disable Buttons", new C295("Disable KillAura", true), new C295("Disable InvManager", true), new C295("Disable ChestStealer", true)
   );
   public static int offsetValue = 0;
   private final C148 f1748 = new C324(500, 1.0);
   private int f1749 = 0;
   private boolean f1750 = true;
   public static float xOffset = 0.0F;
   private final Map<String, String> f1751 = new LinkedHashMap<>();

   public C296() {
      super("HUD", C16.RENDER, "customizes the client's appearance");
      color1.addParent(theme, var0 -> var0.is("Custom Theme"));
      color2.addParent(theme, var0 -> var0.is("Custom Theme") && !color1.isRainbow());
      this.addSettings(this.f1744, this.f1745, theme, color1, color2, customFont, f1746, hudCustomization, f1747);
      if (!this.enabled) {
         this.toggleSilent();
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      C179 var2 = getClientColors();
      String var3 = "Tenacity";
      if (var1.isBloom()) {
         boolean var4 = var1.getBloomOptions().getSetting("Watermark").isEnabled();
         if (!var4) {
            var2 = C179.of(Color.BLACK);
         }

         if (!this.f1744.getString().equals("")) {
            var3 = this.f1744.getString().replace("%time%", getCurrentTimeStamp());
         }

         String var5 = get(var3);
         String var6 = C359.INSTANCE.getIntentAccount().username;
         String var7 = this.f1745.getMode();
         switch (var7) {
            case "Logo":
               float var10 = tenacityBoldFont32.getStringWidth(var5);
               GL11.glEnable(3089);
               C333.scissor(10.0, 7.0, 68.0F + var10 + 5.0F, 55.0);
               tenacityBoldFont32.drawString(
                  var5,
                  68.0F - var10 + var10 * this.f1748.getOutput().floatValue(),
                  8.0F + tenacityBoldFont32.getMiddleOfBox(55.0F),
                  C132.applyOpacity(var4 ? -1 : 0, this.f1748.getOutput().floatValue())
               );
               GL11.glDisable(3089);
               C475.applyGradientCornerLR(27.0F, 23.0F, 27.0F, 27.0F, 1.0F, (Color)var2.getSecond(), (Color)var2.getFirst(), () -> {
                  mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkBack.png"));
                  Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, var0, var0, var0, var0);
               });
               break;
            case "Tenacity":
               float var13 = tenacityFont16.getStringWidth(C359.INSTANCE.getVersion());
               float var14 = 6.0F + tenacityBoldFont40.getStringWidth(var5);
               float var15 = this.f1750 ? var14 + var13 - 6.0F : tenacityBoldFont40.getStringWidth(var5);
               C333.resetColor();
               C475.applyGradientHorizontal(6.0F, 6.0F, var15, 20.0F, 1.0F, (Color)var2.getFirst(), (Color)var2.getSecond(), () -> {
                  C333.setAlphaLimit(0.0F);
                  tenacityBoldFont40.drawString(var5, var2x, var3x, 0);
                  if (this.f1750) {
                     tenacityFont16.drawString(C359.INSTANCE.getVersion(), var14, var3x, 0);
                  }
               });
               break;
            case "Plain Text":
               Object var16 = mc.fontRendererObj;
               if (customFont.isEnabled()) {
                  var16 = tenacityFont24;
               }

               Object var17 = var16;
               C475.applyGradientHorizontal(
                  5.0F, 5.0F, ((C407)var17).getStringWidth(var5), ((C407)var17).getHeight(), 1.0F, (Color)var2.getFirst(), (Color)var2.getSecond(), () -> {
                     C333.setAlphaLimit(0.0F);
                     var17.drawString(var5, 5.5F, 5.5F, new Color(0, 0, 0, 0).getRGB());
                  }
               );
               break;
            case "Neverlose":
               C213 var18 = tenacityFont18;
               String var19 = String.format(
                  " §8|§f %s fps §8|§f %s §8|§f %s",
                  Minecraft.getDebugFPS(),
                  var6,
                  !mc.isSingleplayer() && mc.getCurrentServerData() != null ? mc.getCurrentServerData().serverIP : "singleplayer"
               );
               var3 = var3.toUpperCase();
               float var20 = neverloseFont.size(22).getStringWidth(var3);
               C438.drawRound(4.0F, 4.5F, var20 + var18.getStringWidth(var19) + 6.0F, var18.getHeight() + 6, 2.0F, Color.BLACK);
               break;
            case "Tenasense":
               String var21 = "§ftena§rsense§f - "
                  + var6
                  + " - "
                  + (mc.isSingleplayer() ? "singleplayer" : mc.getCurrentServerData().serverIP)
                  + " - "
                  + C159.getPing()
                  + "ms ";
               Gui.drawRect2(4.5, 4.5, tenacityFont16.getStringWidth(var21) + 7.0F, 18.5, var4 ? new Color(59, 57, 57).getRGB() : Color.BLACK.getRGB());
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      ScaledResolution var2 = new ScaledResolution(mc);
      C179 var3 = getClientColors();
      String var4 = "Tenacity";
      C215 var5 = C359.INSTANCE.getModuleCollection().getModule(C215.class);
      if (!var5.isEnabled()) {
         this.f1750 = false;
      }

      if (!this.f1744.getString().equals("")) {
         var4 = this.f1744.getString().replace("%time%", getCurrentTimeStamp());
      }

      this.f1750 = var4.equalsIgnoreCase("Tenacity");
      String var6 = get(var4);
      String var7 = C359.INSTANCE.getIntentAccount().username;
      String var8 = this.f1745.getMode();
      switch (var8) {
         case "Logo":
            if (C287.isMoving()) {
               this.f1749 = 0;
            } else {
               this.f1749 = Math.min(this.f1749 + 1, 301);
            }

            this.f1748.setDirection(this.f1749 < 300 ? C155.BACKWARDS : C155.FORWARDS);
            float var11 = tenacityBoldFont32.getStringWidth(var6);
            GL11.glEnable(3089);
            C333.scissor(10.0, 7.0, 68.0F + var11 + 5.0F, 55.0);
            tenacityBoldFont32.drawString(
               var6,
               68.0F - var11 + var11 * this.f1748.getOutput().floatValue(),
               8.0F + tenacityBoldFont32.getMiddleOfBox(55.0F),
               C132.applyOpacity(-1, 0.7F * this.f1748.getOutput().floatValue())
            );
            GL11.glDisable(3089);
            C333.color(Color.BLUE.getRGB());
            C475.applyGradientCornerLR(27.0F, 23.0F, 27.0F, 27.0F, 1.0F, (Color)var3.getSecond(), (Color)var3.getFirst(), () -> {
               mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkBack.png"));
               Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, var0, var0, var0, var0);
            });
            C333.color(-1);
            C258.startBlend();
            mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/watermarkT.png"));
            Gui.drawModalRectWithCustomSizedTexture(7.0F, 7.0F, 0.0F, 0.0F, 55.0F, 55.0F, 55.0F, 55.0F);
            break;
         case "Tenacity":
            float var15 = tenacityFont16.getStringWidth(C359.INSTANCE.getVersion());
            float var16 = 5.0F + tenacityBoldFont40.getStringWidth(var6);
            float var17 = this.f1750 ? var16 + var15 - 5.0F : tenacityBoldFont40.getStringWidth(var6);
            C179 var19 = var3.apply((var0, var1x) -> C179.of(C132.darker(var0, 0.6F), C132.darker(var1x, 0.6F)));
            C475.applyGradientHorizontal(6.0F, 6.0F, var17 + 1.0F, 20.0F, 1.0F, (Color)var19.getFirst(), (Color)var19.getSecond(), () -> {
               C333.setAlphaLimit(0.0F);
               tenacityBoldFont40.drawString(var6, var2x + var3x, var4x + var3x, 0);
               if (this.f1750) {
                  tenacityFont16.drawString(C359.INSTANCE.getVersion(), var16 + var3x / 2.0F, var4x + var3x / 2.0F, 0);
               }
            });
            C333.resetColor();
            C475.applyGradientHorizontal(5.0F, 5.0F, var17, 20.0F, 1.0F, (Color)var3.getFirst(), (Color)var3.getSecond(), () -> {
               C333.setAlphaLimit(0.0F);
               tenacityBoldFont40.drawString(var6, var2x, var3x, 0);
               if (this.f1750) {
                  tenacityFont16.drawString(C359.INSTANCE.getVersion(), var16, var3x, 0);
               }
            });
            break;
         case "Plain Text":
            Object var20 = mc.fontRendererObj;
            if (customFont.isEnabled()) {
               var20 = tenacityBoldFont26;
            }

            Object var21 = var20;
            var6 = get(var4);
            ((C407)var20).drawString(var6, 5.5F, 5.5F, Color.BLACK.getRGB());
            C475.applyGradientHorizontal(
               5.0F, 5.0F, ((C407)var20).getStringWidth(var6), ((C407)var20).getHeight(), 1.0F, (Color)var3.getFirst(), (Color)var3.getSecond(), () -> {
                  C333.setAlphaLimit(0.0F);
                  var21.drawString(var6, 5.0F, 5.0F, new Color(0, 0, 0, 0).getRGB());
               }
            );
            break;
         case "Neverlose":
            C213 var23 = neverloseFont.size(22);
            C213 var24 = tenacityFont18;
            String var25 = String.format(
               " §8|§f %s fps §8|§f %s §8|§f %s",
               Minecraft.getDebugFPS(),
               var7,
               !mc.isSingleplayer() && mc.getCurrentServerData() != null ? mc.getCurrentServerData().serverIP : "singleplayer"
            );
            var4 = var4.toUpperCase();
            float var26 = var23.getStringWidth(var4);
            C438.drawRound(4.0F, 4.5F, var26 + var24.getStringWidth(var25) + 6.0F, var24.getHeight() + 6, 2.0F, Color.BLACK);
            var24.drawString(var25, 7.5F + var26, 7.5F, -1);
            var23.drawString(var4, 7.5F, 8.0F, new Color(0, 149, 200).getRGB());
            var23.drawString(var4, 7.0F, 7.5F, -1);
            break;
         case "Tenasense":
            String var27 = "§ftena§rsense§f - "
               + var7
               + " - "
               + (mc.isSingleplayer() ? "singleplayer" : mc.getCurrentServerData().serverIP)
               + " - "
               + C159.getPing()
               + "ms ";
            int var30 = new Color(59, 57, 57).darker().getRGB();
            Gui.drawRect2(4.5, 4.5, tenacityFont16.getStringWidth(var27) + 7.0F, 18.5, new Color(59, 57, 57).getRGB());
            Gui.drawRect2(7.0, 7.0, tenacityFont16.getStringWidth(var27) + 2.0F, 13.0, new Color(23, 23, 23).getRGB());
            Gui.drawRect2(5.5, 5.5, tenacityFont16.getStringWidth(var27) + 5.0F, 0.5, var30);
            Gui.drawRect2(5.5, 21.5, tenacityFont16.getStringWidth(var27) + 5.0F, 0.5, var30);
            Gui.drawRect2(5.5, 6.0, 0.5, 16.0, var30);
            Gui.drawRect2(6.0 + tenacityFont16.getStringWidth(var27) + 4.0, 6.0, 0.5, 16.0, var30);
            C475.drawGradientLR(7.0F, 19.0F, tenacityFont16.getStringWidth(var27) + 2.0F, 1.0F, 1.0F, (Color)var3.getFirst(), (Color)var3.getSecond());
            Gui.drawRect2(7.0, 20.5, tenacityFont16.getStringWidth(var27) + 2.0F, 0.5, var30);
            tenacityFont16.drawString(var27, 9.0F, 10.0F, ((Color)var3.getSecond()).getRGB());
            break;
         case "Tenabition":
            StringBuilder var31 = new StringBuilder(var4.replace("tenacity", "Tenabition")).insert(1, "§7");
            var31.append(" [§fFPS: ").append(Minecraft.getDebugFPS()).append("§7]");
            C333.resetColor();
            mc.fontRendererObj.drawStringWithShadow(var31.toString(), 4.0F, 4.0F, ((Color)var3.getFirst()).getRGB());
      }

      C333.resetColor();
      this.m1555();
      C333.resetColor();
      this.m1556(var3);
      this.m1558(var2);
   }

   private void m1555() {
      Object var1 = customFont.isEnabled() ? tenacityFont20 : mc.fontRendererObj;
      ScaledResolution var2 = new ScaledResolution(mc);
      float var3 = (float)(14.5 * GuiChat.openingAnimation.getOutput().floatValue());
      boolean var4 = f1746.isEnabled("Info Shadow");
      if (hudCustomization.getSetting("Potion HUD").isEnabled()) {
         ArrayList var5 = new ArrayList<>(mc.thePlayer.getActivePotionEffects());
         var5.sort(Comparator.comparingDouble(var1x -> -var1.getStringWidth(I18n.format(var1x.getEffectName()))));
         int var6 = 0;

         for (PotionEffect var8 : var5) {
            Potion var9 = Potion.potionTypes[var8.getPotionID()];
            String var10 = I18n.format(var9.getName()) + (var8.getAmplifier() > 0 ? " " + C408.generate(var8.getAmplifier() + 1) : "");
            Color var11 = new Color(var9.getLiquidColor());
            String var12 = get(var10 + " §7[" + Potion.getDurationString(var8) + "]");
            ((C407)var1).drawString(
               var12,
               var2.getScaledWidth() - ((C407)var1).getStringWidth(var12) - 2.0F,
               -10 + var2.getScaledHeight() - ((C407)var1).getHeight() + (7 - 10 * (var6 + 1)) - var3,
               new Color(var11.getRed(), var11.getGreen(), var11.getBlue(), 255).getRGB(),
               var4
            );
            var6++;
         }

         offsetValue = var6 * ((C407)var1).getHeight();
      }

      String var13 = "5.12.4 - " + (customFont.isEnabled() ? "" : "§l") + C359.RELEASE.getName() + "§r";
      var13 = var13 + " | " + C359.INSTANCE.getIntentAccount().username;
      var13 = var13 + " (" + C359.INSTANCE.getIntentAccount().client_uid + ")";
      var13 = get(var13);
      float var17 = var2.getScaledWidth() - (((C407)var1).getStringWidth(var13) + 3.0F);
      float var18 = var2.getScaledHeight() - (((C407)var1).getHeight() + 3) - var3;
      C179 var19 = getClientColors();
      float var20 = customFont.isEnabled() ? 0.5F : 1.0F;
      ((C407)var1).drawString(var13, var17 + var20, var18 + var20, -16777216);
      C475.applyGradientHorizontal(var17, var18, ((C407)var1).getStringWidth(var13), 20.0F, 1.0F, (Color)var19.getFirst(), (Color)var19.getSecond(), () -> {
         C333.setAlphaLimit(0.0F);
         var1.drawString(var13, var17, var18, -1);
      });
   }

   private void m1556(C179<Color, Color> var1) {
      boolean var2 = f1746.isEnabled("Info Shadow");
      boolean var3 = f1746.isEnabled("Semi-Bold Info");
      boolean var4 = f1746.isEnabled("White Info");
      String var5 = var3 ? "§l" : "";
      ScaledResolution var6 = new ScaledResolution(mc);
      this.f1751.put("XYZ", Math.round(mc.thePlayer.posX) + " " + Math.round(mc.thePlayer.posY) + " " + Math.round(mc.thePlayer.posZ));
      this.f1751.put("Speed", String.valueOf(this.m1557()));
      this.f1751.put("FPS", String.valueOf(Minecraft.getDebugFPS()));
      if (f1746.isEnabled("Show Ping")) {
         this.f1751.put("Ping", C159.getPing());
         GuiNewChat.chatPos = 10;
      } else {
         GuiNewChat.chatPos = 17;
         this.f1751.remove("Ping");
      }

      Object var7 = tenacityFont20;
      if (!customFont.isEnabled()) {
         var7 = mc.fontRendererObj;
      }

      if (var3) {
         xOffset = ((C407)var7).getStringWidth("§lXYZ: " + this.f1751.get("XYZ"));
      } else {
         xOffset = ((C407)var7).getStringWidth("XYZ: " + this.f1751.get("XYZ"));
      }

      float var8 = (float)(14.5 * GuiChat.openingAnimation.getOutput().floatValue());
      float var9 = customFont.isEnabled() ? 0.5F : 1.0F;
      float var10 = customFont.isEnabled() ? 1.0F : 0.5F;
      float var11 = !customFont.isEnabled() ? -1.0F : 0.0F;
      if (var4) {
         float var12 = ((C407)var7).getHeight() + 2 + var8 + var11;

         for (Entry var14 : this.f1751.entrySet()) {
            ((C407)var7).drawString(get(var5 + (String)var14.getKey() + "§r: " + (String)var14.getValue()), 2.0F, var6.getScaledHeight() - var12, -1, var2);
            var12 += ((C407)var7).getHeight() + var10;
         }
      } else {
         float var19 = ((C407)var7).getHeight() + 2 + var8 + var11;

         for (Entry var22 : this.f1751.entrySet()) {
            if (var2) {
               ((C407)var7).drawString(
                  get((String)var22.getValue()),
                  2.0F + var9 + ((C407)var7).getStringWidth(var5 + (String)var22.getKey() + ":§r "),
                  var6.getScaledHeight() - var19 + var9,
                  -16777216
               );
            }

            ((C407)var7).drawString(
               get((String)var22.getValue()), 2.0F + ((C407)var7).getStringWidth(var5 + (String)var22.getKey() + ":§r "), var6.getScaledHeight() - var19, -1
            );
            var19 += ((C407)var7).getHeight() + var10;
         }

         float var21 = (((C407)var7).getHeight() + 2) * this.f1751.size();
         float var23 = ((C407)var7).getStringWidth(var5 + "Speed:");
         Object var15 = var7;
         if (var2) {
            float var16 = ((C407)var15).getHeight() + 2 + var8 + var11;

            for (Entry var18 : this.f1751.entrySet()) {
               ((C407)var15).drawString(get(var5 + (String)var18.getKey() + ": "), 2.0F + var9, var6.getScaledHeight() - var16 + var9, -16777216);
               var16 += ((C407)var15).getHeight() + var10;
            }
         }

         C475.applyGradientVertical(
            2.0F, var6.getScaledHeight() - (var21 + var8 + var11), var23, var21, 1.0F, (Color)var1.getFirst(), (Color)var1.getSecond(), () -> {
               float var7x = var15.getHeight() + 2 + var8 + var11;

               for (Entry var9x : this.f1751.entrySet()) {
                  var15.drawString(get(var5 + (String)var9x.getKey() + ": "), 2.0F, var6.getScaledHeight() - var7x, -1);
                  var7x += var15.getHeight() + var10;
               }
            }
         );
      }
   }

   private double m1557() {
      double var1 = Math.hypot(mc.thePlayer.posX - mc.thePlayer.prevPosX, mc.thePlayer.posZ - mc.thePlayer.prevPosZ) * mc.timer.timerSpeed * 20.0;
      return Math.round(var1 * 100.0) / 100.0;
   }

   public static C179<Color, Color> getClientColors() {
      return C429.getThemeColors(theme.getMode());
   }

   public static String getCurrentTimeStamp() {
      return new SimpleDateFormat("h:mm a").format(new Date());
   }

   public static String get(String var0) {
      return hudCustomization.getSetting("Lowercase").isEnabled() ? var0.toLowerCase() : var0;
   }

   private void m1558(ScaledResolution var1) {
      if (hudCustomization.getSetting("Armor HUD").isEnabled()) {
         ArrayList var2 = new ArrayList();
         boolean var3 = mc.thePlayer.isEntityAlive() && mc.thePlayer.isInsideOfMaterial(Material.water);
         byte var4 = -94;

         for (int var6 = 3; var6 >= 0; var6--) {
            ItemStack var5;
            if ((var5 = mc.thePlayer.inventory.armorInventory[var6]) != null) {
               var2.add(var5);
            }
         }

         Collections.reverse(var2);

         for (ItemStack var7 : var2) {
            RenderHelper.enableGUIStandardItemLighting();
            var4 += 15;
            GlStateManager.pushMatrix();
            GlStateManager.disableAlpha();
            GlStateManager.clear(256);
            mc.getRenderItem().zLevel = -150.0F;
            int var8 = mc.thePlayer.capabilities.isCreativeMode ? 15 : 0;
            mc.getRenderItem()
               .renderItemAndEffectIntoGUI(
                  var7,
                  -var4 + var1.getScaledWidth() / 2 - 4,
                  (int)(var1.getScaledHeight() - (var3 ? 65 : 55) + var8 - 16.0F * GuiChat.openingAnimation.getOutput().floatValue())
               );
            mc.getRenderItem().zLevel = 0.0F;
            GlStateManager.disableBlend();
            GlStateManager.disableDepth();
            GlStateManager.disableLighting();
            GlStateManager.enableDepth();
            GlStateManager.enableAlpha();
            GlStateManager.popMatrix();
            var7.getEnchantmentTagList();
         }
      }
   }

   public static boolean isRainbowTheme() {
      return theme.is("Custom Theme") && color1.isRainbow();
   }

   public static boolean drawRadialGradients() {
      return hudCustomization.getSetting("Radial Gradients").isEnabled();
   }

   public static void addButtons(List<GuiButton> var0) {
      for (C296.ModuleButton var4 : C296.ModuleButton.values()) {
         if (var4.getSetting().isEnabled()) {
            var0.add(var4.getButton());
         }
      }
   }

   public static void updateButtonStatus() {
      for (C296.ModuleButton var3 : C296.ModuleButton.values()) {
         var3.getButton().enabled = C359.INSTANCE.getModuleCollection().getModule(var3.getModule()).isEnabled();
      }
   }

   public static void handleActionPerformed(GuiButton var0) {
      for (C296.ModuleButton var4 : C296.ModuleButton.values()) {
         if (var4.getButton() == var0) {
            C72 var5 = C359.INSTANCE.getModuleCollection().getModule(var4.getModule());
            if (var5.isEnabled()) {
               var5.toggle();
            }
            break;
         }
      }
   }

   public Color getColor(long var1) {
      float var3 = (float)(var1 % 3000L) / 3000.0F;
      return Color.getHSBColor(var3, 0.8F, 1.0F);
   }

   public static enum ModuleButton {
      AURA(C86.class, C296.f1747.getSetting("Disable KillAura"), new GuiButton(2461, 3, 4, 120, 20, "Disable KillAura")),
      INVMANAGER(C128.class, C296.f1747.getSetting("Disable InvManager"), new GuiButton(2462, 3, 26, 120, 20, "Disable InvManager")),
      CHESTSTEALER(C223.class, C296.f1747.getSetting("Disable ChestStealer"), new GuiButton(2463, 3, 48, 120, 20, "Disable ChestStealer"));

      private final Class<? extends C72> f2937;
      private final C295 f2938;
      private final GuiButton f2939;

      public Class<? extends C72> getModule() {
         return this.f2937;
      }

      public C295 getSetting() {
         return this.f2938;
      }

      public GuiButton getButton() {
         return this.f2939;
      }

      private ModuleButton(Class<? extends C72> var3, C295 var4, GuiButton var5) {
         this.f2937 = var3;
         this.f2938 = var4;
         this.f2939 = var5;
      }
   }
}
