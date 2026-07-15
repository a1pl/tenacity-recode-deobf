package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public class C458 implements C292 {
   private final C16 f2925;
   private final float f2926 = 105.0F;
   private final float f2927 = 15.0F;
   private boolean f2928;
   public final C179<C148, C148> openingAnimations;
   private List<C227> f2929;
   float actualHeight = 0.0F;
   private final List<String> f2930 = new ArrayList<>();
   private String f2931;
   private final List<C227> f2932 = new ArrayList<>();

   public C458(C16 var1, C179<C148, C148> var2) {
      this.f2925 = var1;
      this.openingAnimations = var2;
   }

   @Override
   public void initGui() {
      if (this.f2929 == null) {
         this.f2929 = new ArrayList<>();

         for (C72 var2 : C359.INSTANCE
            .getModuleCollection()
            .getModulesInCategory(this.f2925)
            .stream()
            .sorted(Comparator.comparing(C72::getName))
            .collect(Collectors.toList())) {
            this.f2929.add(new C227(var2));
         }
      }

      if (this.f2929 != null) {
         this.f2929.forEach(C227::initGui);
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f2929 != null) {
         this.f2929.forEach(var2x -> var2x.keyTyped(var1, var2));
      }
   }

   @Override
   public void onDrag(int var1, int var2) {
      this.f2925.getDrag().onDraw(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (this.f2929 != null) {
         if (this.f2925.equals(C16.SCRIPTS) && C342.reloadModules) {
            this.f2929.clear();

            for (C72 var24 : C359.INSTANCE
               .getModuleCollection()
               .getModulesInCategory(this.f2925)
               .stream()
               .sorted(Comparator.comparing(C72::getName))
               .collect(Collectors.toList())) {
               this.f2929.add(new C227(var24));
            }

            C342.reloadModules = false;
         } else if (this.openingAnimations != null) {
            float var3 = Math.min(1.0F, this.openingAnimations.getFirst().getOutput().floatValue());
            C429 var4 = C429.getCurrentTheme();
            C179 var5 = C296.getClientColors();
            float var6 = var3 * var3;
            if (C451.transparent.isEnabled()) {
               var6 *= 0.75F;
            }

            Color var7 = C132.applyOpacity((Color)var5.getFirst(), var6);
            Color var8 = C132.applyOpacity((Color)var5.getSecond(), var6);
            int var9 = C132.applyOpacity(-1, var3);
            float var10 = this.f2925.getDrag().getX();
            float var11 = this.f2925.getDrag().getY();
            if (C451.scrollMode.getMode().equals("Value")) {
               C72.allowedClickGuiHeight = C451.clickHeight.getValue().floatValue();
            } else {
               ScaledResolution var12 = new ScaledResolution(mc);
               C72.allowedClickGuiHeight = 2 * var12.getScaledHeight() / 3.0F;
            }

            float var25 = C72.allowedClickGuiHeight;
            boolean var13 = C424.isHovering(var10, var11 + 15.0F, 105.0F, var25, var1, var2);
            C333.resetColor();
            float var14 = Math.min(this.actualHeight, C72.allowedClickGuiHeight);
            if (C451.outlineAccent.isEnabled()) {
               if (var4.equals(C429.RED_COFFEE)) {
                  Color var15 = var7;
                  var7 = var8;
                  var8 = var15;
               }

               if (C224.gradient) {
                  C438.drawGradientVertical(var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, var7, var8);
               } else {
                  C438.drawRound(var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, var7);
               }
            } else {
               C438.drawRound(var10 - 0.75F, var11 - 0.5F, 106.5F, var14 + 15.0F + 1.5F, 5.0F, C132.tripleColor(20, var6));
               if (!C451.transparent.isEnabled()) {
                  Gui.drawRect2(var10, var11 + 15.0F, 105.0, 3.0, var7.getRGB());
               }

               if (C224.gradient) {
                  C438.drawGradientVertical(var10 + 1.0F, var11 + 15.0F + 1.0F, 103.0F, var14 - 2.0F, 4.0F, var7, var8);
               } else {
                  C438.drawRound(var10 + 0.8F, var11 + 15.0F + 0.8F, 103.4F, var14 - 1.6F, 3.5F, var7);
               }
            }

            C414.initStencilToWrite();
            C438.drawRound(var10 + 1.0F, var11 + 15.0F + 5.0F, 103.0F, var14 - 6.0F, 3.0F, Color.BLACK);
            Gui.drawRect2(var10, var11 + 15.0F, 105.0, 10.0, Color.BLACK.getRGB());
            C414.readStencilBuffer(1);
            double var26 = this.f2925.getScroll().getScroll();
            double var17 = 0.0;

            for (C227 var21 : this.getModuleRects()) {
               var21.alpha = var3;
               var21.x = var10 - 0.5F;
               var21.height = 14.0F;
               var21.panelLimitY = var11 + 15.0F - 2.0F;
               var21.y = (float)(var11 + 15.0F + var17 * 14.0 + C42.roundToHalf(var26));
               var21.width = 106.0F;
               var21.drawScreen(var1, var2);
               var17 += 1.0 + var21.getSettingSize() * 1.1428572F;
            }

            this.f2928 = this.getModuleRects().stream().anyMatch(C227::isTyping);
            this.actualHeight = (float)(var17 * 14.0);
            if (var13) {
               this.f2925.getScroll().onScroll(25);
               float var27 = (float)(var17 * 14.0 - var25);
               this.f2925.getScroll().setMaxScroll(Math.max(0.0F, var27));
            }

            C414.uninitStencilBuffer();
            C333.resetColor();
            String var29 = this.f2925.name;
            float var28;
            switch (var29) {
               case "Movement":
               case "Player":
               case "Misc":
                  var28 = 0.5F;
                  break;
               case "Render":
                  var28 = 1.0F;
                  break;
               case "Exploit":
               case "Scripts":
                  var28 = 1.0F;
                  break;
               default:
                  var28 = 0.0F;
            }

            C333.resetColor();
            float var30 = tenacityBoldFont22.getStringWidth(this.f2925.name + " ") / 2.0F;
            iconFont20.drawCenteredString(this.f2925.icon, var10 + 52.5F + var30, var11 + iconFont20.getMiddleOfBox(15.0F) + var28, var9);
            C333.resetColor();
            tenacityBoldFont22.drawString(
               this.f2925.name,
               var10 + (52.5F - var30 - iconFont20.getStringWidth(this.f2925.icon) / 2.0F),
               var11 + tenacityBoldFont22.getMiddleOfBox(15.0F),
               var9
            );
         }
      }
   }

   public void renderEffects() {
      float var1 = this.f2925.getDrag().getX();
      float var2 = this.f2925.getDrag().getY();
      float var3 = Math.min(1.0F, this.openingAnimations.getFirst().getOutput().floatValue());
      var3 *= var3;
      C429 var4 = C429.getCurrentTheme();
      C179 var5 = var4.getColors();
      Color var6 = C132.applyOpacity((Color)var5.getFirst(), var3);
      Color var7 = C132.applyOpacity((Color)var5.getSecond(), var3);
      float var8 = Math.min(this.actualHeight, C72.allowedClickGuiHeight);
      boolean var9 = C215.glowOptions.getSetting("ClickGui").isEnabled();
      if (!C451.outlineAccent.isEnabled()) {
         C438.drawRound(var1 - 0.75F, var2 - 0.5F, 106.5F, var8 + 15.0F + 1.5F, 5.0F, Color.BLACK);
      } else {
         if (C224.gradient && var9 && C451.outlineAccent.isEnabled()) {
            if (var4.equals(C429.RED_COFFEE)) {
               Color var10 = var6;
               var6 = var7;
               var7 = var10;
            }

            C438.drawGradientVertical(var1 - 0.75F, var2 - 0.5F, 106.5F, var8 + 15.0F + 1.5F, 5.0F, var6, var7);
         } else {
            C438.drawRound(
               var1 - 0.75F,
               var2 - 0.5F,
               106.5F,
               var8 + 15.0F + 1.5F,
               5.0F,
               var9 && C451.outlineAccent.isEnabled() ? var6 : C132.applyOpacity(Color.BLACK, var3)
            );
         }
      }
   }

   public void drawToolTips(int var1, int var2) {
      if (this.getModuleRects() != null) {
         this.getModuleRects().forEach(var2x -> {
            if (var2x.tooltipObject != null) {
               var2x.tooltipObject.drawScreen(var1, var2);
            }
         });
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.f2925.getDrag().getX(), this.f2925.getDrag().getY(), 105.0F, 15.0F, var1, var2);
      this.f2925.getDrag().onClick(var1, var2, var3, var4);
      this.getModuleRects().forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f2925.getDrag().onRelease(var3);
      this.getModuleRects().forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
   }

   public List<C227> getModuleRects() {
      if (!C359.INSTANCE.getSearchBar().isFocused()) {
         return this.f2929;
      } else {
         String var1 = C359.INSTANCE.getSearchBar().getSearchField().getText();
         if (var1.equals(this.f2931)) {
            return this.f2932;
         } else {
            this.f2931 = var1;
            this.f2932.clear();

            for (C227 var3 : this.f2929) {
               this.f2930.clear();
               C72 var4 = var3.module;
               this.f2930.add(var4.getName());
               this.f2930.add(var4.getCategory().name);
               if (!var4.getAuthor().isEmpty()) {
                  this.f2930.add(var4.getAuthor());
               }

               for (C41 var6 : var4.getSettingsList()) {
                  this.f2930.add(var6.name);
               }

               var3.setSearchScore(FuzzySearch.extractOne(var1, this.f2930).getScore());
            }

            this.f2932
               .addAll(
                  this.f2929
                     .stream()
                     .filter(var0 -> var0.getSearchScore() > 60)
                     .sorted(Comparator.comparingInt(C227::getSearchScore).reversed())
                     .collect(Collectors.toList())
               );
            return this.f2932;
         }
      }
   }

   public boolean isTyping() {
      return this.f2928;
   }
}
