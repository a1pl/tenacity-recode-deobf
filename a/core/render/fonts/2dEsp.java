package a.core.render.fonts;

import java.awt.Color;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.StringUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector4f;

public class C26 extends C72 {
   private final C214 f2808 = new C214("Valid Entities", new C295("Players", true), new C295("Animals", true), new C295("Mobs", true));
   private final C295 f2809 = new C295("Minecraft Font", true);
   public final C295 boxEsp = new C295("Box", true);
   private final C52 f2810 = new C52("Box Mode", "Sync", "Sync", "Custom");
   private final C96 f2811 = new C96("Box Color", Color.PINK);
   private final C295 f2812 = new C295("Item Held Text", true);
   private final C295 f2813 = new C295("Equipment", true);
   private final C60 f2814 = new C60("Equipment Render Distance", 64.0, 64.0, 4.0, 1.0);
   private final C295 f2815 = new C295("Health Bar", true);
   private final C52 f2816 = new C52("Health Bar Mode", "Color", "Health", "Color");
   private final C295 f2817 = new C295("Health Bar Text", true);
   private final C295 f2818 = new C295("Nametags", true);
   private final C60 f2819 = new C60("Tag Scale", 0.75, 1.0, 0.35, 0.05);
   private final C295 f2820 = new C295("Red Tags", false);
   private final C214 f2821 = new C214(
      "Nametag Settings",
      this.f2820,
      new C295("Formatted Tags", false),
      new C295("Add PostProcessing", false),
      new C295("Health Text", true),
      new C295("Background", true),
      new C295("Red Background", false),
      new C295("Round", true)
   );
   private final C295 f2822 = new C295("Performance Mode", false);
   private final ArrayDeque<C26.EntityRenderEntry> f2823 = new ArrayDeque<>(32);
   private final ArrayList<C26.EntityRenderEntry> f2824 = new ArrayList<>(32);
   private static final int f2825 = new Color(66, 246, 123).getRGB();
   private static final int f2826 = new Color(228, 255, 105).getRGB();
   private static final int f2827 = new Color(236, 100, 64).getRGB();
   private static final int f2828 = new Color(255, 65, 68).getRGB();
   private static final int f2829 = new Color(0, 0, 0, 180).getRGB();
   private static final Color f2830 = new Color(10, 10, 10, 130);
   private static final double f2831 = 2304.0;
   private static final int f2832 = 24;
   private static final Comparator<C26.EntityRenderEntry> f2833 = Comparator.comparingDouble(var0 -> var0.distSq);
   private final NumberFormat f2834 = new DecimalFormat("0.#");
   private Color f2835 = Color.BLACK;
   private Color f2836 = Color.BLACK;
   private Color f2837 = Color.BLACK;
   private Color f2838 = Color.BLACK;

   public C26() {
      super("2D ESP", C16.RENDER, "Draws a box in 2D space around entitys");
      this.f2810.addParent(this.boxEsp, C381.BOOLEAN_CONDITION);
      this.f2811.addParent(this.f2810, var0 -> var0.is("Custom"));
      this.f2819.addParent(this.f2818, C381.BOOLEAN_CONDITION);
      this.f2821.addParent(this.f2818, C381.BOOLEAN_CONDITION);
      this.f2816.addParent(this.f2815, C381.BOOLEAN_CONDITION);
      this.f2817.addParent(this.f2815, C381.BOOLEAN_CONDITION);
      this.f2814.addParent(this.f2813, C381.BOOLEAN_CONDITION);
      this.addSettings(
         this.f2808,
         this.f2809,
         this.boxEsp,
         this.f2810,
         this.f2811,
         this.f2812,
         this.f2815,
         this.f2816,
         this.f2817,
         this.f2813,
         this.f2814,
         this.f2818,
         this.f2819,
         this.f2821,
         this.f2822
      );
   }

   private C26.EntityRenderEntry m2946() {
      C26.EntityRenderEntry var1 = this.f2823.pollFirst();
      return var1 != null ? var1 : new C26.EntityRenderEntry();
   }

   private void m2947(C26.EntityRenderEntry var1) {
      var1.entity = null;
      var1.living = null;
      var1.nametagText = null;
      this.f2823.offerFirst(var1);
   }

   private void m2948() {
      for (int var1 = 0; var1 < this.f2824.size(); var1++) {
         this.m2947(this.f2824.get(var1));
      }

      this.f2824.clear();
   }

   private static int m2949(float var0) {
      if (var0 > 0.75F) {
         return f2825;
      } else if (var0 > 0.5F) {
         return f2826;
      } else {
         return var0 > 0.35F ? f2827 : f2828;
      }
   }

   @Override
   public void onNametagRenderEvent(C101 var1) {
      if (this.f2818.isEnabled()) {
         var1.cancel();
      }
   }

   @Override
   public void onRender3DEvent(C363 var1) {
      this.m2948();
      if (mc.theWorld != null && mc.thePlayer != null) {
         boolean var2 = this.f2818.isEnabled();
         boolean var3 = this.f2809.isEnabled();
         boolean var4 = this.f2821.getSetting("Formatted Tags").isEnabled();
         boolean var5 = this.f2821.getSetting("Health Text").isEnabled();
         boolean var6 = this.f2820.isEnabled();
         boolean var7 = this.f2822.isEnabled();
         Object var8 = var3 ? mc.fontRendererObj : tenacityBoldFont20;
         double var9 = mc.thePlayer.posX;
         double var11 = mc.thePlayer.posY;
         double var13 = mc.thePlayer.posZ;
         StringBuilder var15 = new StringBuilder(48);

         for (Entity var17 : mc.theWorld.loadedEntityList) {
            if (this.m2951(var17)) {
               double var18 = var17.posX - var9;
               double var20 = var17.posY - var11;
               double var22 = var17.posZ - var13;
               double var24 = var18 * var18 + var20 * var20 + var22 * var22;
               if ((!var7 || !(var24 > 2304.0)) && C169.isInView(var17)) {
                  C26.EntityRenderEntry var26 = this.m2946();
                  if (C169.getEntityPositionsOn2D(var17, var26.pos) && var26.pos.x != Float.MAX_VALUE) {
                     var26.entity = var17;
                     var26.distSq = var24;
                     var26.living = var17 instanceof EntityLivingBase ? (EntityLivingBase)var17 : null;
                     if (var26.living != null) {
                        EntityLivingBase var27 = var26.living;
                        var26.healthFraction = var27.getHealth() / var27.getMaxHealth();
                        var26.healthColorRGB = m2949(var26.healthFraction);
                        if (var2) {
                           String var28 = var4
                              ? var27.getDisplayName().getFormattedText()
                              : StringUtils.stripControlCodes(var27.getDisplayName().getUnformattedText());
                           var15.setLength(0);
                           var15.append(C293.isFriend(var27.getName()) ? "§d" : (var6 ? "§c" : "§f"));
                           var15.append(var28);
                           if (var5) {
                              var15.append(" §7[§r").append(this.f2834.format((double)var27.getHealth())).append(" HP§7]");
                           }

                           var26.nametagText = var15.toString();
                           var26.nametagTextWidth = ((C407)var8).getStringWidth(var26.nametagText);
                        } else {
                           var26.nametagText = null;
                           var26.nametagTextWidth = 0.0F;
                        }
                     } else {
                        var26.nametagText = null;
                        var26.nametagTextWidth = 0.0F;
                        var26.healthFraction = 0.0F;
                        var26.healthColorRGB = f2825;
                     }

                     this.f2824.add(var26);
                  } else {
                     this.m2947(var26);
                  }
               }
            }
         }

         if (var7 && this.f2824.size() > 24) {
            Collections.sort(this.f2824, f2833);

            for (int var29 = this.f2824.size() - 1; var29 >= 24; var29--) {
               this.m2947(this.f2824.remove(var29));
            }
         }
      }
   }

   @Override
   public void onShaderEvent(C212 var1) {
      if (!this.f2824.isEmpty()) {
         if (this.f2818.isEnabled()) {
            if (this.f2821.getSetting("Add PostProcessing").isEnabled()) {
               boolean var2 = this.f2809.isEnabled();
               boolean var3 = this.f2821.getSetting("Round").isEnabled();
               boolean var4 = this.f2821.getSetting("Red Background").isEnabled();
               Object var5 = var2 ? mc.fontRendererObj : tenacityBoldFont20;
               double var6 = this.f2819.getValue();
               double var8 = ((C407)var5).getHeight() * var6;
               Color var10 = var4 ? Color.RED : Color.BLACK;
               int var11 = var10.getRGB();
               int var12 = 0;

               for (int var13 = this.f2824.size(); var12 < var13; var12++) {
                  C26.EntityRenderEntry var14 = this.f2824.get(var12);
                  if (var14.living != null && var14.nametagText != null) {
                     Vector4f var15 = var14.pos;
                     float var16 = var15.getX();
                     float var17 = var15.getY();
                     float var18 = var15.getZ();
                     float var19 = var14.nametagTextWidth;
                     float var20 = var16 + (var18 - var16) / 2.0F;
                     var20 = (float)(var20 - var19 * var6 / 2.0);
                     GL11.glPushMatrix();
                     GL11.glTranslated(var20, var17 - (var8 + 2.0), 0.0);
                     GL11.glScaled(var6, var6, 1.0);
                     GL11.glTranslated(-var20, -(var17 - (var8 + 2.0)), 0.0);
                     C333.resetColor();
                     C258.startBlend();
                     if (var3) {
                        C438.drawRound(var20 - 3.0F, (float)(var17 - (var8 + 7.0)), var19 + 6.0F, (float)(var8 / var6 + 4.0), 4.0F, var10);
                     } else {
                        Gui.drawRect2(var20 - 3.0F, (float)(var17 - (var8 + 7.0)), var19 + 6.0F, var8 / var6 + 4.0, var11);
                     }

                     GL11.glPopMatrix();
                  }
               }
            }
         }
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      if (this.f2810.is("Custom")) {
         if (this.f2811.isRainbow()) {
            this.f2835 = this.f2811.getRainbow().getColor(0);
            this.f2836 = this.f2811.getRainbow().getColor(90);
            this.f2837 = this.f2811.getRainbow().getColor(180);
            this.f2838 = this.f2811.getRainbow().getColor(270);
         } else {
            this.m2950(C179.of(this.f2811.getColor(), this.f2811.getAltColor()));
         }
      } else if (C296.isRainbowTheme()) {
         this.f2835 = C296.color1.getRainbow().getColor(0);
         this.f2836 = C296.color1.getRainbow().getColor(90);
         this.f2837 = C296.color1.getRainbow().getColor(180);
         this.f2838 = C296.color1.getRainbow().getColor(270);
      } else {
         this.m2950(C296.getClientColors());
      }

      if (!this.f2824.isEmpty()) {
         boolean var2 = this.f2818.isEnabled();
         boolean var3 = this.f2812.isEnabled();
         boolean var4 = this.f2813.isEnabled();
         boolean var5 = this.f2815.isEnabled();
         boolean var6 = this.f2816.is("Color");
         boolean var7 = this.f2817.isEnabled();
         boolean var8 = this.boxEsp.isEnabled();
         boolean var9 = this.f2809.isEnabled();
         boolean var10 = this.f2821.getSetting("Background").isEnabled();
         boolean var11 = this.f2821.getSetting("Red Background").isEnabled();
         boolean var12 = this.f2821.getSetting("Round").isEnabled();
         Object var13 = var9 ? mc.fontRendererObj : tenacityBoldFont20;
         double var14 = this.f2819.getValue();
         double var16 = ((C407)var13).getHeight() * var14;
         float var10000 = (float)var16;
         Color var19 = var11 ? C132.applyOpacity(Color.RED, 0.65F) : f2830;
         int var20 = var19.getRGB();
         double var21 = this.f2814.getValue();
         double var23 = var21 * var21;
         int var25 = 0;

         for (int var26 = this.f2824.size(); var25 < var26; var25++) {
            C26.EntityRenderEntry var27 = this.f2824.get(var25);
            Vector4f var28 = var27.pos;
            float var29 = var28.getX();
            float var30 = var28.getY();
            float var31 = var28.getZ();
            float var32 = var28.getW();
            if (var27.living != null) {
               EntityLivingBase var33 = var27.living;
               if (var2 && var27.nametagText != null) {
                  String var34 = var27.nametagText;
                  float var35 = var27.nametagTextWidth;
                  int var36 = var27.healthColorRGB;
                  float var37 = var29 + (var31 - var29) / 2.0F;
                  var37 = (float)(var37 - var35 * var14 / 2.0);
                  GL11.glPushMatrix();
                  GL11.glTranslated(var37, var30 - (var16 + 2.0), 0.0);
                  GL11.glScaled(var14, var14, 1.0);
                  GL11.glTranslated(-var37, -(var30 - (var16 + 2.0)), 0.0);
                  if (var10) {
                     if (var12) {
                        C438.drawRound(var37 - 3.0F, (float)(var30 - (var16 + 7.0)), var35 + 6.0F, (float)(var16 / var14 + 4.0), 4.0F, var19);
                     } else {
                        Gui.drawRect2(var37 - 3.0F, (float)(var30 - (var16 + 7.0)), var35 + 6.0F, var16 / var14 + 4.0, var20);
                     }
                  }

                  C333.resetColor();
                  if (var9) {
                     C333.resetColor();
                     mc.fontRendererObj.drawString(StringUtils.stripControlCodes(var34), var37 + 0.5F, (float)(var30 - (var16 + 4.0)) + 0.5F, Color.BLACK);
                     C333.resetColor();
                     mc.fontRendererObj.drawString(var34, var37, (float)(var30 - (var16 + 4.0)), var36);
                  } else {
                     tenacityBoldFont20.drawSmoothStringWithShadow(var34, var37, (float)(var30 - (var16 + 5.0)), var36);
                  }

                  GL11.glPopMatrix();
               }

               boolean var46 = var27.distSq <= var23;
               if (var3 && var46 && var33.getHeldItem() != null) {
                  String var49 = var33.getHeldItem().getDisplayName();
                  float var53 = ((C407)var13).getStringWidth(var49);
                  float var38 = var29 + (var31 - var29) / 2.0F;
                  var38 -= var53 * 0.5F / 2.0F;
                  GL11.glPushMatrix();
                  GL11.glTranslated(var38, var32 + 4.0F, 0.0);
                  GL11.glScaled(0.5, 0.5, 1.0);
                  GL11.glTranslated(-var38, -(var32 + 4.0F), 0.0);
                  GlStateManager.bindTexture(0);
                  C333.resetColor();
                  Gui.drawRect2(var38 - 3.0F, var32 + 1.0F, var53 + 6.0F, ((C407)var13).getHeight() + 5, f2830.getRGB());
                  if (var9) {
                     mc.fontRendererObj.drawStringWithShadow(var49, var38, var32 + 4.0F, -1);
                  } else {
                     tenacityBoldFont20.drawSmoothStringWithShadow(var49, var38, var32 + 4.0F, -1);
                  }

                  GL11.glPopMatrix();
               }

               if (var4 && var46) {
                  float var50 = var31 + 5.0F;
                  float var54 = var30 - 1.0F;
                  GL11.glPushMatrix();
                  GL11.glTranslated(var50, var54, 0.0);
                  GL11.glScaled(0.4F, 0.4F, 1.0);
                  GL11.glTranslated(-var50, -var30, 0.0);
                  C333.resetColor();
                  RenderHelper.enableGUIStandardItemLighting();
                  float var57 = 0.0F;
                  float var39 = var32 - var30 - 2.0F;

                  for (int var40 = 3; var40 >= 0; var40--) {
                     if (var33.getCurrentArmor(var40) == null) {
                        var57 += var39 / 3.0F / 0.4F;
                     } else {
                        mc.getRenderItem().renderItemAndEffectIntoGUI(var33.getCurrentArmor(var40), (int)var50, (int)(var54 + var57));
                        var57 += var39 / 3.0F / 0.4F;
                     }
                  }

                  RenderHelper.disableStandardItemLighting();
                  GL11.glPopMatrix();
               }

               if (var5) {
                  float var47 = var27.healthFraction;
                  int var51 = var27.healthColorRGB;
                  float var55 = var32 - var30 + 1.0F;
                  Gui.drawRect2(var29 - 3.5F, var30 - 0.5F, 2.0, var55 + 1.0F, f2829);
                  if (var6) {
                     C475.drawGradientTB(var29 - 3.0F, var30, 1.0F, var55, 0.3F, this.f2835, this.f2838);
                     C475.drawGradientTB(var29 - 3.0F, var30 + (var55 - var55 * var47), 1.0F, var55 * var47, 1.0F, this.f2835, this.f2838);
                  } else {
                     Gui.drawRect2(var29 - 3.0F, var30, 1.0, var55, C132.applyOpacity(new Color(var51, true), 0.3F).getRGB());
                     Gui.drawRect2(var29 - 3.0F, var30 + (var55 - var55 * var47), 1.0, var55 * var47, var51);
                  }

                  if (var7) {
                     var47 *= 100.0F;
                     String var58 = String.valueOf(C42.round((double)var47, 1)).substring(0, var47 == 100.0F ? 3 : 2);
                     String var59 = var58 + "%";
                     float var42 = var29 - (((C407)var13).getStringWidth(var59) / 2.0F + 2.0F);
                     float var43 = var9 ? (float)(mc.fontRendererObj.FONT_HEIGHT * 0.5) : (float)(tenacityBoldFont20.getHeight() * 0.5);
                     float var44 = var55 - var43;
                     float var45 = var30 + (var44 - var44 * (var47 / 100.0F));
                     GL11.glPushMatrix();
                     GL11.glTranslated(var42 - 5.0F, var45, 1.0);
                     GL11.glScaled(0.5, 0.5, 1.0);
                     GL11.glTranslated(-(var42 - 5.0F), -var45, 1.0);
                     if (var9) {
                        mc.fontRendererObj.drawStringWithShadow(var59, var42, var45, -1);
                     } else {
                        tenacityBoldFont20.drawSmoothStringWithShadow(var59, var42, var45, -1);
                     }

                     GL11.glPopMatrix();
                  }
               }
            }

            if (var8) {
               C333.resetColor();
               C475.drawGradientLR(var29, var30, var31 - var29, 1.0F, 1.0F, this.f2835, this.f2836);
               C475.drawGradientTB(var29, var30, 1.0F, var32 - var30, 1.0F, this.f2835, this.f2838);
               C475.drawGradientLR(var29, var32, var31 - var29, 1.0F, 1.0F, this.f2838, this.f2837);
               C475.drawGradientTB(var31, var30, 1.0F, var32 - var30 + 1.0F, 1.0F, this.f2836, this.f2837);
               Gui.drawRect2(var29 - 0.5F, var30 - 0.5F, var31 - var29 + 2.0F, 0.5, Color.BLACK.getRGB());
               Gui.drawRect2(var29 - 0.5F, var30, 0.5, var32 - var30 + 1.0F, Color.BLACK.getRGB());
               Gui.drawRect2(var29 - 0.5F, var32 + 1.0F, var31 - var29 + 2.0F, 0.5, Color.BLACK.getRGB());
               Gui.drawRect2(var31 + 1.0F, var30, 0.5, var32 - var30 + 1.0F, Color.BLACK.getRGB());
               Gui.drawRect2(var29 + 1.0F, var30 + 1.0F, var31 - var29 - 1.0F, 0.5, Color.BLACK.getRGB());
               Gui.drawRect2(var29 + 1.0F, var30 + 1.0F, 0.5, var32 - var30 - 1.0F, Color.BLACK.getRGB());
               Gui.drawRect2(var29 + 1.0F, var32 - 0.5F, var31 - var29 - 1.0F, 0.5, Color.BLACK.getRGB());
               Gui.drawRect2(var31 - 0.5F, var30 + 1.0F, 0.5, var32 - var30 - 1.0F, Color.BLACK.getRGB());
            }
         }
      }
   }

   private void m2950(C179<Color, Color> var1) {
      this.f2835 = C132.interpolateColorsBackAndForth(15, 0, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2836 = C132.interpolateColorsBackAndForth(15, 90, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2837 = C132.interpolateColorsBackAndForth(15, 180, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
      this.f2838 = C132.interpolateColorsBackAndForth(15, 270, (Color)var1.getFirst(), (Color)var1.getSecond(), false);
   }

   private boolean m2951(Entity var1) {
      if (var1.isDead) {
         return false;
      } else if (var1.isInvisible() && !(var1 instanceof EntityPlayer)) {
         return false;
      } else if (this.f2808.getSetting("Players").isEnabled() && var1 instanceof EntityPlayer) {
         return var1 == mc.thePlayer ? mc.gameSettings.thirdPersonView != 0 : !var1.getDisplayName().getUnformattedText().contains("[NPC");
      } else {
         return this.f2808.getSetting("Animals").isEnabled() && var1 instanceof EntityAnimal
            ? true
            : this.f2808.getSetting("mobs").isEnabled() && var1 instanceof EntityMob;
      }
   }

   private static final class EntityRenderEntry {
      Entity entity;
      EntityLivingBase living;
      final Vector4f pos = new Vector4f();
      String nametagText;
      float nametagTextWidth;
      int healthColorRGB;
      float healthFraction;
      double distSq;

      private EntityRenderEntry() {
      }
   }
}
