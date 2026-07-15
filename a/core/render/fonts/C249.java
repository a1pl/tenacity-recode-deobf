package a.core.render.fonts;

import java.awt.Color;

public class C249 extends C288 {
   private final C305 f1456 = new C305("Save");
   private final C61 f1457 = new C61(tenacityFont20);

   public C249() {
      super("Save Config");
      this.setWidth(300.0F);
      this.setHeight(120.0F);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.f1457.keyTyped(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      super.drawScreen(var1, var2);
      float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 20.0F;
      float var4 = this.getY() + 3.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont40.getHeight()) + 2.0F;
      tenacityFont16.drawString("Enter a name for the local config", var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F));
      float var5 = this.getWidth() - this.getSpacing() * 2.0F;
      float var6 = this.getX() + this.getSpacing();
      float var7 = this.getY() + 30.0F;
      C438.drawRound(
         var6, var7, this.getWidth() - this.getSpacing() * 2.0F, this.getHeight() - (30.0F + this.getSpacing()), 5.0F, C132.tripleColor(29, this.getAlpha())
      );
      Color var8 = C132.applyOpacity(Color.WHITE, 0.0F);
      Color var9 = C132.tripleColor(17, this.getAlpha());
      this.f1457.setBackgroundText("Type here...");
      this.f1457.setXPosition(var6 + this.getSpacing());
      this.f1457.setYPosition(var7 + 25.0F);
      this.f1457.setWidth(var5 - this.getSpacing() * 2.0F);
      this.f1457.setHeight(20.0F);
      this.f1457.setFont(tenacityFont18);
      this.f1457.setOutline(var8);
      this.f1457.setFill(var9);
      this.f1457.setTextAlpha(this.getAlpha());
      int var10 = tenacityBoldFont26.getStringWidth(this.f1457.getText()) >= 143.0F ? this.f1457.getText().length() : 30;
      this.f1457.setMaxStringLength(var10);
      this.f1457.drawTextBox();
      tenacityFont24.drawString("Config name", this.f1457.getXPosition(), this.f1457.getYPosition() - (tenacityFont24.getHeight() + 5), this.getTextColor());
      this.f1456.setWidth(70.0F);
      this.f1456.setHeight(15.0F);
      this.f1456.setX(this.getX() + this.getWidth() / 2.0F - this.f1456.getWidth() / 2.0F);
      this.f1456.setY(this.getY() + this.getHeight() - (this.f1456.getHeight() + this.getSpacing() * 2.0F));
      this.f1456.setAlpha(this.getAlpha());
      this.f1456.setBypass(true);
      this.f1456.setBold(true);
      this.f1456.setClickAction(() -> {
         this.getUploadAction().accept(this.f1457.getText(), null);
         C359.INSTANCE.getSideGui().displayForm(null);
      });
      this.f1456.drawScreen(var1, var2);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.f1457.mouseClicked(var1, var2, var3);
      this.f1456.mouseClicked(var1, var2, var3);
   }

   @Override
   public void clear() {
      this.f1457.setText("");
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
