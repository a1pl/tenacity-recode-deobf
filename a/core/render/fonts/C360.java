package a.core.render.fonts;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class C360 extends C222 {
   private final C45 f2210 = new C45("Sort by", "Relevance", "Alphabetical", "Top all time", "Recently updated");
   private final C161 f2211 = new C161("Cloud", "Local");
   private List<C85> f2212;
   private C85 f2213 = new C85("Compact Mode");
   private List<C305> f2214;
   private final List<C330> f2215 = new ArrayList<>();
   private final List<C78> f2216 = new ArrayList<>();
   private final C431 f2217 = new C431();
   private final C431 f2218 = new C431();
   private String f2219 = "Relevance";
   private boolean f2220 = false;
   private final C311 f2221 = new C311();

   public C360() {
      this.f2212 = new ArrayList<>();
      this.f2212.add(new C85("Load visuals"));
      this.f2212.add(new C85("Only show configs from current version"));
      this.f2212.add(new C85("Only show configs made by you"));
      this.f2214 = new ArrayList<>();
      this.f2214.add(new C305("Upload config"));
      this.f2214.add(new C305("Save current config"));
      this.refresh();
   }

   @Override
   public void initGui() {
      this.f2219 = this.f2210.getSelection();
      this.sortConfigs();
      this.f2217.setRawScroll(0.0F);
      this.f2218.setRawScroll(0.0F);
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (this.f2221.hasTimeElapsed(30000L)) {
         C92.runAsync(() -> C359.INSTANCE.getCloudDataManager().refreshVotes());
         this.f2221.reset();
      }

      C359.INSTANCE.getCloudDataManager().applyVotes();
      tenacityBoldFont40.drawString("Configs", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
      boolean var3 = this.f2212.get(1).isEnabled();
      boolean var4 = this.f2212.get(2).isEnabled();
      this.f2211.setAlpha(this.getAlpha());
      this.f2211.setRectWidth(50.0F);
      this.f2211.setRectHeight(18.0F);
      this.f2211.setBackgroundColor(C132.tripleColor(55));
      this.f2211.setY(this.getY() + 72.0F - this.f2211.getRectHeight());
      this.f2211.setX(this.getX() + this.getWidth() / 2.0F - this.f2211.getTotalWidth() / 2.0F);
      this.f2211.drawScreen(var1, var2);
      int var6 = 0;

      for (C305 var8 : this.f2214) {
         var8.setX(this.getX() + 10.0F + var6);
         var8.setWidth(85.0F);
         var8.setHeight(15.0F);
         var8.setY(this.f2211.getY() + this.f2211.getRectHeight() / 2.0F - var8.getHeight() / 2.0F);
         var8.setAlpha(this.getAlpha());
         var8.setClickAction(() -> {
            String var2x = var8.getName();
            switch (var2x) {
               case "Upload config":
                  C288 var4x = C359.INSTANCE.getSideGui().displayForm("Upload Config");
                  var4x.setTriUploadAction((var0, var1xx, var2xx) -> C92.runAsync(() -> {
                     String var3x = C359.INSTANCE.getConfigManager().serialize();
                     C299.postOnlineConfig(var0, var1xx, var2xx, var3x);
                     C359.INSTANCE.getCloudDataManager().refreshData();
                  }));
                  break;
               case "Save current config":
                  C288 var5 = C359.INSTANCE.getSideGui().displayForm("Save Config");
                  var5.setUploadAction((var1xx, var2xx) -> C92.runAsync(() -> {
                     C359.INSTANCE.getConfigManager().saveConfig(var1xx);
                     this.setRefresh(true);
                  }));
            }
         });
         var8.drawScreen(var1, var2);
         var6 = (int)(var6 + (var8.getWidth() + 8.0F));
      }

      float var28 = this.f2211.getY() + this.f2211.getRectHeight() + 8.0F;
      float var29 = this.getX() + 8.0F;
      float var9 = this.getWidth() - 16.0F;
      float var10 = this.getHeight() - (var28 - this.getY() + 1.0F + 8.0F);
      C438.drawRound(this.getX() + 8.0F, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
      boolean var11 = C165.isHovering(this.getX() + 8.0F, var28, var9, var10, var1, var2);
      if (var11) {
         if (this.f2211.getCurrentButton().equals("Cloud")) {
            this.f2217.onScroll(35);
         } else {
            this.f2218.onScroll(35);
         }
      }

      if (this.f2220) {
         this.refresh();
      } else {
         String var12 = this.f2211.getCurrentButton();
         switch (var12) {
            case "Cloud":
               int var14 = 0;

               for (C85 var16 : this.f2212) {
                  var16.setX(this.getX() + this.getWidth() - (var16.getWH() + 12.0F));
                  var16.setY(this.getY() + 35.0F + var14);
                  var16.setAlpha(this.getAlpha());
                  var16.drawScreen(var1, var2);
                  var14 = (int)(var14 + (var16.getWH() + 4.0F));
               }

               this.f2213.setX(this.getX() + 69.0F);
               this.f2213.setY(this.getY() + 33.0F);
               this.f2213.setAlpha(this.getAlpha());
               this.f2213.drawScreen(var1, var2);
               if (!this.f2219.equals(this.f2210.getSelection())) {
                  C92.runAsync(() -> C359.INSTANCE.getCloudDataManager().refreshData());
                  this.f2219 = this.f2210.getSelection();
               }

               if (C359.INSTANCE.getCloudDataManager().isRefreshing()) {
                  return;
               }

               float var30 = (var9 - 36.0F) / 3.0F;
               float var31 = this.f2213.isEnabled() ? 38.0F : 90.0F;
               C414.initStencilToWrite();
               C438.drawRound(this.getX() + 8.0F, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
               C414.readStencilBuffer(1);
               int var17 = 0;
               int var18 = 0;
               int var19 = 0;

               for (C330 var33 : this.f2215) {
                  if (var4) {
                     String var22 = var33.getConfig().getAuthor();
                     if (!C359.INSTANCE.getIntentAccount().username.equals(var22)) {
                        continue;
                     }
                  }

                  if (!var3 || var33.getConfig().getVersion().equals("5.12.4")) {
                     var33.setAlpha(this.getAlpha());
                     var33.setAccentColor(this.getAccentColor());
                     if (var17 > 2) {
                        var18 = 0;
                        var19 = (int)(var19 + (var31 + 12.0F));
                        var17 = 0;
                     }

                     var33.setX(var29 + 6.0F + var18);
                     var33.setY(var28 + 6.0F + var19 + this.f2217.getScroll());
                     var33.setWidth(var30);
                     var33.setHeight(var31);
                     var33.setCompact(this.f2213.isEnabled());
                     if (var33.getY() + var33.getHeight() > var28 && var33.getY() < var28 + var10) {
                        var33.setClickable(true);
                        var33.drawScreen(var1, var2);
                     } else {
                        var33.setClickable(false);
                     }

                     var18 = (int)(var18 + (var33.getWidth() + 12.0F));
                     var17++;
                  }
               }

               this.f2217.setMaxScroll(var19);
               C414.uninitStencilBuffer();
               this.f2210.setWidth(120.0F);
               this.f2210.setHeight(15.0F);
               this.f2210.setY(this.getY() + 5.0F);
               this.f2210.setX(this.getX() + this.getWidth() - (this.f2210.getWidth() + 8.0F));
               this.f2210.setAccentColor(C296.getClientColors().getFirst());
               this.f2210.setAlpha(this.getAlpha());
               this.f2210.drawScreen(var1, var2);
               break;
            case "Local":
               C85 var20 = this.f2212.get(0);
               var20.setX(this.getX() + this.getWidth() - (var20.getWH() + 8.0F));
               var20.setY(this.f2211.getY() + this.f2211.getRectHeight() / 2.0F - var20.getWH() / 2.0F);
               var20.setAlpha(this.getAlpha());
               var20.drawScreen(var1, var2);
               if (C359.INSTANCE.getCloudDataManager().isRefreshing()) {
                  return;
               }

               float var21 = (var9 - 36.0F) / 3.0F;
               C414.initStencilToWrite();
               C438.drawRound(this.getX() + 8.0F, var28, var9, var10, 5.0F, C132.tripleColor(27, this.getAlpha()));
               C414.readStencilBuffer(1);
               int var23 = 0;
               int var24 = 0;
               int var25 = 0;

               for (C78 var27 : this.f2216) {
                  var27.setAlpha(this.getAlpha());
                  var27.setAccentColor(this.getAccentColor());
                  if (var23 > 2) {
                     var24 = 0;
                     var25 = (int)(var25 + 50.0F);
                     var23 = 0;
                  }

                  var27.setX(var29 + 6.0F + var24);
                  var27.setY(var28 + 6.0F + var25 + this.f2218.getScroll());
                  var27.setWidth(var21);
                  var27.setHeight(38.0F);
                  if (var27.getY() + var27.getHeight() > var28 && var27.getY() < var28 + var10) {
                     var27.setClickable(true);
                     var27.drawScreen(var1, var2);
                  } else {
                     var27.setClickable(false);
                  }

                  var24 = (int)(var24 + (var27.getWidth() + 12.0F));
                  var23++;
               }

               this.f2218.setMaxScroll(var25);
               C414.uninitStencilBuffer();
         }

         C430.loadVisuals = this.f2212.get(0).isEnabled();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = this.f2211.getCurrentButton().equals("Cloud");
      if (var4) {
         this.f2210.mouseClicked(var1, var2, var3);
         if (this.f2210.isClosed()) {
            this.f2212.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
            this.f2213.mouseClicked(var1, var2, var3);
         }

         this.f2215.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      } else {
         this.f2216.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
         this.f2212.get(0).mouseClicked(var1, var2, var3);
      }

      this.f2211.mouseClicked(var1, var2, var3);
      this.f2214.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void refresh() {
      this.f2215.clear();

      for (C460 var2 : C359.INSTANCE.getCloudDataManager().getCloudConfigs()) {
         this.f2215.add(new C330(var2));
      }

      C359.INSTANCE.getConfigManager().collectConfigs();
      this.f2216.clear();

      for (C471 var4 : C430.localConfigs) {
         this.f2216.add(new C78(var4));
      }

      this.f2216.sort(Comparator.<C78>comparingLong(var0 -> var0.getBfa() == null ? 0L : var0.getBfa().lastModifiedTime().toMillis()).reversed());
      this.initGui();
      this.f2220 = false;
   }

   public void sortConfigs() {
      String var1 = this.f2210.getSelection();
      switch (var1) {
         case "Relevance":
            this.f2215.sort(this.relevanceSorting());
            break;
         case "Alphabetical":
            this.f2215.sort(this.alphabeticalSorting());
            break;
         case "Top all time":
            this.f2215.sort(this.allTimeSorting().reversed());
            break;
         case "Recently updated":
            this.f2215.sort(this.recentlyUpdatedSorting());
      }
   }

   public Comparator<C330> recentlyUpdatedSorting() {
      return Comparator.comparingInt(var0 -> var0.getConfig().minutesSinceLastUpdate());
   }

   public Comparator<C330> allTimeSorting() {
      return Comparator.comparingInt(var0 -> var0.getConfig().getVotes().getTotalVotes());
   }

   public Comparator<C330> alphabeticalSorting() {
      return Comparator.comparing(var0 -> var0.getConfig().getName().toLowerCase());
   }

   public Comparator<C330> relevanceSorting() {
      return Comparator.<C330>comparingInt(var0 -> {
         C460 var1 = var0.getConfig();
         byte var6 = 0;
         if (!mc.isSingleplayer() && mc.getCurrentServerData() != null && var1.getServer().equals(mc.getCurrentServerData().serverIP)) {
            var6 = 100;
         }

         int var10 = var1.daysSinceLastUpdate();
         int var7 = Math.max(0, 225 - var10 * var10);
         int var8 = var1.getVersion().equals("5.12.4") ? 100 : 0;
         C406 var11 = var1.getVotes();
         int var9;
         if (var11 != null) {
            int var12 = var11.getUpvotes() + var11.getDownvotes();
            var9 = var11.getUpvotes() / Math.max(1, var11.getUpvotes() + var11.getDownvotes()) * 100;
            if (var12 < 15) {
               var9 = (int)(var9 * 0.75);
            }
         } else {
            var9 = 0;
         }

         byte var14 = 100;
         int var13 = var6 * 10 + var7 * 20 + var8 * 35 + var9 * 35;
         return var13 / var14;
      }).reversed();
   }

   public List<C330> getCloudConfigRects() {
      return this.f2215;
   }

   public void setRefresh(boolean var1) {
      this.f2220 = var1;
   }
}
