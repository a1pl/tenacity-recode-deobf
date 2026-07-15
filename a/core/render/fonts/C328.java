package a.core.render.fonts;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.entity.EntityLivingBase;

public class C328 extends C477 {
   public Map<EntityLivingBase, C59> doxMap = new HashMap<>();
   public final C59 thePlayerDox = new C59(mc.thePlayer);
   private final C456 f1978 = new C456();

   public C328() {
      super("Auto-Dox");
   }

   @Override
   public void render(float var1, float var2, float var3, EntityLivingBase var4) {
      C59 var5 = this.doxMap.get(var4);
      if (var5 != null) {
         String var6 = var5.getState();
         C213 var7 = tahomaFont.boldSize(27);
         C213 var8 = tahomaFont.boldSize(16);
         C213 var9 = tahomaFont.size(12);
         C213 var10 = tahomaFont.boldSize(10);
         C213 var11 = tahomaFont.boldSize(14);
         this.setWidth(Math.max(160.0F, var7.getStringWidth(var6) + 40.0F + var8.getStringWidth("DRIVER LICENSE")));
         this.setHeight(80.0F);
         Color var12 = new Color(40, 40, 160, (int)(var3 * 255.0F));
         Color var13 = new Color(220, 75, 60, (int)(var3 * 255.0F));
         Color var14 = C132.applyOpacity(new Color(40, 40, 80), var3);
         C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 3.0F, C132.applyOpacity(new Color(212, 203, 178), var3));
         Color var15 = new Color(255, 221, 0, (int)(var3 * 255.0F));
         Gui.drawRect2(var1 + 10.0F, var2 + 3.0F + var7.getHeight(), this.getWidth() - 25.0F, 0.5, var15.getRGB());
         Gui.drawRect2(var1 + 60.0F, var2 + 6.0F + var7.getHeight(), this.getWidth() - 75.0F, 0.5, var15.getRGB());
         C333.resetColor();
         var7.drawString(var6, var1 + 5.0F, var2 + 3.0F, var12);
         C333.resetColor();
         var9.drawString("USA", var1 + 5.0F + var7.getStringWidth(var6), var2 + 4.0F, var12);
         C333.resetColor();
         var8.drawString("DRIVER LICENSE", var1 + this.getWidth() - (15.0F + var8.getStringWidth("DRIVER LICENSE")), var2 + 5.0F, var12);
         Gui.drawRect2(
            var1 + 5.0F,
            var2 + 5.0F + var7.getHeight(),
            45.0,
            this.getHeight() - (20 + var7.getHeight()),
            new Color(152, 210, 224, (int)(var3 * 255.0F)).getRGB()
         );
         float var16 = var1 + 53.0F;
         float var17 = var2 + 13.0F + var7.getHeight();
         var10.drawString("DL", var16, var17, var14);
         var8.drawString(var5.getLiscenseNumber(), var16 + 9.0F, var17 - 3.0F, var13);
         var10.drawString("EXP", var16, var17 + 9.0F, var14);
         C333.resetColor();
         var11.drawString(var5.getExpirationDate(), var16 + 11.0F, var17 + 7.0F, var13);
         var10.drawString("FN", var16, var17 + 17.5F, var14);
         C333.resetColor();
         var11.drawString(var4.getName(), var16 + 10.0F, var17 + 15.5F, var14);
         C333.resetColor();
         var10.drawString(var5.getTopAddress(), var16, var17 + 23.0F, var14);
         C333.resetColor();
         var10.drawString(var5.getBottomAddress(), var16, var17 + 28.0F, var14);
         C333.resetColor();
         var10.drawString("DOB", var16, var17 + 36.0F, var12);
         C333.resetColor();
         var11.drawString(var5.getDOB(), var16 + 12.0F, var17 + 34.0F, var13);
         var10.drawString("CLASS C", var1 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")), var2 + 28.0F, var14);
         C333.resetColor();
         var10.drawString("SEX " + (var5.isMale() ? "M" : "F"), var1 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")), var2 + 35.0F, var14);
         C333.resetColor();
         var10.drawString("WGT 300 lb", var1 + this.getWidth() - (15.0F + var10.getStringWidth("CLASS C")), var2 + 42.0F, var14);
         C333.resetColor();
         C414.initStencilToWrite();
         Gui.drawRect2(var1 + this.getWidth() - 45.0F, var2 + this.getHeight() - 30.0F, 22.0, 18.0, -1);
         Gui.drawRect2(
            var1 + 5.0F,
            var2 + 5.0F + var7.getHeight(),
            45.0,
            this.getHeight() - (20 + var7.getHeight()),
            new Color(152, 210, 224, (int)(var3 * 255.0F)).getRGB()
         );
         C414.readStencilBuffer(1);
         C333.resetColor();
         C0.renderLayers = false;
         C333.color(-1, var3);
         C258.startBlend();
         GuiInventory.drawEntityOnScreen((int)(var1 + 5.0F + 22.5F), (int)(var2 + 5.0F + var7.getHeight() + 50.0F + 45.0F), 45, 0.0F, 0.0F, var4);
         Gui.drawRect2(var1 + this.getWidth() - 45.0F, var2 + this.getHeight() - 30.0F, 20.0, 18.0, new Color(150, 150, 150, (int)var3 * 120).getRGB());
         C258.startBlend();
         C333.color(Color.GRAY.getRGB(), var3 * 0.5F);
         GuiInventory.drawEntityOnScreen((int)(var1 + this.getWidth() - 35.0F), (int)(var2 + this.getHeight() + 8.0F), 18, 0.0F, 0.0F, var4);
         Gui.drawRect2(var1 + this.getWidth() - 45.0F, var2 + this.getHeight() - 30.0F, 20.0, 18.0, C132.tripleColor(150, var3).getRGB());
         C0.renderLayers = true;
         C414.uninitStencilBuffer();
         float var19 = this.getWidth() - 10.0F;
         float var20 = (var4.getHealth() + var4.getAbsorptionAmount()) / (var4.getMaxHealth() + var4.getAbsorptionAmount());
         float var21 = var19 * var20;
         this.f1978.animate(var21, 18);
         Gui.drawRect2(var1 + 5.0F, var2 + this.getHeight() - 9.0F, var19, 5.0, C132.applyOpacity(var14, 0.5F).getRGB());
         Gui.drawRect2(var1 + 5.0F, var2 + this.getHeight() - 9.0F, this.f1978.getOutput(), 5.0, var12.getRGB());
      }
   }

   @Override
   public void renderEffects(float var1, float var2, float var3, boolean var4) {
      Color var5 = var4 ? new Color(212, 203, 178) : Color.BLACK;
      C438.drawRound(var1, var2, this.getWidth(), this.getHeight(), 3.0F, C132.applyOpacity(var5, var3));
   }
}
