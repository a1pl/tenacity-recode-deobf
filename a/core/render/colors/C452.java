package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class C452 extends C441 {
   public final C148 fadeAnimation = new C324(150, 1.0, C155.FORWARDS);
   private final C148 f2852 = new C324(450, 1.0);

   public C452() {
      this.fadeAnimation.setDirection(C155.FORWARDS);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      if (this.fadeAnimation.isDone() && this.fadeAnimation.getDirection().equals(C155.FORWARDS)) {
         this.fadeAnimation.setDirection(C155.BACKWARDS);
         this.fadeAnimation.setDuration(300);
      }

      GlStateManager.alphaFunc(516, 0.15F);
      int var3 = C132.interpolateColor(new Color(249, 249, 249, 28), new Color(255, 255, 240), this.fadeAnimation.getOutput().floatValue());
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      C333.drawUnfilledCircle(this.x, this.y, 1.0F + 6.0F * this.f2852.getOutput().floatValue(), 4.0F, var3);
      GlStateManager.alphaFunc(516, 0.1F);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
