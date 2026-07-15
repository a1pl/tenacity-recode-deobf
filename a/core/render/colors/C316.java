package a.core.render.colors;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class C316 implements C292 {
   public float x;
   public float y;
   public float width;
   public float height;
   public float alpha;
   public final List<C397> faqButtons;
   private C431 f1910 = new C431();

   public C316() {
      this.faqButtons = new ArrayList<>();
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      C438.drawRound(this.x, this.y, this.width, this.height, 5.0F, C132.tripleColor(27, this.alpha));
      if (C424.isHovering(this.x, this.y, this.width, this.height, var1, var2)) {
         this.f1910.onScroll(35);
      }

      C414.initStencilToWrite();
      C438.drawRound(this.x, this.y, this.width, this.height, 5.0F, Color.WHITE);
      C414.readStencilBuffer(1);
      float var3 = 0.0F;

      for (C397 var5 : this.faqButtons) {
         var5.setX(this.x + 5.0F);
         var5.setWidth(this.width - 10.0F);
         var5.setHeight(20.0F);
         var5.setY((float)(this.y + 5.0F + var3 * var5.getHeight() + C42.roundToHalf(this.f1910.getScroll())));
         var5.setAlpha(this.alpha);
         var5.drawScreen(var1, var2);
         var3 += var5.getCount() + 0.25F;
      }

      float var6 = var3 * 20.0F - (this.height - 5.0F);
      this.f1910.setMaxScroll(Math.max(0.0F, var6));
      C414.uninitStencilBuffer();
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.faqButtons.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
