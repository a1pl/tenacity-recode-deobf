package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;

public class C283 extends C441 {
   public final C16 category;
   public C16 currentCategory;
   private C148 f1676;
   private C148 f1677;
   public C148 expandAnimation;

   public C283(C16 var1) {
      this.category = var1;
   }

   @Override
   public void initGui() {
      this.f1676 = new C74(200, 1.0);
      this.f1677 = new C324(250, 1.0);
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      boolean var3 = C424.isHovering(this.x, this.y - 3.0F, 83 - (this.expandAnimation.getDirection().forwards() ? 62 : 0), 18.0F, var1, var2);
      this.f1676.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      this.f1676.setDuration(var3 ? 200 : 350);
      this.f1677.setDirection(this.currentCategory == this.category ? C155.FORWARDS : C155.BACKWARDS);
      int var4 = C132.interpolateColor(new Color(68, 71, 78), new Color(115, 115, 115), this.f1676.getOutput().floatValue());
      var4 = C132.interpolateColor(new Color(var4), new Color(-1), this.f1677.getOutput().floatValue());
      float var5 = 0.0F;
      if (this.category == C16.COMBAT) {
         var5 = 2.5F;
      }

      GlStateManager.color(1.0F, 1.0F, 1.0F);
      C150.iconFont35.drawCenteredString(this.category.icon, this.x + 10.0F + var5, this.y, var4);
      GlStateManager.color(1.0F, 1.0F, 1.0F);
      float var6 = 10.0F * this.expandAnimation.getOutput().floatValue();
      tenacityFont24.drawString(this.category.name, this.x + 27.0F + var6, this.y, var4);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.x, this.y - 3.0F, 83 - (this.expandAnimation.getDirection().forwards() ? 62 : 0), 18.0F, var1, var2);
      this.hovering = var4 && var3 == 0;
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
