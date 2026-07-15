package a.core.render.effects;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C224 extends GuiScreen {
   private final C179<C148, C148> f1291 = C179.of(new C43(400, 1.0, 2.0F), new C43(400, 0.4F, 2.0F));
   private List<C458> f1292;
   public boolean binding;
   public static boolean gradient;

   @Override
   public void onDrag(int var1, int var2) {
      for (C458 var4 : this.f1292) {
         var4.onDrag(var1, var2);
      }

      C359.INSTANCE.getSideGui().onDrag(var1, var2);
   }

   @Override
   public void initGui() {
      this.f1291.use((var0, var1) -> {
         var0.setDirection(C155.FORWARDS);
         var1.setDirection(C155.FORWARDS);
      });
      if (this.f1292 == null) {
         this.f1292 = new ArrayList<>();

         for (C16 var4 : C16.values()) {
            this.f1292.add(new C458(var4, this.f1291));
         }
      }

      C359.INSTANCE.getSideGui().initGui();
      C359.INSTANCE.getSearchBar().initGui();

      for (C458 var6 : this.f1292) {
         var6.initGui();
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1 && !this.binding) {
         if (C359.INSTANCE.getSearchBar().isFocused()) {
            C359.INSTANCE.getSearchBar().getSearchField().setText("");
            C359.INSTANCE.getSearchBar().getSearchField().setFocused(false);
            return;
         }

         if (C359.INSTANCE.getSideGui().isFocused()) {
            C359.INSTANCE.getSideGui().setFocused(false);
            return;
         }

         C359.INSTANCE.getSearchBar().getOpenAnimation().setDirection(C155.BACKWARDS);
         this.f1291.use((var0, var1x) -> {
            var0.setDirection(C155.BACKWARDS);
            var1x.setDirection(C155.BACKWARDS);
         });
      }

      C359.INSTANCE.getSideGui().keyTyped(var1, var2);
      C359.INSTANCE.getSearchBar().keyTyped(var1, var2);
      this.f1292.forEach(var2x -> var2x.keyTyped(var1, var2));
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      this.binding = this.f1292.stream().anyMatch(C458::isTyping)
         || C359.INSTANCE.getSideGui().isFocused() && C359.INSTANCE.getSideGui().typing
         || C359.INSTANCE.getSearchBar().isTyping();
      if (C451.walk.isEnabled() && !this.binding) {
         C230.updateStates();
      }

      if (this.f1291.getSecond().finished(C155.BACKWARDS)) {
         mc.displayGuiScreen(null);
      } else {
         gradient = C429.getCurrentTheme().isGradient() || C451.gradient.isEnabled();
         boolean var4 = C359.INSTANCE.getSideGui().isFocused() || C359.INSTANCE.getSearchBar().isTyping();
         int var5 = var4 ? 0 : var1;
         int var6 = var4 ? 0 : var2;
         ScaledResolution var7 = new ScaledResolution(mc);
         C333.scaleStart(var7.getScaledWidth() / 2.0F, var7.getScaledHeight() / 2.0F, this.f1291.getSecond().getOutput().floatValue() + 0.6F);

         for (C458 var9 : this.f1292) {
            var9.drawScreen(var5, var6);
         }

         C333.scaleEnd();
         this.f1292.forEach(var2x -> var2x.drawToolTips(var5, var6));
         C165 var10 = C359.INSTANCE.getSideGui();
         var10.getOpenAnimation().setDirection(this.f1291.getFirst().getDirection());
         var10.drawScreen(var1, var2);
         C4 var11 = C359.INSTANCE.getSearchBar();
         var11.setAlpha(this.f1291.getFirst().getOutput().floatValue() * (1.0F - var10.getClickAnimation().getOutput().floatValue()));
         var11.drawScreen(var5, var6);
      }
   }

   public void renderEffects() {
      ScaledResolution var1 = new ScaledResolution(mc);
      C333.scaleStart(var1.getScaledWidth() / 2.0F, var1.getScaledHeight() / 2.0F, this.f1291.getSecond().getOutput().floatValue() + 0.6F);

      for (C458 var3 : this.f1292) {
         var3.renderEffects();
      }

      C333.scaleEnd();
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C359.INSTANCE.getSideGui().isFocused();
      C359.INSTANCE.getSideGui().mouseClicked(var1, var2, var3);
      C359.INSTANCE.getSearchBar().mouseClicked(var1, var2, var3);
      if (!var4) {
         this.f1292.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      boolean var4 = C359.INSTANCE.getSideGui().isFocused();
      C359.INSTANCE.getSideGui().mouseReleased(var1, var2, var3);
      C359.INSTANCE.getSearchBar().mouseReleased(var1, var2, var3);
      if (!var4) {
         this.f1292.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
      }
   }

   @Override
   public void onGuiClosed() {
      if (C451.rescale.isEnabled()) {
         mc.gameSettings.guiScale = C451.prevGuiScale;
      }
   }
}
