package a.core.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C139 extends GuiScreen {
   private C148 f788;
   private C43 f789;
   private List<C297> f790;
   public boolean binding;

   @Override
   public void initGui() {
      if (this.f790 == null) {
         this.f790 = new ArrayList<>();

         for (C16 var4 : C16.values()) {
            this.f790.add(new C297(var4));
         }
      }

      this.f789 = new C43(400, 1.0, 2.0F);
      this.f788 = new C43(400, 0.4F, 2.0F);

      for (C297 var6 : this.f790) {
         var6.animation = this.f789;
         var6.openingAnimation = this.f788;
         var6.initGui();
      }

      C359.INSTANCE.getSideGui().initGui();
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1 && !this.binding) {
         this.f788.setDirection(C155.BACKWARDS);
         this.f789.setDirection(C155.BACKWARDS);
         C359.INSTANCE.getSideGui().setFocused(false);
      }

      C359.INSTANCE.getSideGui().keyTyped(var1, var2);
      this.f790.forEach(var2x -> var2x.keyTyped(var1, var2));
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.binding = this.f790.stream().anyMatch(C297::isTyping);
      if (C451.walk.isEnabled() && !this.binding) {
         C230.updateStates();
      }

      if (this.f788.finished(C155.BACKWARDS)) {
         mc.displayGuiScreen(null);
      } else {
         boolean var4 = C359.INSTANCE.getSideGui().isFocused();
         int var5 = var4 ? 0 : var1;
         int var6 = var4 ? 0 : var2;
         ScaledResolution var7 = new ScaledResolution(mc);
         C333.scaleStart(var7.getScaledWidth() / 2.0F, var7.getScaledHeight() / 2.0F, this.f788.getOutput().floatValue() + 0.6F);

         for (C297 var9 : this.f790) {
            var9.drawScreen(var5, var6);
         }

         C333.scaleEnd();
         C165 var10 = C359.INSTANCE.getSideGui();
         var10.getOpenAnimation().setDirection(this.f789.getDirection());
         var10.drawScreen(var1, var2);
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C359.INSTANCE.getSideGui().isFocused();
      C359.INSTANCE.getSideGui().mouseClicked(var1, var2, var3);
      if (!var4) {
         this.f790.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      boolean var4 = C359.INSTANCE.getSideGui().isFocused();
      C359.INSTANCE.getSideGui().mouseReleased(var1, var2, var3);
      if (!var4) {
         this.f790.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
      }
   }

   @Override
   public void onGuiClosed() {
      if (C451.rescale.isEnabled()) {
         mc.gameSettings.guiScale = C451.prevGuiScale;
      }
   }
}
