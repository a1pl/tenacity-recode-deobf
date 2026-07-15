package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.gui.Gui;

public class C365 implements C292 {
   public float x;
   public float y;
   public float width;
   public float height;
   public float alpha;
   public final C61 searchField = new C61(tenacityFont20);
   private final C148 f2236 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   public final C45 searchType = new C45("Type", "Configs", "Scripts");
   private final C161 f2237 = new C161("Scripts", "Configs", "Info");
   private final C30 f2238 = new C30("D", "Refresh all of the cloud and local data");
   private String f2239;
   int ticks = 0;
   private final C311 f2240 = new C311();
   private final C148 f2241 = new C324(250, 1.0);

   @Override
   public void initGui() {
      this.f2239 = this.f2237.getCurrentButton();
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (var2 != 1) {
         this.searchField.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (C359.INSTANCE.getCloudDataManager().isRefreshing()) {
         this.f2240.reset();
      }

      boolean var3 = this.searchField.isFocused() || !this.searchField.getText().equals("");
      C438.drawRound(this.x + 0.625F, this.y + 0.625F, this.width - 1.25F, this.height - 1.25F, 5.0F, C132.tripleColor(25, this.alpha));
      Gui.drawRect2(this.x, this.y + this.height - 4.0F, this.width, 4.0, C132.tripleColor(25, this.alpha * this.alpha * this.alpha).getRGB());
      Color var4 = C132.applyOpacity(Color.WHITE, this.alpha);
      tenacityBoldFont32.drawString("Tenacity", this.x + 9.5F, this.y + tenacityBoldFont32.getMiddleOfBox(this.height), var4);
      tenacityFont18.drawString(
         "5.12.4",
         this.x + 9.5F + tenacityBoldFont32.getStringWidth("Tenacity") - 2.0F,
         this.y + tenacityBoldFont32.getMiddleOfBox(this.height) - 2.5F,
         C132.applyOpacity(var4, 0.5F)
      );
      this.f2236.setDirection(!this.searchField.isFocused() && this.searchField.getText().equals("") ? C155.BACKWARDS : C155.FORWARDS);
      float var5 = this.f2236.getOutput().floatValue();
      float var6 = this.alpha * (1.0F - var5);
      this.f2237.setAlpha(var6);
      this.f2237.setRectWidth(75.0F);
      this.f2237.setRectHeight(20.5F);
      this.f2237.setX(this.x + this.width / 2.0F - this.f2237.getTotalWidth() / 2.0F);
      this.f2237.setY(this.y + this.height / 2.0F - this.f2237.getRectHeight() / 2.0F);
      this.f2237.drawScreen(var1, var2);
      if (!var3) {
         this.f2241.setDirection(this.f2240.getTime() > 12000L ? C155.BACKWARDS : C155.FORWARDS);
         tenacityFont14.drawString(
            String.valueOf(Math.round((float)this.f2240.getTime() / 1000.0F)),
            this.f2238.getX() - 15.0F,
            this.y + tenacityFont14.getMiddleOfBox(this.height),
            C132.applyOpacity(-1, this.f2241.getOutput().floatValue())
         );
         this.f2238.setAlpha(var6);
         this.f2238.setX(this.f2237.getX() - (this.f2238.getWidth() + 10.0F));
         this.f2238.setY(this.f2237.getY() + 1.0F + this.f2237.getRectHeight() / 2.0F - this.f2238.getHeight() / 2.0F);
         this.f2238.setAccentColor(Color.WHITE);
         this.f2238.setIconFont(iconFont20);
         this.f2238.setClickAction(() -> C92.runAsync(() -> C359.INSTANCE.getCloudDataManager().refreshData()));
         boolean var7 = C359.INSTANCE.getCloudDataManager().isRefreshing();
         if (var7) {
            float var8 = iconFont20.getStringWidth("D");
            C333.rotateStartReal(
               this.f2238.getX() + var8 / 2.0F,
               this.f2238.getY() + iconFont20.getHeight() / 2.0F - 1.0F,
               var8,
               iconFont20.getHeight(),
               (float)(System.currentTimeMillis() % 1080L) / 3.0F
            );
         }

         this.f2238.drawScreen(var1, var2);
         if (var7) {
            C333.rotateEnd();
         }
      }

      this.searchField.setRadius(5.0F);
      this.searchField.setFill(C132.tripleColor(17, this.alpha));
      this.searchField.setOutline(C132.applyOpacity(Color.WHITE, 0.0F));
      this.searchField.setHeight(this.f2237.getRectHeight());
      this.searchField.setWidth(145.5F + 200.0F * var5);
      float var9 = this.x + this.width - (this.searchField.getRealWidth() + 11.0F);
      this.searchField.setXPosition(C42.interpolateFloat(var9, this.x + this.width / 2.0F - this.searchField.getRealWidth() / 2.0F, var5));
      this.searchField.setYPosition(this.y + this.height / 2.0F - this.searchField.getHeight() / 2.0F);
      this.searchField.setBackgroundText("Search");
      this.searchField.drawTextBox();
      if (!this.f2236.isDone() || this.f2236.finished(C155.FORWARDS)) {
         this.searchType.setWidth(75.0F);
         this.searchType.setHeight(this.f2237.getRectHeight() - 5.5F);
         this.searchType.setX(this.x + this.width - (this.searchType.getWidth() + 11.0F));
         this.searchType.setY(this.y + this.height / 2.0F - this.searchType.getHeight() / 2.0F);
         this.searchType.setAlpha(this.alpha * var5);
         this.searchType.setAccentColor(C132.applyOpacity(C296.getClientColors().getFirst(), this.searchType.getAlpha()));
         this.searchType.drawScreen(var1, var2);
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.searchField.mouseClicked(var1, var2, var3);
      if (!this.searchField.isFocused() && this.searchField.getText().equals("")) {
         if (!C359.INSTANCE.getCloudDataManager().isRefreshing() && this.f2240.hasTimeElapsed(12000L)) {
            this.f2238.mouseClicked(var1, var2, var3);
         }

         this.f2237.mouseClicked(var1, var2, var3);
         this.f2239 = this.f2237.getCurrentButton();
      } else {
         this.searchType.mouseClicked(var1, var2, var3);
         this.f2239 = "Search";
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }

   public C161 getCarouselButtons() {
      return this.f2237;
   }

   public String getCurrentPanel() {
      return this.f2239;
   }

   public void setCurrentPanel(String var1) {
      this.f2239 = var1;
   }
}
