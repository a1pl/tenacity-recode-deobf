package a.core.render.fonts;

import java.awt.Color;
import org.lwjgl.input.Keyboard;

public class C426 extends C114<C369> {
   private boolean f2613;
   private final C148 f2614 = new C324(250, 1.0, C155.BACKWARDS);
   private final C148 f2615 = new C324(250, 1.0, C155.BACKWARDS);

   public C426(C369 var1) {
      super(var1);
   }

   @Override
   public void initGui() {
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.f2613) {
         if (var2 != 57 && var2 != 1 && var2 != 211) {
            this.getSetting().setCode(var2);
         } else {
            this.getSetting().setCode(0);
         }

         this.typing = false;
         this.f2613 = false;
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f2614.setDirection(this.f2613 ? C155.FORWARDS : C155.BACKWARDS);
      String var3 = Keyboard.getKeyName(this.getSetting().getCode());
      float var4 = tenacityFont16.getStringWidth("Bind: §l" + var3);
      float var5 = this.x + this.width / 2.0F - var4 / 2.0F;
      float var6 = this.y + tenacityFont16.getMiddleOfBox(this.height);
      boolean var7 = C424.isHovering(var5 - 3.0F, var6 - 2.0F, var4 + 6.0F, tenacityFont16.getHeight() + 4, var1, var2);
      this.f2615.setDirection(var7 ? C155.FORWARDS : C155.BACKWARDS);
      Color var8 = C132.brighter(this.settingRectColor, 0.7F - 0.25F * this.f2615.getOutput().floatValue());
      C438.drawRound(var5 - 3.0F, var6 - 2.0F, var4 + 6.0F, tenacityFont16.getHeight() + 4, 4.0F, var8);
      tenacityFont16.drawCenteredString("Bind: §l" + var3, this.x + this.width / 2.0F, this.y + tenacityFont16.getMiddleOfBox(this.height), this.textColor);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      String var4 = Keyboard.getKeyName(this.getSetting().getCode());
      String var5 = "§fBind: §r" + var4;
      float var6 = tenacityFont18.getStringWidth(var5);
      float var7 = this.x + this.width / 2.0F - var6 / 2.0F;
      float var8 = this.y + tenacityFont18.getMiddleOfBox(this.height);
      float var9 = tenacityFont18.getHeight() + 4;
      boolean var10 = C424.isHovering(var7 - 3.0F, var8 - 2.0F, var6 + 6.0F, tenacityFont18.getHeight() + 4, var1, var2);
      if (this.isClickable(var8 + var9) && var10 && var3 == 0) {
         this.f2613 = true;
         this.typing = true;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
