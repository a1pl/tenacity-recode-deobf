package a.modules.impl.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import me.xdrop.fuzzywuzzy.FuzzySearch;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class C6 extends GuiScreen {
   public static final C356 drag = new C356(40.0F, 40.0F);
   private final Color f28 = new Color(30, 31, 35);
   private final Color f29 = new Color(47, 49, 54);
   private final Color f30 = new Color(68, 71, 78);
   private final List<C452> f31 = new ArrayList<>();
   private final List<C441> f32 = new ArrayList() {
      {
         for (C16 var5 : C16.values()) {
            this.add(new C283(var5));
         }
      }
   };
   public float rectHeight = 255.0F;
   public float rectWidth = 370.0F;
   private C16 f33 = C16.COMBAT;
   private C148 f34;
   private C148 f35;
   private C304 f36;
   private HashMap<C16, ArrayList<C137>> f37;
   private boolean f38 = true;
   public boolean typing;
   private float f39 = 0.0F;
   private final List<C137> f40 = new ArrayList<>();
   private final List<String> f41 = new ArrayList<>();
   private String f42;

   public void drawBigRect() {
      float var1 = drag.getX();
      float var2 = drag.getY();
      if (!this.f34.isDone()) {
         var1 -= this.width + this.rectWidth / 2.0F;
         var1 += (this.width + this.rectWidth / 2.0F) * this.f34.getOutput().floatValue();
      } else if (this.f34.getDirection().equals(C155.BACKWARDS)) {
         return;
      }

      C438.drawRound(var1, var2, this.rectWidth, this.rectHeight, 10.0F, Color.BLACK);
   }

   @Override
   public void onDrag(int var1, int var2) {
      if (this.f38) {
         drag.setX(this.width / 2.0F - this.rectWidth / 2.0F);
         drag.setY(this.height / 2.0F - this.rectHeight / 2.0F);
         this.f38 = false;
      }

      drag.onDraw(var1, var2);
      C359.INSTANCE.getSideGui().onDrag(var1, var2);
   }

   @Override
   public void initGui() {
      if (this.f38) {
         drag.setX(this.width / 2.0F - this.rectWidth / 2.0F);
         drag.setY(this.height / 2.0F - this.rectHeight / 2.0F);
         this.f38 = false;
      }

      if (this.f36 == null) {
         this.f36 = new C304();
      }

      C359.INSTANCE.getSideGui().initGui();
      C359.INSTANCE.getSearchBar().initGui();
      C451 var1 = C359.INSTANCE.getModuleCollection().getModule(C451.class);
      this.f33 = var1.getActiveCategory();
      this.f32.forEach(C441::initGui);
      this.f34 = new C324(300, 1.0);
      this.f35 = new C324(250, 1.0);
      if (this.f37 != null) {
         this.f37.forEach((var0, var1x) -> var1x.forEach(C137::initGui));
      }

      this.f36.initGui();
   }

   @Override
   protected void keyTyped(char var1, int var2) {
      if (var2 == 1 && !this.typing) {
         if (C359.INSTANCE.getSearchBar().isFocused()) {
            C359.INSTANCE.getSearchBar().getSearchField().setText("");
            C359.INSTANCE.getSearchBar().getSearchField().setFocused(false);
            return;
         }

         if (C359.INSTANCE.getSideGui().isFocused()) {
            C359.INSTANCE.getSideGui().setFocused(false);
            return;
         }

         C359.INSTANCE.getSearchBar().getOpenAnimation().setDirection(C155.BACKWARDS);
         this.f34.setDirection(C155.BACKWARDS);
         C451 var3 = C359.INSTANCE.getModuleCollection().getModule(C451.class);
         var3.setActiveCategory(this.f33);
      }

      C359.INSTANCE.getSideGui().keyTyped(var1, var2);
      C359.INSTANCE.getSearchBar().keyTyped(var1, var2);
      this.f36.keyTyped(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2, float var3) {
      if (!C342.reloadModules && this.f37 != null) {
         this.typing = this.f36.isTyping()
            || C359.INSTANCE.getSideGui().isFocused() && C359.INSTANCE.getSideGui().isTyping()
            || C359.INSTANCE.getSearchBar().isTyping();
         if (C451.walk.isEnabled() && !this.typing) {
            C230.updateStates();
         }

         boolean var19 = C359.INSTANCE.getSideGui().isFocused();
         int var20 = var19 ? 0 : var1;
         int var21 = var19 ? 0 : var2;
         this.f39 = 0.0F;
         drag.onDraw(var20, var21);
         float var22 = drag.getX();
         float var24 = drag.getY();
         if (!this.f34.isDone()) {
            var22 -= this.width + this.rectWidth / 2.0F;
            var22 += (this.width + this.rectWidth / 2.0F) * this.f34.getOutput().floatValue();
         } else if (this.f34.getDirection().equals(C155.BACKWARDS)) {
            mc.displayGuiScreen(null);
            return;
         }

         C438.drawRound(var22, var24, this.rectWidth, this.rectHeight, 10.0F, this.f28);
         float var25 = 100.0F - 55.0F * this.f35.getOutput().floatValue();
         boolean var26 = C424.isHovering(var22, var24, var25, this.rectHeight, var20, var21);
         boolean var11 = C359.INSTANCE.getSearchBar().isFocused();
         if (this.f35.isDone()) {
            this.f35.setDirection(var26 && !var11 ? C155.BACKWARDS : C155.FORWARDS);
         }

         C438.drawRound(var22, var24, 100.0F - 55.0F * this.f35.getOutput().floatValue(), this.rectHeight, 10.0F, this.f29);
         this.adjustWidth(55.0F - 55.0F * this.f35.getOutput().floatValue());
         C414.initStencilToWrite();
         Gui.drawRect2(var22, var24, 100.0F - 55.0F * this.f35.getOutput().floatValue(), this.rectHeight, -1);
         C414.readStencilBuffer(1);
         GL11.glEnable(3042);
         mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/modernlogo.png"));
         Gui.drawModalRectWithCustomSizedTexture(var22 + 9.0F + 3.0F * this.f35.getOutput().floatValue(), var24 + 6.0F, 0.0F, 0.0F, 20.5F, 20.5F, 20.5F, 20.5F);
         GL11.glDisable(3042);
         Gui.drawRect2(var22 + 10.0F, var24 + 35.0F, 80.0F - 55.0F * this.f35.getOutput().floatValue(), 1.0, this.f30.getRGB());
         float var12 = 10.0F * this.f35.getOutput().floatValue();
         C150.tenacityFont20.drawString("Tenacity", var22 + 35.0F + var12, var24 + 13.0F, -1);
         C150.tenacityFont14.drawString("5.12.4", var22 + 41.0F + C150.tenacityFont18.getStringWidth("Tenacity") + var12, var24 + 15.5F, new Color(98, 98, 98));
         byte var13 = 0;

         for (C441 var15 : this.f32) {
            var15.x = var22 + 8.0F + 4.0F * this.f35.getOutput().floatValue();
            var15.y = var24 + 50.0F + var13;
            C283 var16 = (C283)var15;
            var16.expandAnimation = this.f35;
            var16.currentCategory = var11 ? null : this.f33;
            var15.drawScreen(var20, var21);
            var13 += 30;
         }

         C414.uninitStencilBuffer();
         float var27 = 100.0F - 55.0F * this.f35.getOutput().floatValue();
         C414.initStencilToWrite();
         C438.drawRound(var22, var24, this.rectWidth, this.rectHeight, 10.0F, this.f28);
         C414.readStencilBuffer(1);
         this.f36.x = var22 + var27 + 10.0F;
         this.f36.y = var24 + 20.0F;
         this.f36.bigRecty = var24;
         this.f36.modules = this.getModuleRects(this.f33);
         this.f36.currentCategory = var11 ? null : this.f33;
         this.f36.expandAnim = this.f35;
         this.f36.drawScreen(var20, var21);
         C414.uninitStencilBuffer();
         C165 var28 = C359.INSTANCE.getSideGui();
         var28.getOpenAnimation().setDirection(this.f34.getDirection());
         var28.drawScreen(var1, var2);
         C4 var29 = C359.INSTANCE.getSearchBar();
         var29.setAlpha(this.f34.getOutput().floatValue() * (1.0F - var28.getClickAnimation().getOutput().floatValue()));
         var29.drawScreen(var20, var21);

         for (C452 var18 : this.f31) {
            var18.drawScreen(var20, var21);
         }

         this.rectWidth = 370.0F + this.f39;
      } else {
         if (this.f37 == null) {
            this.f37 = new HashMap<>();
         } else {
            this.f37.clear();
         }

         for (C16 var7 : C16.values()) {
            ArrayList var8 = new ArrayList();

            for (C72 var10 : C359.INSTANCE.getModuleCollection().getModulesInCategory(var7)) {
               var8.add(new C137(var10));
            }

            this.f37.put(var7, var8);
         }

         this.f37.forEach((var0, var1x) -> var1x.forEach(C137::initGui));
         this.f36.refreshSettingMap();
         C342.reloadModules = false;
      }
   }

   @Override
   protected void mouseClicked(int var1, int var2, int var3) {
      double var5 = drag.getX();
      double var7 = drag.getY();
      boolean var9 = C424.isHovering((float)var5, (float)var7, 400.0F, 20.0F, var1, var2);
      if (!C359.INSTANCE.getSideGui().isFocused()) {
         drag.onClick(var1, var2, var3, var9);
         this.f31.removeIf(var0 -> var0.fadeAnimation.isDone() && var0.fadeAnimation.getDirection().equals(C155.BACKWARDS));
         C452 var10 = new C452();
         var10.x = var1;
         var10.y = var2;
         this.f31.add(var10);

         for (C441 var12 : this.f32) {
            var12.mouseClicked(var1, var2, var3);
            if (var12.hovering) {
               this.f33 = ((C283)var12).category;
               return;
            }
         }

         this.f36.mouseClicked(var1, var2, var3);
      }

      C359.INSTANCE.getSideGui().mouseClicked(var1, var2, var3);
      C359.INSTANCE.getSearchBar().mouseClicked(var1, var2, var3);
   }

   @Override
   protected void mouseReleased(int var1, int var2, int var3) {
      if (!C359.INSTANCE.getSideGui().isFocused()) {
         drag.onRelease(var3);
         this.f36.mouseReleased(var1, var2, var3);
      }

      C359.INSTANCE.getSideGui().mouseReleased(var1, var2, var3);
      C359.INSTANCE.getSearchBar().mouseReleased(var1, var2, var3);
   }

   @Override
   public boolean doesGuiPauseGame() {
      return false;
   }

   public void adjustWidth(float var1) {
      this.f39 += var1;
   }

   public List<C137> getModuleRects(C16 var1) {
      if (!C359.INSTANCE.getSearchBar().isFocused()) {
         return this.f37.get(var1);
      } else {
         String var2 = C359.INSTANCE.getSearchBar().getSearchField().getText();
         if (var2.equals(this.f42)) {
            return this.f40;
         } else {
            this.f42 = var2;
            List var3 = this.f37.values().stream().flatMap(Collection::stream).collect(Collectors.toList());
            this.f40.clear();
            var3.forEach(var2x -> {
               this.f41.clear();
               C72 var3x = var2x.module;
               this.f41.add(var3x.getName());
               this.f41.add(var3x.getCategory().name);
               if (!var3x.getAuthor().isEmpty()) {
                  this.f41.add(var3x.getAuthor());
               }

               for (C41 var5 : var3x.getSettingsList()) {
                  this.f41.add(var5.name);
               }

               var2x.setSearchScore(FuzzySearch.extractOne(var2, this.f41).getScore());
            });
            this.f40
               .addAll(
                  var3.stream()
                     .filter(var0 -> var0.getSearchScore() > 60)
                     .sorted(Comparator.comparingInt(C137::getSearchScore).reversed())
                     .collect(Collectors.toList())
               );
            return this.f40;
         }
      }
   }
}
