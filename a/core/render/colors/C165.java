package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.ScaledResolution;

public class C165 implements C292 {
   private boolean f930;
   private float f931;
   private float f932;
   private final C148 f933 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f934 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private final C148 f935 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private C365 f936 = new C365();
   private HashMap<String, C222> f937;
   private HashMap<String, C288> f938;
   private static C288 f939;
   private final List<C24> f940 = new ArrayList<>();
   public boolean typing = false;
   private final Color f941 = new Color(70, 220, 130);
   private final Color f942 = new Color(209, 56, 56);
   private final C148 f943 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   private C356 f944;
   private C311 f945;
   private float f946 = 0.0F;
   private boolean f947;

   @Override
   public void onDrag(int var1, int var2) {
      if (this.f944 != null) {
         this.f944.onDraw(var1, var2);
      }
   }

   @Override
   public void initGui() {
      if (this.f937 == null) {
         this.f937 = new HashMap<>();
         this.f937.put("Search", new C394());
         this.f937.put("Info", new C301());
         this.f937.put("Configs", new C360());
         this.f937.put("Scripts", new C257());
      }

      if (this.f938 == null) {
         this.f938 = new HashMap<>();
         this.f938.put("Upload Script", new C434("Script"));
         this.f938.put("Upload Config", new C434("Config"));
         this.f938.put("Edit Script", new C126("Script"));
         this.f938.put("Edit Config", new C126("Config"));
         this.f938.put("Save Config", new C249());
      }

      this.f936.initGui();
      this.f937.values().forEach(C292::initGui);
      this.f930 = false;
      f939 = null;
      this.f945 = new C311();
      this.f931 = 550.0F;
      this.f932 = 350.0F;
      ScaledResolution var1 = new ScaledResolution(mc);
      this.f944 = new C356(var1.getScaledWidth() - 40, var1.getScaledHeight() / 2.0F - this.f932 / 2.0F);
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f930) {
         if (f939 != null) {
            f939.keyTyped(var1, var2);
            if (var2 == 1) {
               this.f943.setDirection(C155.BACKWARDS);
               f939.clear();
            }

            return;
         }

         this.f936.keyTyped(var1, var2);
         if (var2 == 1) {
            if (this.f936.searchField.isFocused() || !this.f936.searchField.getText().equals("")) {
               this.f936.setCurrentPanel(this.f936.getCarouselButtons().getCurrentButton());
            }

            this.f936.searchField.setText("");
            this.f936.searchField.setFocused(false);
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      ScaledResolution var3 = new ScaledResolution(mc);
      C296 var10000 = (C296)C359.INSTANCE.getModuleCollection().get(C296.class);
      C296.getClientColors();
      this.f935.setDirection(this.f930 ? C155.FORWARDS : C155.BACKWARDS);
      if (this.f946 == 0.0F) {
         this.f946 = this.f944.getX();
      } else if (this.f935.isDone()) {
         this.f946 = this.f944.getX();
      }

      if (this.f935.getDirection().forwards() && !this.f935.isDone()) {
         this.f944.setX(C42.interpolateFloat(this.f946, var3.getScaledWidth() / 2.0F - this.f931 / 2.0F, this.f935.getOutput()));
      } else {
         this.f944.setX(C42.interpolateFloat(this.f944.getInitialX(), this.f946, this.f935.getOutput()));
      }

      float var6 = C42.interpolateFloat(var3.getScaledWidth(), this.f944.getX(), this.f933.getOutput());
      float var7 = this.f944.getY();
      boolean var8 = isHovering(var6, var7, this.f931, this.f932, var1, var2);
      if (this.f935.isDone()) {
         this.f934.setDirection(!var8 && !this.f930 ? C155.BACKWARDS : C155.FORWARDS);
      }

      if (this.f935.finished(C155.FORWARDS)) {
         this.f947 = this.f944.getX() + this.f931 / 2.0F + this.f931 / 4.0F > var3.getScaledWidth();
         this.f934.setDirection(this.f947 ? C155.BACKWARDS : this.f934.getDirection());
      } else {
         this.f947 = false;
      }

      Color var9 = C132.tripleColor(35, 0.7F + 0.25F * this.f934.getOutput().floatValue() + 0.05F * this.f935.getOutput().floatValue());
      C438.drawRound(var6 + 0.625F, var7 + 0.625F, this.f931 - 1.25F, this.f932 - 1.25F, 5.0F, var9);
      float var10 = 0.25F + 0.15F * this.f934.getOutput().floatValue() + 0.6F * this.f935.getOutput().floatValue();
      this.f936.x = var6;
      this.f936.y = var7;
      this.f936.width = this.f931;
      this.f936.height = 36.0F;
      this.f936.alpha = var10;
      this.f936.drawScreen(var1, var2);
      this.typing = this.f936.searchField.isFocused() || !this.f936.searchField.getText().equals("") || f939 != null;
      if (this.f930) {
         if (this.f937.containsKey(this.f936.getCurrentPanel())) {
            C222 var11 = this.f937.get(this.f936.getCurrentPanel());
            if (var11 instanceof C394) {
               ((C394)var11).setSearchType(this.f936.searchType.getSelection());
            }

            var11.setX(var6);
            var11.setY(var7 + this.f936.height);
            var11.setWidth(this.f931);
            var11.setHeight(this.f932 - this.f936.height);
            var11.setAlpha(var10);
            var11.drawScreen(var1, var2);
         }

         if (this.f943.finished(C155.BACKWARDS)) {
            f939 = null;
         }

         if (!this.f943.isDone() || this.f943.finished(C155.FORWARDS)) {
            float var12 = this.f943.getOutput().floatValue();
            C438.drawRound(var6 + 0.625F, var7 + 0.625F, this.f931 - 1.25F, this.f932 - 1.25F, 5.0F, C132.applyOpacity(Color.BLACK, 0.4F * var12));
            f939.setX(var6 + this.f931 / 2.0F - f939.getWidth() / 2.0F);
            f939.setY(var7 + this.f932 / 2.0F - f939.getHeight() / 2.0F);
            f939.setAlpha(var10 * var12);
            f939.drawScreen(var1, var2);
         }

         if (!C359.INSTANCE.getCloudDataManager().isRefreshing()) {
            this.f940.forEach(var2x -> var2x.drawScreen(var1, var2));
         }
      }
   }

   public void drawForEffects(boolean var1) {
      ScaledResolution var2 = new ScaledResolution(mc);
      float var3 = C42.interpolateFloat(var2.getScaledWidth(), this.f944.getX(), this.f933.getOutput());
      float var4 = this.f944.getY();
      C438.drawRound(var3 + 0.625F, var4 + 0.625F, this.f931 - 1.25F, this.f932 - 1.25F, 5.0F, Color.BLACK);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = isHovering(this.f944.getX(), this.f944.getY(), this.f931, this.f932, var1, var2);
      if (!this.f930 && var4) {
         this.f930 = true;
      } else if (this.f930) {
         if (f939 != null) {
            f939.mouseClicked(var1, var2, var3);
            return;
         }

         boolean var5 = isHovering(this.f944.getX(), this.f944.getY(), this.f931, 40.0F, var1, var2);
         if (!this.f936.searchField.isFocused() && !this.f936.getCarouselButtons().isHovering()) {
            this.f944.onClick(var1, var2, var3, var5);
         }

         this.f936.mouseClicked(var1, var2, var3);
         if (this.f937.containsKey(this.f936.getCurrentPanel())) {
            this.f937.get(this.f936.getCurrentPanel()).mouseClicked(var1, var2, var3);
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f944.onRelease(var3);
      if (this.f947) {
         this.f930 = false;
      }
   }

   public C257 getScriptPanel() {
      return (C257)this.f937.get("Scripts");
   }

   public C360 getConfigPanel() {
      return (C360)this.f937.get("Configs");
   }

   public void addTooltip(C24 var1) {
      if (!this.f940.contains(var1)) {
         this.f940.add(var1);
      }
   }

   public C288 displayForm(String var1) {
      if (var1 == null) {
         f939.clear();
         this.f943.setDirection(C155.BACKWARDS);
         return null;
      } else {
         f939 = this.f938.get(var1);
         this.f943.setDirection(C155.FORWARDS);
         return f939;
      }
   }

   public static boolean isHovering(float var0, float var1, float var2, float var3, int var4, int var5) {
      return f939 == null && C424.isHovering(var0, var1, var2, var3, var4, var5);
   }

   public boolean isFocused() {
      return this.f930;
   }

   public float getRectWidth() {
      return this.f931;
   }

   public float getRectHeight() {
      return this.f932;
   }

   public C148 getOpenAnimation() {
      return this.f933;
   }

   public C148 getHoverAnimation() {
      return this.f934;
   }

   public C148 getClickAnimation() {
      return this.f935;
   }

   public C365 getHotbar() {
      return this.f936;
   }

   public HashMap<String, C222> getPanels() {
      return this.f937;
   }

   public HashMap<String, C288> getForms() {
      return this.f938;
   }

   public List<C24> getTooltips() {
      return this.f940;
   }

   public boolean isTyping() {
      return this.typing;
   }

   public Color getGreenEnabledColor() {
      return this.f941;
   }

   public Color getRedBadColor() {
      return this.f942;
   }

   public C148 getFormFadeAnimation() {
      return this.f943;
   }

   public C356 getDrag() {
      return this.f944;
   }

   public C311 getTimerUtil() {
      return this.f945;
   }

   public float getAnimateX() {
      return this.f946;
   }

   public boolean isCanSnap() {
      return this.f947;
   }

   public void setFocused(boolean var1) {
      this.f930 = var1;
   }
}
