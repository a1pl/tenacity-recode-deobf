package a.core.render.fonts;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class C257 extends C222 {
   private final C45 f1504 = new C45("Sort by", "Relevance", "Alphabetical", "Top all time", "Recently updated");
   private final C161 f1505 = new C161("Cloud", "Local");
   private final C85 f1506 = new C85("Only show scripts made by you");
   private final C85 f1507 = new C85("Compact Mode");
   private final List<C141> f1508 = new ArrayList<>();
   private final List<C307> f1509 = new ArrayList<>();
   private final C431 f1510 = new C431();
   private final C431 f1511 = new C431();
   private final List<C305> f1512;
   private boolean f1513;
   private boolean f1514 = true;
   private String f1515 = "Relevance";
   private final C311 f1516 = new C311();

   public C257() {
      this.f1512 = new ArrayList<>();
      this.f1512.add(new C305("Open documentation"));
      this.f1512.add(new C305("Open folder"));
      C92.runAsync(() -> {
         this.refresh();
         this.f1514 = false;
      });
   }

   @Override
   public void initGui() {
      this.f1515 = this.f1504.getSelection();
      this.sortScripts();
      this.f1510.setRawScroll(0.0F);
      this.f1511.setRawScroll(0.0F);
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      boolean var3 = this.f1505.getCurrentButton().equals("Cloud");
      if (var3 && this.f1516.hasTimeElapsed(30000L)) {
         C92.runAsync(() -> C359.INSTANCE.getCloudDataManager().refreshVotes());
         this.f1516.reset();
      }

      C359.INSTANCE.getCloudDataManager().applyVotes();
      tenacityBoldFont40.drawString("Scripts", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
      this.f1505.setAlpha(this.getAlpha());
      this.f1505.setRectWidth(50.0F);
      this.f1505.setRectHeight(18.0F);
      this.f1505.setBackgroundColor(C132.tripleColor(55));
      this.f1505.setY(this.getY() + 72.0F - this.f1505.getRectHeight());
      this.f1505.setX(this.getX() + this.getWidth() / 2.0F - this.f1505.getTotalWidth() / 2.0F);
      this.f1505.drawScreen(var1, var2);
      float var5 = this.f1505.getY() + this.f1505.getRectHeight() + 8.0F;
      float var6 = this.getX() + 8.0F;
      float var7 = this.getWidth() - 16.0F;
      float var8 = this.getHeight() - (var5 - this.getY() + 1.0F + 8.0F);
      int var9 = 0;

      for (C305 var11 : this.f1512) {
         var11.setX(this.getX() + 10.0F + var9);
         var11.setWidth(var9 == 0 ? 90.0F : 70.0F);
         var11.setHeight(15.0F);
         var11.setY(this.f1505.getY() + this.f1505.getRectHeight() / 2.0F - var11.getHeight() / 2.0F);
         var11.setAlpha(this.getAlpha());
         var11.setClickAction(() -> {
            String var1x = var11.getName();
            switch (var1x) {
               case "Open documentation":
                  C250.openLink("https://scripting.tenacity.dev");
                  break;
               case "Open folder":
                  C250.openFolder(C359.INSTANCE.getScriptManager().getScriptDirectory());
            }
         });
         var11.drawScreen(var1, var2);
         var9 = (int)(var9 + (var11.getWidth() + 8.0F));
      }

      boolean var20 = C165.isHovering(this.getX() + 8.0F, var5, var7, var8, var1, var2);
      if (var20) {
         if (this.f1505.getCurrentButton().equals("Cloud")) {
            this.f1510.onScroll(35);
         } else {
            this.f1511.onScroll(35);
         }
      }

      if (var3) {
         this.f1506.setX(this.getX() + this.getWidth() - (this.f1506.getWH() + 12.0F));
         this.f1506.setY(var5 - (this.f1506.getWH() + 8.0F));
         this.f1506.setAlpha(this.getAlpha());
         this.f1506.drawScreen(var1, var2);
      }

      this.f1507.setX(this.getX() + 69.0F);
      this.f1507.setY(this.getY() + 33.0F);
      this.f1507.setAlpha(this.getAlpha());
      this.f1507.drawScreen(var1, var2);
      C438.drawRound(var6, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
      if (!this.f1514) {
         if (this.f1513) {
            this.refresh();
         } else if (!C359.INSTANCE.getCloudDataManager().isRefreshing()) {
            if (var3) {
               if (!this.f1515.equals(this.f1504.getSelection())) {
                  C92.runAsync(() -> C359.INSTANCE.getCloudDataManager().refreshData());
                  this.f1515 = this.f1504.getSelection();
               }

               boolean var21 = this.f1506.isEnabled();
               float var12 = (var7 - 36.0F) / 3.0F;
               float var13 = this.f1507.isEnabled() ? 38.0F : 90.0F;
               C414.initStencilToWrite();
               C438.drawRound(this.getX() + 8.0F, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
               C414.readStencilBuffer(1);
               int var14 = 0;
               int var15 = 0;
               int var16 = 0;

               for (C141 var18 : this.f1508) {
                  if (var21) {
                     String var19 = var18.getScript().getAuthor();
                     if (!C359.INSTANCE.getIntentAccount().username.equals(var19)) {
                        continue;
                     }
                  }

                  var18.setAlpha(this.getAlpha());
                  var18.setAccentColor(this.getAccentColor());
                  if (var14 > 2) {
                     var15 = 0;
                     var16 = (int)(var16 + (var13 + 12.0F));
                     var14 = 0;
                  }

                  var18.setX(var6 + 6.0F + var15);
                  var18.setY(var5 + 6.0F + var16 + this.f1510.getScroll());
                  var18.setWidth(var12);
                  var18.setHeight(var13);
                  var18.setCompact(this.f1507.isEnabled());
                  if (var18.getY() + var18.getHeight() > var5 && var18.getY() < var5 + var8) {
                     var18.setClickable(true);
                     var18.drawScreen(var1, var2);
                  } else {
                     var18.setClickable(false);
                  }

                  var15 = (int)(var15 + (var18.getWidth() + 12.0F));
                  var14++;
               }

               this.f1510.setMaxScroll(var16);
               C414.uninitStencilBuffer();
               this.f1504.setWidth(120.0F);
               this.f1504.setHeight(15.0F);
               this.f1504.setY(this.getY() + 5.0F);
               this.f1504.setX(this.getX() + this.getWidth() - (this.f1504.getWidth() + 8.0F));
               this.f1504.setAccentColor(C296.getClientColors().getFirst());
               this.f1504.setAlpha(this.getAlpha());
               this.f1504.drawScreen(var1, var2);
            } else {
               float var22 = (var7 - 36.0F) / 3.0F;
               float var23 = this.f1507.isEnabled() ? 38.0F : 90.0F;
               C414.initStencilToWrite();
               C438.drawRound(this.getX() + 8.0F, var5, var7, var8, 5.0F, C132.tripleColor(27, this.getAlpha()));
               C414.readStencilBuffer(1);
               int var24 = 0;
               int var25 = 0;
               int var26 = 0;

               for (C307 var28 : this.f1509) {
                  var28.setAlpha(this.getAlpha());
                  var28.setAccentColor(this.getAccentColor());
                  if (var24 > 2) {
                     var25 = 0;
                     var26 = (int)(var26 + (var23 + 12.0F));
                     var24 = 0;
                  }

                  var28.setX(var6 + 6.0F + var25);
                  var28.setY(var5 + 6.0F + var26 + this.f1511.getScroll());
                  var28.setWidth(var22);
                  var28.setHeight(var23);
                  var28.setCompact(this.f1507.isEnabled());
                  if (var28.getY() + var28.getHeight() > var5 && var28.getY() < var5 + var8) {
                     var28.setClickable(true);
                     var28.drawScreen(var1, var2);
                  } else {
                     var28.setClickable(false);
                  }

                  var25 = (int)(var25 + (var28.getWidth() + 12.0F));
                  var24++;
               }

               this.f1511.setMaxScroll(var26);
               C414.uninitStencilBuffer();
            }
         }
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f1505.mouseClicked(var1, var2, var3);
      boolean var4 = this.f1505.getCurrentButton().equals("Cloud");
      if (var4) {
         this.f1504.mouseClicked(var1, var2, var3);
         if (this.f1504.isClosed()) {
            this.f1506.mouseClicked(var1, var2, var3);
         }

         this.f1508.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      } else {
         this.f1509.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }

      this.f1507.mouseClicked(var1, var2, var3);
      this.f1512.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public void refresh() {
      synchronized (this.f1508) {
         this.f1508.clear();

         for (C119 var3 : C359.INSTANCE.getCloudDataManager().getCloudScripts()) {
            this.f1508.add(new C141(var3));
         }
      }

      C359.INSTANCE.getScriptManager().reloadScripts();
      this.f1509.clear();

      for (C55 var7 : C359.INSTANCE.getScriptManager().getScripts()) {
         this.f1509.add(new C307(var7));
      }

      this.initGui();
      this.f1513 = false;
   }

   // CFNOTE: Handled exception range with multiple entry points by splitting it
   // CFNOTE: Duplicated exception handlers to handle obfuscated exceptions
   // CFNOTE: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // CFNOTE: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void sortScripts() {
      List var1 = this.f1508;
      synchronized (this.f1508){} // Corpseflower: monitorenter 
      boolean var45 = false /* VF: Semaphore variable */;

      byte var3;
      label255: {
         label254: {
            label253: {
               label252: {
                  try {
                     var45 = true;
                     String var2 = this.f1504.getSelection();
                     var3 = -1;
                     switch (var2.hashCode()) {
                        case -438646665:
                           if (!var2.equals("Top all time")) {
                              var45 = false;
                              break label255;
                           }

                           var45 = false;
                           break label252;
                        case -29933085:
                           if (!var2.equals("Recently updated")) {
                              var45 = false;
                              break label255;
                           }

                           var45 = false;
                           break;
                        case 803668952:
                           if (!var2.equals("Alphabetical")) {
                              var45 = false;
                              break label255;
                           }

                           var45 = false;
                           break label253;
                        case 2112442169:
                           if (!var2.equals("Relevance")) {
                              var45 = false;
                              break label255;
                           }

                           var45 = false;
                           break label254;
                        default:
                           var45 = false;
                           break label255;
                     }
                  } finally {
                     if (var45) {
                        // Corpseflower: monitorexit
                     }
                  }

                  var3 = 3;
                  break label255;
               }

               var3 = 2;
               break label255;
            }

            var3 = 1;
            break label255;
         }

         var3 = 0;
      }

      switch (var3) {
         case 0:
            boolean var17 = false /* VF: Semaphore variable */;

            try {
               var17 = true;
               this.f1508.sort(this.relevanceSorting());
               var17 = false;
               break;
            } finally {
               if (var17) {
                  // Corpseflower: monitorexit
               }
            }
         case 1:
            boolean var24 = false /* VF: Semaphore variable */;

            try {
               var24 = true;
               this.f1508.sort(this.alphabeticalSorting());
               var24 = false;
               break;
            } finally {
               if (var24) {
                  // Corpseflower: monitorexit
               }
            }
         case 2:
            boolean var31 = false /* VF: Semaphore variable */;

            try {
               var31 = true;
               this.f1508.sort(this.allTimeSorting().reversed());
               var31 = false;
               break;
            } finally {
               if (var31) {
                  // Corpseflower: monitorexit
               }
            }
         case 3:
            boolean var38 = false /* VF: Semaphore variable */;

            try {
               var38 = true;
               this.f1508.sort(this.recentlyUpdatedSorting());
               var38 = false;
            } finally {
               if (var38) {
                  // Corpseflower: monitorexit
               }
            }
      }

      try {
         // Corpseflower: monitorexit
      } finally {
         // Corpseflower: monitorexit
      }
   }

   public Comparator<C141> recentlyUpdatedSorting() {
      return Comparator.comparingInt(var0 -> var0.getScript().minutesSinceLastUpdate());
   }

   public Comparator<C141> allTimeSorting() {
      return Comparator.comparingInt(var0 -> var0.getScript().getVotes().getTotalVotes());
   }

   public Comparator<C141> alphabeticalSorting() {
      return Comparator.comparing(var0 -> var0.getScript().getName().toLowerCase());
   }

   public Comparator<C141> relevanceSorting() {
      return Comparator.<C141>comparingInt(var0 -> {
         C119 var1 = var0.getScript();
         int var6 = var1.daysSinceLastUpdate();
         int var4 = Math.max(0, 225 - var6 * var6);
         C406 var7 = var1.getVotes();
         int var5;
         if (var7 != null) {
            int var8 = var7.getUpvotes() + var7.getDownvotes();
            var5 = var7.getUpvotes() / Math.max(1, var8) * 100;
            if (var8 < 15) {
               var5 = (int)(var5 * 0.75);
            }
         } else {
            var5 = 0;
         }

         byte var10 = 100;
         int var9 = var4 * 20 + var5 * 80;
         return var9 / var10;
      }).reversed();
   }

   public List<C141> getCloudScriptRects() {
      return this.f1508;
   }

   public void setRefresh(boolean var1) {
      this.f1513 = var1;
   }
}
