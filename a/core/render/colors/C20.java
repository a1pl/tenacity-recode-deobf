package a.core.render.colors;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;

public class C20 implements C292 {
   public float x;
   public float y;
   public float rectWidth;
   public float rectHeight;
   public C16 currentCat;
   public List<C147> moduleRects;
   private HashMap<C16, C431> f78;
   private boolean f79;
   public boolean typing;

   @Override
   public void initGui() {
      this.f78 = new HashMap<>();

      for (C16 var4 : C16.values()) {
         this.f78.put(var4, new C431());
      }

      this.f78.put(null, new C431());
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.moduleRects.forEach(var2x -> var2x.keyTyped(var1, var2));
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.typing = false;
      if (C342.reloadModules) {
         this.initGui();
         C342.reloadModules = false;
      } else {
         int var3 = 0;
         float var4 = 0.0F;
         float var5 = 0.0F;
         float var6 = this.rectHeight - 10.0F;
         C431 var7 = this.f78.get(this.currentCat);
         if (!C359.INSTANCE.getSideGui().isFocused()) {
            var7.onScroll(35);
         }

         for (C147 var9 : this.moduleRects) {
            boolean var10 = var3 % 2 == 1;
            var9.rectWidth = (this.rectWidth - 130.0F) / 2.0F;
            var9.width = this.rectWidth;
            var9.height = this.rectHeight;
            var9.x = this.x + 100.0F + (var10 ? var9.rectWidth + 10.0F : 0.0F);
            var9.y = (float)(this.y + 10.0F + (var10 ? var5 : var4) + C42.roundToHalf(var7.getScroll()));
            var9.drawScreen(var1, var2);
            if (!this.typing) {
               this.typing = var9.typing;
            }

            if (var10) {
               var5 += var9.rectHeight + 30.0F;
            } else {
               var4 += var9.rectHeight + 30.0F;
            }

            var3++;
         }

         var7.setMaxScroll(Math.max(0.0F, Math.max(var4, var5) - 100.0F));
         float var13 = var6 * (this.rectHeight / var7.getMaxScroll());
         var13 = Math.min(this.rectHeight - 10.0F, var13);
         float var15 = -var7.getScroll() / var7.getMaxScroll() * (var6 - var13);
         boolean var16 = C424.isHovering(this.x + this.rectWidth - 10.0F, this.y + 5.0F + var15, 5.0F, var13, var1, var2);
         C438.drawRound(this.x + this.rectWidth - 10.0F, this.y + 5.0F, 5.0F, var6, 2.0F, new Color(32, 32, 32));
         Color var11 = new Color(41, 43, 47);
         C438.drawRound(this.x + this.rectWidth - 10.0F, this.y + 5.0F + var15, 5.0F, var13, 2.0F, !var16 && !this.f79 ? var11 : C132.brighter(var11, 0.8F));
         Gui.drawRect2(this.x + this.rectWidth - 9.0F, this.y + 5.0F + var15 + var13 / 2.0F - 2.0F, 3.0, 0.5, new Color(64, 68, 75).getRGB());
         Gui.drawRect2(this.x + this.rectWidth - 9.0F, this.y + 5.0F + var15 + var13 / 2.0F - 0.5, 3.0, 0.5, new Color(64, 68, 75).getRGB());
         Gui.drawRect2(this.x + this.rectWidth - 9.0F, this.y + 5.0F + var15 + var13 / 2.0F + 1.0F, 3.0, 0.5, new Color(64, 68, 75).getRGB());
         if (this.f79) {
            float var12 = (this.y + 5.0F - var2) / var6;
            var7.setRawScroll(Math.max(Math.min(0.0F, var7.getMaxScroll() * var12), -var7.getMaxScroll()));
         }
      }
   }

   public void drawTooltips(int var1, int var2) {
      this.moduleRects.forEach(var2x -> var2x.tooltipObject.drawScreen(var1, var2));
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      float var4 = this.rectHeight - 10.0F;
      C431 var5 = this.f78.get(this.currentCat);
      float var6 = var4 * (this.rectHeight / var5.getMaxScroll());
      float var7 = -var5.getScroll() / var5.getMaxScroll() * (var4 - var6);
      boolean var8 = C424.isHovering(this.x + this.rectWidth - 10.0F, this.y + 5.0F + var7, 5.0F, var6, var1, var2);
      if (var8 && var3 == 0) {
         this.f79 = true;
      }

      this.moduleRects.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      if (this.f79) {
         this.f79 = false;
      }

      this.moduleRects.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
   }
}
