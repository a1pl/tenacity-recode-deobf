package a.core.render.fonts;

import java.awt.Color;

public class C126 extends C288 {
   private boolean f710;
   private C35 f711;
   private final C305 f712 = new C305("Update");
   private final C305 f713 = new C305("Delete");
   private final C45 f714 = new C45("File");
   private final C61 f715 = new C61(tenacityFont18);
   private final String f716;
   private boolean f717 = false;

   public C126(String var1) {
      super("Edit " + var1);
      this.f716 = var1;
      this.setWidth(404.0F);
      this.setHeight(175.0F);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.f715.keyTyped(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      super.drawScreen(var1, var2);
      float var3 = this.getX() + tenacityBoldFont40.getStringWidth(this.getTitle()) + 15.0F;
      float var4 = this.getY() + 3.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont40.getHeight()) + 2.0F;
      tenacityFont16.drawString("Choose to either update or delete your " + this.f716.toLowerCase(), var3, var4, C132.applyOpacity(this.getTextColor(), 0.5F));
      tenacityBoldFont16.drawString(this.f711.getName(), this.getX() + 5.0F, this.getY() + 5.5F + tenacityBoldFont40.getHeight(), this.getAccentColor());
      float var5 = this.getSpacing() * 3.0F;
      float var6 = (this.getWidth() - var5) * 0.7F;
      float var7 = (this.getWidth() - var5) * 0.3F;
      float var8 = this.getX() + this.getSpacing();
      float var9 = this.getY() + 40.0F;
      float var10 = this.getHeight() - (40.0F + this.getSpacing());
      C438.drawRound(this.getX() + this.getSpacing(), this.getY() + 40.0F, var6, var10, 5.0F, C132.tripleColor(29, this.getAlpha()));
      tenacityBoldFont26.drawString("Update", var8 + 5.0F, var9 + 3.0F, this.getTextColor());
      Color var11 = C132.applyOpacity(Color.WHITE, 0.0F);
      this.f715.setWidth(var6 - 10.0F);
      this.f715.setXPosition(var8 + 5.0F);
      this.f715.setYPosition(var9 + (this.f710 ? 65 : 45));
      this.f715.setTextAlpha(this.getAlpha());
      this.f715.setMaxStringLength(210);
      this.f715.setHeight(this.f710 ? 18.0F : 20.0F);
      this.f715.setFont(tenacityFont16);
      this.f715.setFill(C132.tripleColor(17, this.getAlpha()));
      this.f715.setOutline(var11);
      this.f715.drawTextBox();
      tenacityFont18.drawString("Description", this.f715.getXPosition(), this.f715.getYPosition() - (tenacityFont18.getHeight() + 5), this.getTextColor());
      this.f712.setBypass(true);
      this.f712.setWidth(70.0F);
      this.f712.setHeight(15.0F);
      this.f712.setBold(true);
      this.f712.setX(var8 + var6 / 2.0F - this.f712.getWidth() / 2.0F);
      this.f712.setY(var9 + var10 - (this.f712.getHeight() + this.getSpacing()));
      this.f712.setAlpha(this.getAlpha());
      this.f712.setClickAction(() -> {
         this.getUploadAction().accept(this.f714.getSelection(), this.f715.getText());
         C359.INSTANCE.getSideGui().displayForm(null);
      });
      this.f712.drawScreen(var1, var2);
      if (this.f717) {
         tenacityFont16.drawCenteredStringWithShadow(
            "Error please fill out the required fields",
            this.f712.getX() + this.f712.getWidth() / 2.0F,
            this.f712.getY() - (tenacityFont16.getHeight() + 5),
            C359.INSTANCE.getSideGui().getRedBadColor().getRGB()
         );
      }

      if (this.f710) {
         tenacityFont16.drawString(
            "Update the script with one of your local scripts",
            var8 + 10.0F + tenacityBoldFont26.getStringWidth("Update"),
            var9 + 4.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont26.getHeight()),
            C132.applyOpacity(this.getTextColor(), 0.5F)
         );
         this.f714.setWidth(160.0F);
         this.f714.setHeight(18.0F);
         this.f714.setY(var9 + 25.0F);
         this.f714.setX(var8 + var6 / 2.0F - this.f714.getWidth() / 2.0F);
         this.f714.setAlpha(this.getAlpha());
         this.f714.setBypass(true);
         this.f714.setAccentColor(this.getAccentColor());
         this.f714.drawScreen(var1, var2);
      } else {
         tenacityFont16.drawString(
            "Update the config with your current settings",
            var8 + 10.0F + tenacityBoldFont26.getStringWidth("Update"),
            var9 + 4.0F + tenacityFont16.getMiddleOfBox(tenacityBoldFont26.getHeight()),
            C132.applyOpacity(this.getTextColor(), 0.5F)
         );
      }

      float var12 = this.getX() + this.getSpacing() * 2.0F + var6;
      float var13 = this.getY() + 40.0F;
      float var14 = this.getHeight() - (40.0F + this.getSpacing());
      C438.drawRound(var12, var13, var7, var14, 5.0F, new Color(251, 14, 14, (int)(255.0F * (0.22F * this.getAlpha()))));
      tenacityBoldFont26.drawString("Delete", var12 + 5.0F, var13 + 3.0F, this.getTextColor());
      iconFont26.drawString("q", var12 + 10.0F + tenacityBoldFont26.getStringWidth("Delete"), var13 + 4.5F, this.getTextColor());
      tenacityFont16.drawString(
         "Delete the " + this.f716.toLowerCase() + " from the", var12 + 5.0F, var13 + 22.0F, C132.applyOpacity(this.getTextColor(), 0.5F)
      );
      tenacityFont16.drawString("cloud", var12 + 5.0F, var13 + 22.0F + tenacityFont16.getHeight() + 3.0F, C132.applyOpacity(this.getTextColor(), 0.5F));
      this.f713.setWidth(70.0F);
      this.f713.setX(var12 + var7 / 2.0F - this.f713.getWidth() / 2.0F);
      this.f713.setHeight(15.0F);
      this.f713.setY(var13 + var14 - (this.f713.getHeight() + this.getSpacing()));
      this.f713.setAlpha(this.getAlpha());
      this.f713.setBypass(true);
      this.f713.setBold(true);
      this.f713.setColor(C359.INSTANCE.getSideGui().getRedBadColor());
      this.f713.setClickAction(() -> C92.runAsync(() -> {
         if (C299.deleteData(this.f711.getShareCode())) {
            C432.post(C134.SUCCESS, "Success", "Deleted " + this.f716 + " from the cloud");
         } else {
            C432.post(C134.DISABLE, "Error", "Failed to delete " + this.f716 + " from the cloud");
         }

         C359.INSTANCE.getSideGui().displayForm(null);
         C359.INSTANCE.getCloudDataManager().refreshData();
      }));
      this.f713.drawScreen(var1, var2);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f714.mouseClicked(var1, var2, var3);
      this.f713.mouseClicked(var1, var2, var3);
      if (this.f714.isClosed()) {
         super.mouseClicked(var1, var2, var3);
         this.f715.mouseClicked(var1, var2, var3);
         if (C424.isHovering(this.f712.getX(), this.f712.getY(), this.f712.getWidth(), this.f712.getHeight(), var1, var2)) {
            String var4 = this.f715.getText();
            String[] var5 = var4.split(" ");
            boolean var6 = var4.length() > 35 && var5.length <= 1;
            if (!this.f715.getText().isEmpty() && !var6) {
               this.f717 = false;
               this.f712.mouseClicked(var1, var2, var3);
            } else {
               this.f717 = true;
            }
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   @Override
   public void clear() {
   }

   public void setup(C35 var1, boolean var2) {
      this.f710 = var2;
      this.f711 = var1;
      this.f715.setMaxStringLength(210);
      this.f715.setText(var1.getDescription());
      if (var2) {
         this.f714.setupOptions(C359.INSTANCE.getScriptManager().getScriptFileNameList());
      }
   }
}
