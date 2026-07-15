package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C49 extends GuiScreen {
   private final C417 f239 = new C417();
   public C3 currentSessionAlt;
   private List<C66> f240;
   public final C61 searchField = new C61(tenacityFont20);
   public final C85 filterBanned = new C85("Filter banned accounts");
   private final C237.AltRect f241 = new C237.AltRect(null);

   public C49() {
      if (this.f240 == null) {
         this.f240 = new ArrayList<>();
         this.f240.add(new C122());
         this.f240.add(new C12());
         this.f240.add(new C182());
         this.f240.add(new C237());
      }
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         mc.displayGuiScreen(new C57());
         this.searchField.setFocused(false);
      }

      this.searchField.keyTyped(var1, var2);
      this.f240.forEach(var2x -> var2x.keyTyped(var1, var2));
   }

   @Override
   public void initGui() {
      if (mc.gameSettings.guiScale != 2) {
         C359.prevGuiScale = mc.gameSettings.guiScale;
         C359.updateGuiScale = true;
         mc.gameSettings.guiScale = 2;
         mc.resize(mc.displayWidth - 1, mc.displayHeight);
         mc.resize(mc.displayWidth + 1, mc.displayHeight);
      }

      this.f240.forEach(C292::initGui);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      C258.startBlend();
      ScaledResolution var4 = new ScaledResolution(mc);
      Gui.drawRect2(0.0, 0.0, var4.getScaledWidth(), var4.getScaledHeight(), C132.tripleColor(35).getRGB());
      C237 var5 = (C237)this.f240.get(3);
      int var6 = 0;
      int var7 = 0;

      for (C66 var9 : this.f240) {
         boolean var10 = !(var9 instanceof C237);
         if (var10) {
            var9.setX(16.0F);
            var9.setY(20 + var7);
            var9.setWidth(325.0F);
         } else {
            var9.setX(361.0F);
         }

         var9.drawScreen(var1, var2);
         if (var10) {
            var7 = (int)(var7 + (var9.getHeight() + (var6 >= 1 ? 10 : 25)));
         }

         var6++;
      }

      if (this.currentSessionAlt != null) {
         this.f241.setAlt(this.currentSessionAlt);
         this.f241.setHeight(40.0F);
         this.f241.setX(var5.getX() + 10.0F);
         this.f241.setY(var5.getY() - (this.f241.getHeight() + 10.0F));
         this.f241.setWidth(Math.min(160.0F, this.searchField.getXPosition() - 10.0F - var5.getX()));
         this.f241.setClickable(true);
         this.f241.setSelected(false);
         this.f241.setBackgroundColor(C132.tripleColor(27));
         this.f241.setRemoveShit(true);
         this.f241.drawScreen(var1, var2);
         tenacityBoldFont22.drawCenteredString(
            "Current Account", this.f241.getX() + this.f241.getWidth() / 2.0F, this.f241.getY() - (tenacityBoldFont22.getHeight() + 5), -1
         );
      }

      this.searchField.setRadius(5.0F);
      this.searchField.setFill(C132.tripleColor(17, 1.0F));
      this.searchField.setOutline(C132.applyOpacity(Color.WHITE, 0.0F));
      this.searchField.setHeight(20.5F);
      this.searchField.setWidth(145.5F);
      this.searchField.setXPosition(this.width - this.searchField.getRealWidth() - 20.0F);
      this.searchField.setYPosition(45.0F);
      this.searchField.setBackgroundText("Search");
      this.searchField.drawTextBox();
      this.filterBanned.setX(this.searchField.getXPosition() + 85.0F);
      this.filterBanned.setBypass(true);
      this.filterBanned.setAlpha(1.0F);
      this.filterBanned.setY(this.searchField.getYPosition() - (this.filterBanned.getWH() + 10.0F));
      this.filterBanned.drawScreen(var1, var2);
      C359.INSTANCE.getModuleCollection().getModule(C386.class).render();
      if (C3.stage != 0) {
         C237.loadingAltRect = null;
      }

      switch (C3.stage) {
         case 1:
            C432.post(C134.INFO, "Alt Manager", "Invalid credentials!", 3.0F);
            C3.stage = 0;
            break;
         case 2:
            C432.post(C134.SUCCESS, "Alt Manager", "Logged in successfully!", 3.0F);
            C3.stage = 0;
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      this.searchField.mouseClicked(var1, var2, var3);
      this.filterBanned.mouseClicked(var1, var2, var3);
      this.f240.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      if (this.currentSessionAlt != null) {
         this.f241.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      this.f240.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
   }

   @Override
   public void onGuiClosed() {
      if (C359.updateGuiScale) {
         mc.gameSettings.guiScale = C359.prevGuiScale;
         C359.updateGuiScale = false;
      }
   }

   public C417 getUtils() {
      return this.f239;
   }

   public C237 getAltPanel() {
      return (C237)this.f240.get(3);
   }

   public boolean isTyping() {
      return this.searchField.isFocused() || ((C12)this.f240.get(1)).textFields.stream().anyMatch(C61::isFocused);
   }
}
