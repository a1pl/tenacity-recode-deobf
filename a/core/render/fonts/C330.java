package a.core.render.fonts;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.input.Keyboard;

public class C330 implements C292 {
   private float f2004;
   private float f2005;
   private float f2006;
   private float f2007;
   private float f2008;
   private Color f2009;
   private boolean f2010;
   private int f2011;
   private boolean f2012 = true;
   private final C99 f2013;
   private final List<C30> f2014 = new ArrayList<>();
   private final C24 f2015 = new C24();
   private final C460 f2016;
   private final C148 f2017 = new C324(250, 1.0);

   public C330(C460 var1) {
      this.f2016 = var1;
      this.f2013 = new C99(var1);
      C359.INSTANCE.getSideGui().getTooltips().add(this.f2015);
      this.f2014.add(new C30("t", "Load this config"));
      this.f2014.add(new C30("u", "Save this config to your local files"));
      this.f2014.add(new C30("A", "Edit this config"));
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      Color var3 = C132.applyOpacity(Color.WHITE, this.f2008);
      C438.drawRound(this.f2004, this.f2005, this.f2006, this.f2007, 5.0F, C132.tripleColor(37, this.f2008));
      tenacityBoldFont26.drawString(this.f2016.getName(), this.f2004 + 3.0F, this.f2005 + 3.0F, var3);
      float var4 = this.f2010 ? 2.5F : 2.0F;
      tenacityFont16.drawString(this.f2016.getAuthor(), this.f2004 + 3.0F, this.f2005 + var4 + tenacityBoldFont32.getHeight(), this.f2009);
      tenacityFont16.drawString(
         C113.getLastEditedTime(this.f2016.getLastUpdated()),
         this.f2004 + 5.0F + tenacityFont16.getStringWidth(this.f2016.getAuthor()),
         this.f2005 + var4 + tenacityBoldFont32.getHeight(),
         C132.applyOpacity(var3, 0.5F)
      );
      boolean var5 = C165.isHovering(this.f2004, this.f2005, this.f2006, this.f2007, var1, var2);
      this.f2017.setDirection(var5 ? C155.FORWARDS : C155.BACKWARDS);
      this.f2017.setDuration(var5 ? 150 : 300);
      if (!this.f2010) {
         tenacityFont16.drawWrappedText(
            this.f2016.getDescription(),
            this.f2004 + 3.0F,
            this.f2005 + 6.0F + tenacityBoldFont32.getHeight() + tenacityFont16.getHeight(),
            C132.applyOpacity(var3.getRGB(), 0.5F + 0.5F * this.f2017.getOutput().floatValue()),
            this.f2006 - 12.0F,
            3.0F
         );
      }

      this.f2013.setAlpha(this.getAlpha());
      this.f2013.setX(this.f2004 + this.f2006 - (this.f2013.getWidth() + 4.0F));
      this.f2013.setY(this.f2005 + 4.0F);
      this.f2013.setAccentColor(this.getAccentColor());
      this.f2013.drawScreen(var1, var2);
      float var6 = this.f2010 ? 20.0F : 4.0F;
      float var7 = this.f2010 ? 3.0F : 4.0F;
      int var8 = 0;

      for (C30 var10 : this.f2014) {
         var10.setX(this.f2004 + this.f2006 - (var10.getWidth() + var6 + var8));
         var10.setY(this.f2005 + this.f2007 - (var10.getHeight() + var7));
         var10.setAlpha(this.getAlpha());
         var10.setAccentColor(this.getAccentColor());
         var10.setIconFont(iconFont20);
         var10.setClickAction(() -> {
            String var2x = var10.getIcon();
            switch (var2x) {
               case "t":
                  C92.runAsync(() -> {
                     JsonObject var1xx = C299.getData(this.f2016.getShareCode());
                     if (var1xx == null) {
                        C432.post(C134.WARNING, "Error", "The online config was invalid!");
                     } else {
                        String var2xx = var1xx.get("body").getAsString();
                        if (C359.INSTANCE.getConfigManager().loadConfig(var2xx, false)) {
                           C432.post(C134.SUCCESS, "Success", "Config loaded successfully!");
                        } else {
                           C432.post(C134.WARNING, "Error", "The online config did not load successfully!");
                        }
                     }
                  });
                  break;
               case "u":
                  C92.runAsync(() -> {
                     JsonObject var1xx = C299.getData(this.f2016.getShareCode());
                     if (var1xx == null) {
                        C432.post(C134.WARNING, "Error", "The online config was invalid!");
                     } else {
                        String var2xx = this.f2016.getName();
                        String var3x = var1xx.get("body").getAsString();
                        if (C359.INSTANCE.getConfigManager().saveConfig(var2xx, var3x)) {
                           C432.post(C134.SUCCESS, "Success", "Config saved successfully!");
                        } else {
                           C432.post(C134.WARNING, "Error", "The config did not save successfully!");
                        }

                        C359.INSTANCE.getSideGui().getTooltips().clear();
                        C359.INSTANCE.getSideGui().getConfigPanel().setRefresh(true);
                     }
                  });
                  break;
               case "A":
                  C288 var4x = C359.INSTANCE.getSideGui().displayForm("Edit Config");
                  ((C126)var4x).setup(this.f2016, false);
                  var4x.setUploadAction((var1xx, var2xx) -> C92.runAsync(() -> {
                     String var2xxx = C359.INSTANCE.getConfigManager().serialize();
                     if (C299.updateData(this.f2016.getShareCode(), var2xx, var2xxx, false)) {
                        C432.post(C134.SUCCESS, "Success", "Config updated successfully!");
                     } else {
                        C432.post(C134.DISABLE, "Error", "Error updating config!");
                     }

                     C359.INSTANCE.getCloudDataManager().refreshData();
                  }));
            }
         });
         if (var10.getIcon().equals("A")) {
            if (this.f2016.isOwnership()) {
               var10.drawScreen(var1, var2);
            } else {
               var10.setClickable(false);
            }
         } else {
            var10.drawScreen(var1, var2);
         }

         var8 = (int)(var8 + (var10.getWidth() + 7.0F));
      }

      this.f2015
         .setTip(
            "§a"
               + "Server IP§r: "
               + this.f2016.getServer()
               + "\n"
               + "§a"
               + "Client Version§r: "
               + this.f2016.getVersion()
               + "\n"
               + "§a"
               + "Share Code§r: "
               + this.f2016.getShareCode()
               + "\n"
         );
      this.f2015.setAdditionalInformation(this.f2010 ? "§a" + "Description§r: " + this.f2016.getDescription() : null);
      boolean var13 = C165.isHovering(
         this.getX() + 3.0F,
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         iconFont20.getStringWidth("m") + 2.0F + tenacityFont14.getStringWidth("Hover for more information"),
         tenacityFont14.getHeight() + 3,
         var1,
         var2
      );
      this.f2015.setHovering(var13);
      C148 var11 = this.f2015.getFadeInAnimation();
      float var12 = 0.65F * var11.getOutput().floatValue();
      iconFont16.drawString("m", this.getX() + 3.0F, this.getY() + this.getHeight() - (iconFont16.getHeight() + 3), C132.applyOpacity(var3, 0.35F + var12));
      tenacityFont14.drawString(
         "Hover for more information",
         this.getX() + 5.0F + iconFont16.getStringWidth("m"),
         this.getY() + this.getHeight() - (tenacityFont14.getHeight() + 3),
         C132.applyOpacity(var3, 0.35F + var12)
      );
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (this.f2012) {
         if (var3 == 0 && this.f2015.isHovering() && Keyboard.isKeyDown(42)) {
            C250.copy(this.f2016.getShareCode());
            C432.post(C134.SUCCESS, "Success", "Config share-code copied to clipboard!");
            return;
         }

         this.f2013.mouseClicked(var1, var2, var3);
         this.f2014.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public float getX() {
      return this.f2004;
   }

   public float getY() {
      return this.f2005;
   }

   public float getWidth() {
      return this.f2006;
   }

   public float getHeight() {
      return this.f2007;
   }

   public float getAlpha() {
      return this.f2008;
   }

   public Color getAccentColor() {
      return this.f2009;
   }

   public boolean isCompact() {
      return this.f2010;
   }

   public int getSearchScore() {
      return this.f2011;
   }

   public boolean isClickable() {
      return this.f2012;
   }

   public C99 getVoteRect() {
      return this.f2013;
   }

   public List<C30> getIconButtons() {
      return this.f2014;
   }

   public C24 getHoverInformation() {
      return this.f2015;
   }

   public C460 getConfig() {
      return this.f2016;
   }

   public C148 getHoverAnimation() {
      return this.f2017;
   }

   public void setX(float var1) {
      this.f2004 = var1;
   }

   public void setY(float var1) {
      this.f2005 = var1;
   }

   public void setWidth(float var1) {
      this.f2006 = var1;
   }

   public void setHeight(float var1) {
      this.f2007 = var1;
   }

   public void setAlpha(float var1) {
      this.f2008 = var1;
   }

   public void setAccentColor(Color var1) {
      this.f2009 = var1;
   }

   public void setCompact(boolean var1) {
      this.f2010 = var1;
   }

   public void setSearchScore(int var1) {
      this.f2011 = var1;
   }

   public void setClickable(boolean var1) {
      this.f2012 = var1;
   }
}
