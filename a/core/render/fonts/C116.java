package a.core.render.fonts;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;

public class C116 extends C477 {
   private static final Map<Integer, String> f651 = new HashMap<>();
   private static final DecimalFormat f652 = new DecimalFormat("0.#");
   private final C456 f653 = new C456();
   private static final float f654 = 3.0F;
   private static final float f655 = 22.5F;
   private static final float f656 = 55.0F;
   private static final float f657 = 31.5F;
   private static final float f658 = 4.0F;
   private static final float f659 = 19.5F;
   private static final float f660 = 11.5F;
   private static final float f661 = 10.5F;
   private static final float f662 = 1.0F;
   private static final float f663 = 24.75F;
   private static final float f664 = 4.0F;
   private static final float f665 = 1.6666666F;

   public C116() {
      super("Opal");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      float var5 = tenacityBoldFont14.getStringWidth(var4.getName());
      float var6 = 6.0F + Math.max(50.0F, Math.max(55.0F, var5)) + 22.5F + 1.0F;
      this.setWidth(var6);
      this.setHeight(31.5F);
      C333.setAlphaLimit(0.0F);
      C438.drawRound(var1, var2, var6, 31.5F, 4.0F, true, new Color(9, 9, 9, (int)(80.0F * var3)));
      C438.drawRound(var1, var2, var6, 31.5F, 4.0F, false, new Color(9, 9, 9, (int)(128.0F * var3)));
      int var7 = C132.applyOpacity(-1, var3);
      tenacityBoldFont14.drawString(var4.getName(), var1 + 3.0F + 22.5F, var2 + 9.0F - tenacityBoldFont14.getHeight(), var7);
      float var8 = var4.getAbsorptionAmount();
      String var9 = f652.format(var4.getHealth() + var8);
      float var10 = tenacityFont14.getStringWidth(var9);
      float var11 = tenacityFont14.getStringWidth("♥");
      int var12 = C132.applyOpacity(new Color(255, 194, 71), var3).getRGB();
      tenacityFont14.drawString("♥", var1 + var6 - 7.5F, var2 + 29.0F - tenacityFont14.getHeight(), var12);
      tenacityFont14.drawString(var9, var1 + var6 - 3.0F - var10 - var11 - 0.25F, var2 + 28.5F - tenacityFont14.getHeight(), var7);
      float var13 = Math.max(tenacityFont14.getStringWidth("88."), var10);
      float var14 = var6 - 8.25F - var13 - var11;
      float var15 = var1 + 3.0F - 0.125F;
      float var16 = MathHelper.clamp_float((var4.getHealth() + var8) / (var4.getMaxHealth() + var8), 0.0F, 1.0F);
      this.f653.animate(var16 * var14, 20);
      float var17 = this.f653.getOutput();
      Color var18 = C429.getCurrentTheme().getColors().getFirst();
      Color var19 = C429.getCurrentTheme().getColors().getSecond();
      C438.drawRound(var15, var2 + 24.75F, var14, 4.0F, 1.6666666F, C132.applyOpacity(C132.darker(var19, 0.2F), 0.6F * var3));
      if (var17 > 0.5F) {
         C438.drawGradientHorizontal(
            var15, var2 + 24.75F, var17, 4.0F, 1.6666666F, C132.applyOpacity(C132.darker(var18, 0.4F), var3), C132.applyOpacity(C132.darker(var19, 0.4F), var3)
         );
      }

      if (var16 > 0.01F) {
         float var20 = var16 * var14;
         C438.drawGradientHorizontal(var15, var2 + 24.75F, var20, 4.0F, 1.6666666F, C132.applyOpacity(var18, var3), C132.applyOpacity(var19, var3));
         C438.drawGradientVertical(var15, var2 + 24.75F, var20, 4.0F, 1.6666666F, new Color(0, 0, 0, 0), new Color(0, 0, 0, (int)(0.6F * var3 * 255.0F)));
      }

      float var31 = var1 + 3.0F + 0.25F;
      float var21 = var2 + 3.0F;
      if (var4 instanceof AbstractClientPlayer) {
         C414.initStencilToWrite();
         C438.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, Color.WHITE);
         C414.readStencilBuffer(1);
         C333.resetColor();
         C333.setAlphaLimit(0.0F);
         C333.color(var7);
         this.renderPlayer2D(var31, var21, 19.5F, 19.5F, (AbstractClientPlayer)var4);
         if (var4.hurtTime > 0) {
            float var22 = (float)var4.hurtTime / var4.maxHurtTime;
            float var23 = 1.0F - var22 * 0.6F;
            C438.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, new Color(1.0F, var23, var23, var22 * 0.45F * var3));
         }

         C414.uninitStencilBuffer();
      } else {
         C438.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, new Color(22, 22, 22, (int)(var3 * 210.0F)));
         tenacityBoldFont14.drawCenteredString("?", var31 + 9.75F, var21 + 9.75F - tenacityBoldFont14.getHeight() / 2.0F, var7);
      }

      ArrayList var32 = new ArrayList();

      for (int var33 = 3; var33 >= 0; var33--) {
         var32.add(var4.getCurrentArmor(var33));
      }

      var32.add(var4.getHeldItem());
      Collections.reverse(var32);
      int var34 = var32.size();
      float var24 = var1 + 3.0F + 22.5F - 0.5F;
      float var25 = var2 + 3.0F + 8.5F;

      for (int var26 = 0; var26 < var34; var26++) {
         C438.drawRound(var24 + var26 * 11.5F, var25, 10.5F, 10.5F, 1.0F, new Color(0, 0, 0, (int)(0.2F * var3 * 255.0F)));
      }

      C333.setAlphaLimit(0.0F);
      RenderHelper.enableGUIStandardItemLighting();

      for (int var35 = 0; var35 < var34; var35++) {
         ItemStack var27 = (ItemStack)var32.get(var35);
         if (var27 != null) {
            float var28 = var24 + var35 * 11.5F;
            GlStateManager.pushMatrix();
            GlStateManager.translate(var28 + 0.25F, var25 + 0.25F, 0.0F);
            GlStateManager.scale(0.625F, 0.625F, 0.625F);
            C333.resetColor();
            C258.startBlend();
            mc.getRenderItem().zLevel = -150.0F;
            mc.getRenderItem().renderItemAndEffectIntoGUI(var27, 0, 0);
            mc.getRenderItem().zLevel = 0.0F;
            GlStateManager.disableBlend();
            GlStateManager.popMatrix();
            String var30 = this.m481(var27);
            if (!var30.isEmpty()) {
               GlStateManager.pushMatrix();
               GlStateManager.translate(var28 + 1.5F, var25 + 5.5F, 0.0F);
               GlStateManager.scale(0.5F, 0.5F, 1.0F);
               mc.fontRendererObj.drawStringWithShadow(var30, 0.0F, 0.0F, -1);
               GlStateManager.popMatrix();
            }
         }
      }

      RenderHelper.disableStandardItemLighting();
      GlStateManager.disableLighting();
      GlStateManager.enableDepth();
      GlStateManager.enableAlpha();
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      if (var4) {
         C438.drawGradientHorizontal(
            var1,
            var2,
            this.getWidth(),
            this.getHeight(),
            4.0F,
            C132.applyOpacity(C429.getCurrentTheme().getColors().getFirst(), var3),
            C132.applyOpacity(C429.getCurrentTheme().getColors().getSecond(), var3)
         );
      } else {
         C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 4.0F, C132.applyOpacity(Color.BLACK, var3));
      }
   }

   private String m481(ItemStack var1) {
      if (var1 == null) {
         return "";
      } else {
         Map var2 = EnchantmentHelper.getEnchantments(var1);
         if (var2 != null && !var2.isEmpty()) {
            int var3 = -1;
            int var4 = -1;

            for (Entry var6 : var2.entrySet()) {
               if (f651.containsKey(var6.getKey()) && (Integer)var6.getValue() > var4) {
                  var3 = (Integer)var6.getKey();
                  var4 = (Integer)var6.getValue();
               }
            }

            return var3 == -1 ? "" : f651.get(var3) + var4;
         } else {
            return "";
         }
      }
   }

   static {
      f651.put(Enchantment.protection.effectId, "Pr");
      f651.put(Enchantment.fireProtection.effectId, "Fp");
      f651.put(Enchantment.featherFalling.effectId, "Ff");
      f651.put(Enchantment.blastProtection.effectId, "Bp");
      f651.put(Enchantment.projectileProtection.effectId, "Pp");
      f651.put(Enchantment.respiration.effectId, "Re");
      f651.put(Enchantment.aquaAffinity.effectId, "Aa");
      f651.put(Enchantment.thorns.effectId, "Th");
      f651.put(Enchantment.sharpness.effectId, "Sh");
      f651.put(Enchantment.smite.effectId, "Sm");
      f651.put(Enchantment.baneOfArthropods.effectId, "BoA");
      f651.put(Enchantment.knockback.effectId, "Kb");
      f651.put(Enchantment.fireAspect.effectId, "Fa");
      f651.put(Enchantment.looting.effectId, "Lo");
      f651.put(Enchantment.efficiency.effectId, "Ef");
      f651.put(Enchantment.silkTouch.effectId, "St");
      f651.put(Enchantment.unbreaking.effectId, "Un");
      f651.put(Enchantment.fortune.effectId, "Fo");
      f651.put(Enchantment.power.effectId, "Po");
      f651.put(Enchantment.punch.effectId, "Pu");
      f651.put(Enchantment.flame.effectId, "Fl");
      f651.put(Enchantment.infinity.effectId, "In");
   }
}
