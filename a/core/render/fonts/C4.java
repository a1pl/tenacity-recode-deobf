package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;

public class C4 implements C292 {
   private boolean f17;
   private boolean f18;
   private boolean f19;
   private final C148 f20 = new C324(175, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f21 = new C324(175, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f22 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C61 f23 = new C61(tenacityFont18);
   private float f24;

   @Override
   public void initGui() {
      this.f22.setDirection(C155.FORWARDS);
      this.f23.setText("");
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (var2 == 1) {
         this.f23.setFocused(false);
      } else if (GuiScreen.isCtrlKeyDown() && var2 == 33) {
         this.f23.setFocused(true);
         C359.INSTANCE.getModuleCollection().getModules().forEach(var0 -> var0.setExpanded(false));
      } else {
         this.f23.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f17 = this.f23.isFocused() || !this.f23.getText().isEmpty();
      this.f18 = this.f23.isFocused();
      ScaledResolution var3 = new ScaledResolution(mc);
      float var4 = var3.getScaledWidth();
      float var10000 = var3.getScaledHeight();
      this.f19 = C424.isHovering(var4 / 2.0F - 120.0F, var3.getScaledHeight() - 100, 240.0F, 100.0F, var1, var2);
      this.f21.setDirection(this.f19 && !this.f17 ? C155.FORWARDS : C155.BACKWARDS);
      this.f20.setDirection(this.f17 ? C155.FORWARDS : C155.BACKWARDS);
      float var6 = this.f20.getOutput().floatValue();
      float var7 = this.f21.getOutput().floatValue();
      float var8 = Math.min(1.0F, this.f24);
      float var9 = Math.min(1.0F, var7 + var6);
      tenacityFont26.drawCenteredString(
         "Do §lCTRL§r+§lF§r to open the search bar",
         var3.getScaledWidth() / 2.0F,
         var3.getScaledHeight() - 75,
         C132.applyOpacity(-1, 0.3F * (1.0F - var9) * var8)
      );
      this.f23.setWidth(200.0F);
      this.f23.setHeight(25.0F);
      this.f23.setFont(tenacityFont24);
      this.f23.setXPosition(var3.getScaledWidth() / 2.0F - 100.0F);
      this.f23.setYPosition(var3.getScaledHeight() - (70.0F + 25.0F * var7 + 60.0F * var6));
      this.f23.setRadius(5.0F);
      this.f23.setAlpha(Math.max(var7 * 0.85F, var6));
      this.f23.setTextAlpha(this.f23.getAlpha());
      this.f23.setFill(C132.tripleColor(17));
      this.f23.setOutline(null);
      this.f23.setBackgroundText("Search");
      this.f23.drawTextBox();
   }

   public void drawEffects() {
      ScaledResolution var1 = new ScaledResolution(mc);
      float var2 = this.f21.getOutput().floatValue();
      float var3 = this.f20.getOutput().floatValue();
      float var4 = Math.min(1.0F, this.f24);
      float var5 = Math.min(1.0F, var2 + var3);
      tenacityFont26.drawCenteredString(
         "Do §lCTRL§r+§lF§r to open the search bar",
         var1.getScaledWidth() / 2.0F,
         var1.getScaledHeight() - 75,
         C132.applyOpacity(Color.BLACK, 1.0F * (1.0F - var5) * var4)
      );
      C438.drawRound(this.f23.getXPosition(), this.f23.getYPosition(), 200.0F, this.f23.getHeight(), 5.0F, C132.applyOpacity(Color.BLACK, Math.max(var2, var3)));
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = this.f23.isFocused();
      this.f23.mouseClicked(var1, var2, var3);
      if (!var4 && this.f23.isFocused()) {
         C359.INSTANCE.getModuleCollection().getModules().forEach(var0 -> var0.setExpanded(false));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public boolean isFocused() {
      return this.f17;
   }

   public boolean isTyping() {
      return this.f18;
   }

   public boolean isHoveringBottomOfScreen() {
      return this.f19;
   }

   public C148 getFocusAnimation() {
      return this.f20;
   }

   public C148 getHoverAnimation() {
      return this.f21;
   }

   public C148 getOpenAnimation() {
      return this.f22;
   }

   public C61 getSearchField() {
      return this.f23;
   }

   public float getAlpha() {
      return this.f24;
   }

   public void setFocused(boolean var1) {
      this.f17 = var1;
   }

   public void setTyping(boolean var1) {
      this.f18 = var1;
   }

   public void setHoveringBottomOfScreen(boolean var1) {
      this.f19 = var1;
   }

   public void setAlpha(float var1) {
      this.f24 = var1;
   }
}
