package a.core.render.fonts;

import java.awt.Color;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;

public class C390 extends C72 {
   private final C336 f2366 = C359.INSTANCE.createDrag(this, "playerList", 4.0F, 30.0F);

   public C390() {
      super("PlayerList", C16.RENDER, "Displays a list of players in your world");
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      if (mc.thePlayer != null && mc.theWorld != null) {
         List var2 = mc.theWorld.playerEntities.stream().filter(var0 -> var0 != null && !var0.isDead).collect(Collectors.toList());
         float var3 = 35 + (var2.size() - 1) * (tenacityFont16.getHeight() + 8);
         float var5 = this.f2366.getX();
         float var6 = this.f2366.getY();
         this.f2366.setWidth(169.0F);
         this.f2366.setHeight(var3);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         Gui.drawRect2(var5, var6, 169.0, var3, new Color(0, 0, 0, 60).getRGB());
         Gui.drawRect2(var5, var6, 169.0, 1.0, C296.getClientColors().getFirst().getRGB());
         Gui.drawRect2(var5 + 4.0F, var6 + 17.0F, 161.0, 0.5, -5592406);
         tenacityBoldFont22.drawString("Player List", var5 + 4.0F, var6 + 5.0F, -1, true);
         tenacityFont18.drawString(
            String.valueOf(var2.size() + 1), var5 + 175.0F - tenacityFont18.getStringWidth(String.valueOf(var2.size() + 1)) - 10.0F, var6 + 6.0F, -1, true
         );
         var6 += 18.0F;

         for (int var7 = 0; var7 < var2.size(); var7++) {
            EntityPlayer var8 = (EntityPlayer)var2.get(var7);
            this.m2382(var8, var7, var5, var6);
         }
      }
   }

   private void m2382(EntityPlayer var1, int var2, float var3, float var4) {
      float var5 = tenacityFont16.getHeight() + 8;
      float var6 = var2 * var5;
      float var7 = MathHelper.clamp_float((var1.getHealth() + var1.getAbsorptionAmount()) / (var1.getMaxHealth() + var1.getAbsorptionAmount()), 0.0F, 1.0F);
      Color var8 = var7 > 0.75
         ? new Color(66, 246, 123)
         : (var7 > 0.5 ? new Color(228, 255, 105) : (var7 > 0.35 ? new Color(236, 100, 64) : new Color(255, 65, 68)));
      String var9 = (int)C42.round((double)(var7 * 100.0F), 0.01) + "%";
      tenacityFont16.drawStringWithShadow("§f§l" + var1.getName() + "§r " + var9, var3 + 18.0F, var4 + var6 + tenacityFont16.getMiddleOfBox(var5), var8);
      float var10 = var3 + 4.0F;
      float var12 = var4 + var6 + var5 / 2.0F - 6.0F;
      C333.resetColor();
      C333.scaleStart(var10, var12, 0.35F);
      mc.getTextureManager().bindTexture(((AbstractClientPlayer)var1).getLocationSkin());
      Gui.drawTexturedModalRect(var10, var12, 32, 32, 32, 32);
      C333.scaleEnd();
      if (var1 == mc.thePlayer) {
         tenacityFont18.drawStringWithShadow(
            "*", var3 + 139.0F - tenacityFont18.getStringWidth("*"), var4 + var6 + 6.75F, C296.getClientColors().getFirst().getRGB()
         );
      }
   }
}
