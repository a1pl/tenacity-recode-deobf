package a.core.render.fonts;

import java.awt.Color;
import java.text.DecimalFormat;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.IFontRenderer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class C181 extends C477 {
   private final C456 f1031 = new C456();
   private final DecimalFormat f1032 = new DecimalFormat("0.#");

   public C181() {
      super("Astolfo");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      IFontRenderer var5 = mc.fontRendererObj;
      float var6 = Math.max(110.0F, var5.getStringWidth(var4.getName()) + 70.0F);
      double var7 = MathHelper.clamp_float((var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount()), 0.0F, 1.0F);
      this.setWidth(var6);
      this.setHeight(45.0F);
      Color var9 = C132.applyOpacity(C296.getClientColors().getFirst(), var3);
      Color var10 = C132.applyOpacity(C296.getClientColors().getSecond(), var3);
      C132.applyOpacity(-1, var3);
      Gui.drawRect2(var1, var2, var6, 45.0, new Color(0.0F, 0.0F, 0.0F, 0.6F * var3).getRGB());
      C333.drawGradientRect(
         var1 + 34.0F,
         var2 + 33.0F,
         var1 + var6 - 4.0F,
         var2 + 40.0F,
         var9.darker().darker().darker().darker().getRGB(),
         var10.darker().darker().darker().darker().getRGB()
      );
      float var12 = (float)Math.max(0.0, (var6 - 34.0F) * var7);
      this.f1031.animate(var12, 18);
      float var13 = this.f1031.getOutput();
      C333.drawGradientRect(var1 + 34.0F, var2 + 33.0F, var1 + 30.0F + var13, var2 + 40.0F, var9.darker().darker().getRGB(), var10.darker().darker().getRGB());
      C333.drawGradientRect(var1 + 34.0F, var2 + 33.0F, var1 + 30.0F + Math.min(var12, var13), var2 + 40.0F, var9.getRGB(), var10.getRGB());
      C333.resetColor();
      C333.color(-1, var3);
      GuiInventory.drawEntityOnScreen((int)var1 + 17, (int)var2 + 40, 18, var4.rotationYaw, var4.rotationPitch, var4);
      C333.resetColor();
      C258.startBlend();
      var5.drawStringWithShadow(var4.getName(), var1 + 34.0F, var2 + 4.0F, C132.applyOpacity(-1, (float)Math.max(0.1, (double)var3)));
      GlStateManager.pushMatrix();
      GlStateManager.scale(1.75F, 1.75F, 1.75F);
      C333.setAlphaLimit(0.0F);
      C333.resetColor();
      var5.drawStringWithShadow(
         this.f1032.format(var4.getHealth()) + " ❤",
         (var1 + 34.0F) / 1.75F,
         (var2 + 16.0F) / 1.75F,
         C132.applyOpacity(C296.getClientColors().getFirst(), (float)Math.max(0.1, (double)var3))
      );
      GlStateManager.popMatrix();
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      Gui.drawRect2(var1, var2, this.getWidth(), 45.0, C132.applyOpacity(Color.BLACK.getRGB(), var3));
   }
}
