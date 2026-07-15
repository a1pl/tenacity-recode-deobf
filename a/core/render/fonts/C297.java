package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;

public class C297 implements C292 {
   private final C16 f1752;
   private final float f1753 = 110.0F;
   private final float f1754 = 18.0F;
   public C148 animation;
   public C148 openingAnimation;
   public HashMap<C202, C148> moduleAnimMap = new HashMap<>();
   private boolean f1755;
   private List<C202> f1756;

   public C297(C16 var1) {
      this.f1752 = var1;
   }

   @Override
   public void initGui() {
      if (this.f1756 == null) {
         this.f1756 = new ArrayList<>();

         for (C72 var2 : C359.INSTANCE
            .getModuleCollection()
            .getModulesInCategory(this.f1752)
            .stream()
            .sorted(Comparator.comparing(C72::getName))
            .collect(Collectors.toList())) {
            C202 var3 = new C202(var2);
            this.f1756.add(var3);
            this.moduleAnimMap.put(var3, new C324(250, 1.0));
         }
      }

      if (this.f1756 != null) {
         this.f1756.forEach(C202::initGui);
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f1756 != null) {
         this.f1756.forEach(var2x -> var2x.keyTyped(var1, var2));
         this.f1755 = this.f1756.stream().anyMatch(C202::isTyping);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (this.f1756 != null) {
         float var3 = (float)Math.max(0.0, Math.min(255.0, 255.0 * this.animation.getOutput()));
         int var4 = (int)var3;
         int var5 = new Color(29, 29, 29, var4).getRGB();
         int var6 = new Color(255, 255, 255, var4).getRGB();
         this.f1752.getDrag().onDraw(var1, var2);
         float var7 = this.f1752.getDrag().getX();
         float var8 = this.f1752.getDrag().getY();
         Gui.drawRect2(var7, var8, 110.0, 18.0, var5);
         C333.resetColor();
         tenacityBoldFont26.drawString(this.f1752.name, var7 + 5.0F, var8 + tenacityBoldFont26.getMiddleOfBox(18.0F), var6);
         String var9 = this.f1752.icon;
         C333.resetColor();
         iconFont20.drawString(var9, (float)((double)(var7 + 110.0F) - (iconFont20.getStringWidth(var9) + 5.0F)), var8 + iconFont20.getMiddleOfBox(18.0F), var6);
         if (C451.scrollMode.getMode().equals("Value")) {
            C72.allowedClickGuiHeight = C451.clickHeight.getValue().floatValue();
         } else {
            ScaledResolution var10 = new ScaledResolution(mc);
            C72.allowedClickGuiHeight = 2 * var10.getScaledHeight() / 3.0F;
         }

         float var19 = C72.allowedClickGuiHeight;
         boolean var11 = C424.isHovering(var7, var8 + 18.0F, 110.0F, var19, var1, var2);
         C414.initStencilToWrite();
         Gui.drawRect2(var7 - 100.0F, var8 + 18.0F, 260.0, var19, -1);
         C414.readStencilBuffer(1);
         double var12 = this.f1752.getScroll().getScroll();
         double var14 = 0.0;

         for (C202 var17 : this.f1756) {
            C148 var18 = this.moduleAnimMap.get(var17);
            var18.setDirection(var17.module.isExpanded() ? C155.FORWARDS : C155.BACKWARDS);
            var17.settingAnimation = var18;
            var17.alphaAnimation = var4;
            var17.x = var7;
            var17.height = 17.0F;
            var17.panelLimitY = var8;
            var17.openingAnimation = this.openingAnimation;
            var17.y = (float)(var8 + 18.0F + var14 * 17.0 + C42.roundToHalf(var12));
            var17.width = 110.0F;
            var17.drawScreen(var1, var2);
            var14 += 1.0 + var17.getSettingSize();
         }

         this.f1755 = this.f1756.stream().anyMatch(C202::isTyping);
         if (var11) {
            this.f1752.getScroll().onScroll(30);
            float var20 = (float)(var14 * 17.0 - var19);
            this.f1752.getScroll().setMaxScroll(Math.max(0.0F, var20));
         }

         C414.uninitStencilBuffer();
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.f1752.getDrag().getX(), this.f1752.getDrag().getY(), 110.0F, 18.0F, var1, var2);
      this.f1752.getDrag().onClick(var1, var2, var3, var4);
      if (this.f1756 != null) {
         this.f1756.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f1752.getDrag().onRelease(var3);
      if (this.f1756 != null) {
         this.f1756.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
      }
   }

   public boolean isTyping() {
      return this.f1755;
   }
}
