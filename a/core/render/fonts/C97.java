package a.core.render.fonts;

import net.minecraft.util.ResourceLocation;

public class C97 implements C292 {
   public final String text;
   private C148 f564;
   public float x;
   public float y;
   public float width;
   public float height;
   public Runnable clickAction;
   private static final ResourceLocation f565 = new ResourceLocation("Tenacity/MainMenu/menu-rect.png");

   public C97(String var1) {
      this.text = var1;
   }

   @Override
   public void initGui() {
      this.f564 = new C324(200, 1.0);
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void drawScreen(int var1, int var2) {
      boolean var3 = C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      this.f564.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      C333.color(-1);
      C333.drawImage(f565, this.x, this.y, this.width, this.height);
      tenacityFont22.drawCenteredString(this.text, this.x + this.width / 2.0F, this.y + tenacityFont22.getMiddleOfBox(this.height), -1);
   }

   public void drawOutline() {
      C333.drawImage(f565, this.x, this.y, this.width, this.height);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      if (var4) {
         this.clickAction.run();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
