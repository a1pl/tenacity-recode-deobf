package a.modules.impl.render;

import java.awt.Color;

public class C434 extends C288 {
   private final C305 f2701 = new C305("Upload");
   private final String f2702;
   private final C61 f2703 = new C61(tenacityFont18);
   private final C61 f2704 = new C61(tenacityFont18);
   private final C61 f2705 = new C61(tenacityFont18);
   private boolean f2706 = false;

   public C434(String var1) {
      super("Upload " + var1);
      this.setWidth(375.0F);
      this.setHeight(175.0F);
      this.f2702 = var1;
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.f2703.keyTyped(var1, var2);
      this.f2704.keyTyped(var1, var2);
      if (this.f2702.equals("Config")) {
         this.f2705.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      super.drawScreen(var1, var2);
      float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 20.0F;
      float var4 = this.getY() + 7.5F;
      tenacityFont16.drawString(
         "To upload your " + this.f2702.toLowerCase() + " you must provide some information", var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F)
      );
      var4 += tenacityFont16.getHeight() + 3;
      tenacityFont16.drawString("All fields are §lrequired", var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F));
      float var5 = this.getWidth() - this.getSpacing() * 2.0F;
      C438.drawRound(
         this.getX() + this.getSpacing(),
         this.getY() + 40.0F,
         this.getWidth() - this.getSpacing() * 2.0F,
         this.getHeight() - (40.0F + this.getSpacing()),
         5.0F,
         C132.tripleColor(29, this.getAlpha())
      );
      float var6 = this.getX() + this.getSpacing();
      float var7 = this.getY() + 40.0F;
      Color var8 = C132.applyOpacity(Color.WHITE, 0.0F);
      Color var9 = C132.tripleColor(17, this.getAlpha());
      this.f2703.setBackgroundText("Type here...");
      this.f2703.setXPosition(var6 + this.getSpacing());
      this.f2703.setYPosition(var7 + 25.0F);
      this.f2703.setWidth(150.0F);
      this.f2703.setHeight(20.0F);
      this.f2703.setOutline(var8);
      this.f2703.setFill(var9);
      this.f2703.setTextAlpha(this.getAlpha());
      int var10 = tenacityBoldFont26.getStringWidth(this.f2703.getText()) >= 143.0F ? this.f2703.getText().length() : 30;
      this.f2703.setMaxStringLength(var10);
      this.f2703.drawTextBox();
      tenacityFont24.drawString(
         this.f2702 + " name", this.f2703.getXPosition(), this.f2703.getYPosition() - (tenacityFont24.getHeight() + 5), this.getTextColor()
      );
      if (this.f2702.equals("Config")) {
         this.f2705.setBackgroundText("Type here...");
         this.f2705.setYPosition(this.f2703.getYPosition());
         this.f2705.setWidth(150.0F);
         this.f2705.setXPosition(var6 + var5 - (this.f2705.getWidth() + this.getSpacing() * 2.0F));
         this.f2705.setHeight(20.0F);
         this.f2705.setOutline(var8);
         this.f2705.setFill(var9);
         this.f2705.setTextAlpha(this.getAlpha());
         this.f2705.drawTextBox();
         tenacityFont24.drawString("Server IP", this.f2705.getXPosition(), this.f2705.getYPosition() - (tenacityFont24.getHeight() + 5), this.getTextColor());
         tenacityFont14.drawCenteredString(
            "Input the IP of the server the config was made for",
            this.f2705.getXPosition() + this.f2705.getWidth() / 2.0F + 2.0F,
            this.f2705.getYPosition() + this.f2705.getHeight() + 5.0F,
            this.getTextColor()
         );
      }

      this.f2704.setBackgroundText("Type here...");
      this.f2704.setXPosition(var6 + this.getSpacing());
      this.f2704.setYPosition(this.f2703.getYPosition() + this.f2703.getHeight() + 25.0F);
      this.f2704.setWidth(var5 - this.getSpacing() * 2.0F);
      this.f2704.setHeight(20.0F);
      this.f2704.setOutline(var8);
      this.f2704.setFill(var9);
      this.f2704.setTextAlpha(this.getAlpha());
      this.f2704.setMaxStringLength(210);
      this.f2704.drawTextBox();
      tenacityFont24.drawString("Description", this.f2704.getXPosition(), this.f2704.getYPosition() - (tenacityFont24.getHeight() + 5), this.getTextColor());
      this.f2701.setWidth(70.0F);
      this.f2701.setHeight(15.0F);
      this.f2701.setX(this.getX() + this.getWidth() / 2.0F - this.f2701.getWidth() / 2.0F);
      this.f2701.setY(this.getY() + this.getHeight() - (this.f2701.getHeight() + this.getSpacing() * 2.0F));
      this.f2701.setAlpha(this.getAlpha());
      this.f2701.setBypass(true);
      this.f2701.setBold(true);
      this.f2701.setClickAction(() -> {
         if (this.f2702.equals("Config")) {
            this.getTriUploadAction().accept(this.f2703.getText(), this.f2704.getText(), this.f2705.getText());
         } else {
            this.getUploadAction().accept(this.f2703.getText(), this.f2704.getText());
         }

         C359.INSTANCE.getSideGui().displayForm(null);
      });
      this.f2701.drawScreen(var1, var2);
      if (this.f2706) {
         tenacityFont16.drawCenteredStringWithShadow(
            "Error please fill out the required fields",
            this.f2701.getX() + this.f2701.getWidth() / 2.0F,
            this.f2701.getY() - (tenacityFont16.getHeight() + 5),
            C359.INSTANCE.getSideGui().getRedBadColor().getRGB()
         );
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      super.mouseClicked(var1, var2, var3);
      this.f2703.mouseClicked(var1, var2, var3);
      this.f2704.mouseClicked(var1, var2, var3);
      if (this.f2702.equals("Config")) {
         this.f2705.mouseClicked(var1, var2, var3);
      }

      if (C424.isHovering(this.f2701.getX(), this.f2701.getY(), this.f2701.getWidth(), this.f2701.getHeight(), var1, var2)) {
         String var4 = this.f2704.getText();
         String[] var5 = var4.split(" ");
         boolean var6 = var4.length() > 35 && var5.length <= 1;
         if ((!this.f2702.equals("Config") || !this.f2705.getText().isEmpty()) && !this.f2703.getText().isEmpty() && !this.f2704.getText().isEmpty() && !var6) {
            this.f2706 = false;
            this.f2701.mouseClicked(var1, var2, var3);
         } else {
            this.f2706 = true;
         }
      }
   }

   @Override
   public void clear() {
      this.f2706 = false;
      this.f2703.setText("");
      this.f2704.setText("");
      this.f2705.setText("");
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
