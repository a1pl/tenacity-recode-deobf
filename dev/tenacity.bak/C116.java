package dev.tenacity;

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

public class C116 extends C480 {
    private static final Map<Integer, String> f678 = new HashMap<>();
    private static final DecimalFormat f679 = new DecimalFormat("0.#");
    private final C459 f680 = new C459();
    private static final float f681 = 3.0F;
    private static final float f682 = 22.5F;
    private static final float f683 = 55.0F;
    private static final float f684 = 31.5F;
    private static final float f685 = 4.0F;
    private static final float f686 = 19.5F;
    private static final float f687 = 11.5F;
    private static final float f688 = 10.5F;
    private static final float f689 = 1.0F;
    private static final float f690 = 24.75F;
    private static final float f691 = 4.0F;
    private static final float f692 = 1.6666666F;

    public C116() {
        super("Opal");
    }

    @Override
    public void render(float par0, float par1, float par2, EntityLivingBase par3) {
        float var5 = tenacityBoldFont14.getStringWidth(par3.getName());
        float var6 = 6.0F + Math.max(50.0F, Math.max(55.0F, var5)) + 22.5F + 1.0F;
        this.setWidth(var6);
        this.setHeight(31.5F);
        C335.setAlphaLimit(0.0F);
        C441.drawRound(par0, par1, var6, 31.5F, 4.0F, true, new Color(9, 9, 9, (int)(80.0F * par2)));
        C441.drawRound(par0, par1, var6, 31.5F, 4.0F, false, new Color(9, 9, 9, (int)(128.0F * par2)));
        int var7 = C132.applyOpacity(-1, par2);
        tenacityBoldFont14.drawString(
            par3.getName(), par0 + 3.0F + 22.5F, par1 + 9.0F - tenacityBoldFont14.getHeight(), var7
        );
        float var8 = par3.getAbsorptionAmount();
        String var9 = f679.format(par3.getHealth() + var8);
        float var10 = tenacityFont14.getStringWidth(var9);
        float var11 = tenacityFont14.getStringWidth("♥");
        int var12 = C132.applyOpacity(new Color(255, 194, 71), par2).getRGB();
        tenacityFont14.drawString("♥", par0 + var6 - 7.5F, par1 + 29.0F - tenacityFont14.getHeight(), var12);
        tenacityFont14.drawString(
            var9, par0 + var6 - 3.0F - var10 - var11 - 0.25F, par1 + 28.5F - tenacityFont14.getHeight(), var7
        );
        float var13 = Math.max(tenacityFont14.getStringWidth("88."), var10);
        float var14 = var6 - 8.25F - var13 - var11;
        float var15 = par0 + 3.0F - 0.125F;
        float var16 = MathHelper.clamp_float((par3.getHealth() + var8) / (par3.getMaxHealth() + var8), 0.0F, 1.0F);
        this.f680.animate(var16 * var14, 20);
        float var17 = this.f680.getOutput();
        Color var18 = C432.getCurrentTheme().getColors().getFirst();
        Color var19 = C432.getCurrentTheme().getColors().getSecond();
        C441.drawRound(
            var15, par1 + 24.75F, var14, 4.0F, 1.6666666F, C132.applyOpacity(C132.darker(var19, 0.2F), 0.6F * par2)
        );
        if (var17 > 0.5F) {
            C441.drawGradientHorizontal(
                var15,
                par1 + 24.75F,
                var17,
                4.0F,
                1.6666666F,
                C132.applyOpacity(C132.darker(var18, 0.4F), par2),
                C132.applyOpacity(C132.darker(var19, 0.4F), par2)
            );
        }

        if (var16 > 0.01F) {
            float var20 = var16 * var14;
            C441.drawGradientHorizontal(
                var15,
                par1 + 24.75F,
                var20,
                4.0F,
                1.6666666F,
                C132.applyOpacity(var18, par2),
                C132.applyOpacity(var19, par2)
            );
            C441.drawGradientVertical(
                var15,
                par1 + 24.75F,
                var20,
                4.0F,
                1.6666666F,
                new Color(0, 0, 0, 0),
                new Color(0, 0, 0, (int)(0.6F * par2 * 255.0F))
            );
        }

        float var31 = par0 + 3.0F + 0.25F;
        float var21 = par1 + 3.0F;
        if (par3 instanceof AbstractClientPlayer) {
            C417.initStencilToWrite();
            C441.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, Color.WHITE);
            C417.readStencilBuffer(1);
            C335.resetColor();
            C335.setAlphaLimit(0.0F);
            C335.color(var7);
            this.renderPlayer2D(var31, var21, 19.5F, 19.5F, (AbstractClientPlayer)par3);
            if (par3.hurtTime > 0) {
                float var22 = (float)par3.hurtTime / par3.maxHurtTime;
                float var23 = 1.0F - var22 * 0.6F;
                C441.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, new Color(1.0F, var23, var23, var22 * 0.45F * par2));
            }

            C417.uninitStencilBuffer();
        } else {
            C441.drawRound(var31, var21, 19.5F, 19.5F, 2.0F, new Color(22, 22, 22, (int)(par2 * 210.0F)));
            tenacityBoldFont14.drawCenteredString(
                "?", var31 + 9.75F, var21 + 9.75F - tenacityBoldFont14.getHeight() / 2.0F, var7
            );
        }

        ArrayList var32 = new ArrayList();

        for (int var33 = 3; var33 >= 0; var33--) {
            var32.add(par3.getCurrentArmor(var33));
        }

        var32.add(par3.getHeldItem());
        Collections.reverse(var32);
        int var34 = var32.size();
        float var24 = par0 + 3.0F + 22.5F - 0.5F;
        float var25 = par1 + 3.0F + 8.5F;

        for (int var26 = 0; var26 < var34; var26++) {
            C441.drawRound(
                var24 + var26 * 11.5F, var25, 10.5F, 10.5F, 1.0F, new Color(0, 0, 0, (int)(0.2F * par2 * 255.0F))
            );
        }

        C335.setAlphaLimit(0.0F);
        RenderHelper.enableGUIStandardItemLighting();

        for (int var35 = 0; var35 < var34; var35++) {
            ItemStack var27 = (ItemStack)var32.get(var35);
            if (var27 != null) {
                float var28 = var24 + var35 * 11.5F;
                float var29 = var25;
                GlStateManager.pushMatrix();
                GlStateManager.translate(var28 + 0.25F, var29 + 0.25F, 0.0F);
                GlStateManager.scale(0.625F, 0.625F, 0.625F);
                C335.resetColor();
                C261.startBlend();
                mc.getRenderItem().zLevel = -150.0F;
                mc.getRenderItem().renderItemAndEffectIntoGUI(var27, 0, 0);
                mc.getRenderItem().zLevel = 0.0F;
                GlStateManager.disableBlend();
                GlStateManager.popMatrix();
                String var30 = this.m496(var27);
                if (!var30.isEmpty()) {
                    GlStateManager.pushMatrix();
                    GlStateManager.translate(var28 + 1.5F, var29 + 5.5F, 0.0F);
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
    public void renderEffects(float par0, float par1, float par2, boolean par3) {
        if (par3) {
            C441.drawGradientHorizontal(
                par0,
                par1,
                this.getWidth(),
                this.getHeight(),
                4.0F,
                C132.applyOpacity(C432.getCurrentTheme().getColors().getFirst(), par2),
                C132.applyOpacity(C432.getCurrentTheme().getColors().getSecond(), par2)
            );
        } else {
            C441.drawRound(par0, par1, this.getWidth(), this.getHeight(), 4.0F, C132.applyOpacity(Color.BLACK, par2));
        }
    }

    private String m496(ItemStack par0) {
        if (par0 == null) {
            return "";
        }

        Map var2 = EnchantmentHelper.getEnchantments(par0);
        if (var2 != null && !var2.isEmpty()) {
            int var3 = -1;
            int var4 = -1;

            for (Entry var6 : var2.entrySet()) {
                if (f678.containsKey(var6.getKey()) && (Integer)var6.getValue() > var4) {
                    var3 = (Integer)var6.getKey();
                    var4 = (Integer)var6.getValue();
                }
            }

            return var3 == -1 ? "" : f678.get(var3) + var4;
        } else {
            return "";
        }
    }

    static {
        f678.put(Enchantment.protection.effectId, "Pr");
        f678.put(Enchantment.fireProtection.effectId, "Fp");
        f678.put(Enchantment.featherFalling.effectId, "Ff");
        f678.put(Enchantment.blastProtection.effectId, "Bp");
        f678.put(Enchantment.projectileProtection.effectId, "Pp");
        f678.put(Enchantment.respiration.effectId, "Re");
        f678.put(Enchantment.aquaAffinity.effectId, "Aa");
        f678.put(Enchantment.thorns.effectId, "Th");
        f678.put(Enchantment.sharpness.effectId, "Sh");
        f678.put(Enchantment.smite.effectId, "Sm");
        f678.put(Enchantment.baneOfArthropods.effectId, "BoA");
        f678.put(Enchantment.knockback.effectId, "Kb");
        f678.put(Enchantment.fireAspect.effectId, "Fa");
        f678.put(Enchantment.looting.effectId, "Lo");
        f678.put(Enchantment.efficiency.effectId, "Ef");
        f678.put(Enchantment.silkTouch.effectId, "St");
        f678.put(Enchantment.unbreaking.effectId, "Un");
        f678.put(Enchantment.fortune.effectId, "Fo");
        f678.put(Enchantment.power.effectId, "Po");
        f678.put(Enchantment.punch.effectId, "Pu");
        f678.put(Enchantment.flame.effectId, "Fl");
        f678.put(Enchantment.infinity.effectId, "In");
    }
}
