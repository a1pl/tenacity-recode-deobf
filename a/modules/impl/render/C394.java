package a.modules.impl.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import me.xdrop.fuzzywuzzy.FuzzySearch;

public class C394 extends C222 {
   private String f2439 = "";
   private String f2440 = "";
   private String f2441 = "";
   private final C85 f2442 = new C85("Compact Mode");
   private final List<C330> f2443 = new ArrayList<>();
   private final List<C141> f2444 = new ArrayList<>();
   private final C431 f2445 = new C431();

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      tenacityFont18.drawString(
         "Press ESC to return to the menu",
         this.getX() + 8.0F,
         this.getY() + 8.0F + tenacityBoldFont40.getHeight() + 2.0F,
         C132.applyOpacity(this.getTextColor(), 0.3F)
      );
      tenacityBoldFont40.drawString("Search Results", this.getX() + 8.0F, this.getY() + 8.0F, this.getTextColor());
      float var4 = this.getX() + 8.0F;
      float var5 = this.getY() + 53.0F;
      float var6 = this.getWidth() - 16.0F;
      float var7 = this.getHeight() - 61.0F;
      C438.drawRound(this.getX() + 8.0F, this.getY() + 53.0F, this.getWidth() - 16.0F, this.getHeight() - 61.0F, 5.0F, C132.tripleColor(27, this.getAlpha()));
      this.f2442.setX(this.getX() + this.getWidth() - (this.f2442.getWH() + 15.0F));
      this.f2442.setY(this.getY() + 33.0F);
      this.f2442.setAlpha(this.getAlpha());
      this.f2442.drawScreen(var1, var2);
      String var8 = C359.INSTANCE.getSideGui().getHotbar().searchField.getText();
      if (!this.check(var8)) {
         if (this.f2439.equals("Configs")) {
            this.drawConfigs(var4, var5, var6, var7, 8.0F, var1, var2, var8);
         } else {
            this.drawScripts(var4, var5, var6, var7, 8.0F, var1, var2, var8);
         }
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f2442.mouseClicked(var1, var2, var3);
      if (this.f2439.equals("Configs")) {
         this.f2443.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      } else {
         this.f2444.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public boolean check(String var1) {
      if (!this.f2441.equals(var1)) {
         this.f2445.setRawScroll(0.0F);
         this.f2441 = var1;
      }

      if (!this.f2440.equals(this.f2439)) {
         String var2 = this.f2439;
         switch (var2) {
            case "Configs":
               this.f2443.clear();
               this.f2444.clear();
               this.f2443.addAll(C359.INSTANCE.getSideGui().getConfigPanel().getCloudConfigRects());
               break;
            case "Scripts":
               this.f2443.clear();
               this.f2444.clear();
               this.f2444.addAll(C359.INSTANCE.getSideGui().getScriptPanel().getCloudScriptRects());
         }

         this.f2440 = this.f2439;
         return true;
      } else {
         return false;
      }
   }

   public void setSearchType(String var1) {
      this.f2439 = var1;
   }

   public void drawScripts(float var1, float var2, float var3, float var4, float var5, int var6, int var7, String var8) {
      if (!C359.INSTANCE.getCloudDataManager().isRefreshing()) {
         this.f2444.sort(Comparator.comparing(C141::getSearchScore).reversed());
         float var9 = (var3 - 36.0F) / 3.0F;
         float var10 = this.f2442.isEnabled() ? 38.0F : 90.0F;
         C414.initStencilToWrite();
         C438.drawRound(var1, var2, var3, var4, 5.0F, C132.tripleColor(27, this.getAlpha()));
         C414.readStencilBuffer(1);
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;

         for (C141 var15 : this.f2444) {
            C119 var16 = var15.getScript();
            var15.setSearchScore(FuzzySearch.extractOne(var8, Arrays.asList(var16.getName(), var16.getAuthor())).getScore());
            var15.setAlpha(this.getAlpha());
            var15.setAccentColor(this.getAccentColor());
            if (var11 > 2) {
               var12 = 0;
               var13 = (int)(var13 + (var10 + 12.0F));
               var11 = 0;
            }

            var15.setX(var1 + 6.0F + var12);
            var15.setY(var2 + 6.0F + var13 + this.f2445.getScroll());
            var15.setWidth(var9);
            var15.setHeight(var10);
            var15.setCompact(this.f2442.isEnabled());
            if (var15.getY() + var15.getHeight() > var2 && var15.getY() < var2 + var4) {
               var15.setClickable(true);
               var15.drawScreen(var6, var7);
            } else {
               var15.setClickable(false);
            }

            var12 = (int)(var12 + (var15.getWidth() + 12.0F));
            var11++;
         }

         this.f2445.setMaxScroll(var13);
         C414.uninitStencilBuffer();
      }
   }

   public void drawConfigs(float var1, float var2, float var3, float var4, float var5, int var6, int var7, String var8) {
      if (!C359.INSTANCE.getCloudDataManager().isRefreshing()) {
         this.f2443.sort(Comparator.comparing(C330::getSearchScore).reversed());
         float var9 = (var3 - 36.0F) / 3.0F;
         float var10 = this.f2442.isEnabled() ? 38.0F : 90.0F;
         C414.initStencilToWrite();
         C438.drawRound(var1, var2, var3, var4, 5.0F, C132.tripleColor(27, this.getAlpha()));
         C414.readStencilBuffer(1);
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;

         for (C330 var15 : this.f2443) {
            C460 var16 = var15.getConfig();
            var15.setSearchScore(FuzzySearch.extractOne(var8, Arrays.asList(var16.getName(), var16.getServer(), var16.getAuthor())).getScore());
            var15.setAlpha(this.getAlpha());
            var15.setAccentColor(this.getAccentColor());
            if (var11 > 2) {
               var12 = 0;
               var13 = (int)(var13 + (var10 + 12.0F));
               var11 = 0;
            }

            var15.setX(var1 + 6.0F + var12);
            var15.setY(var2 + 6.0F + var13 + this.f2445.getScroll());
            var15.setWidth(var9);
            var15.setHeight(var10);
            var15.setCompact(this.f2442.isEnabled());
            if (var15.getY() + var15.getHeight() > var2 && var15.getY() < var2 + var4) {
               var15.setClickable(true);
               var15.drawScreen(var6, var7);
            } else {
               var15.setClickable(false);
            }

            var12 = (int)(var12 + (var15.getWidth() + 12.0F));
            var11++;
         }

         this.f2445.setMaxScroll(var13);
         C414.uninitStencilBuffer();
      }
   }
}
