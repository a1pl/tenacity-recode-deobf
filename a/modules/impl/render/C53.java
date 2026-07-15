package a.modules.impl.render;

public class C53 extends C114<C466> {
   private final C61 f249 = new C61(tenacityFont16);
   boolean setDefaultText = false;

   public C53(C466 var1) {
      super(var1);
   }

   @Override
   public void initGui() {
      this.setDefaultText = false;
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.f249.keyTyped(var1, var2);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      float var3 = this.x + 6.0F;
      float var4 = this.y + 12.0F;
      float var5 = this.width - 12.0F;
      float var6 = this.height - 16.0F;
      if (!this.setDefaultText) {
         this.f249.setText(this.getSetting().getString());
         this.f249.setCursorPositionZero();
         this.setDefaultText = true;
      }

      this.getSetting().setString(this.f249.getText());
      this.f249.setBackgroundText("Type here...");
      float var10003 = this.y + 3.0F;
      tenacityFont14.drawString(this.getSetting().name, var3, var10003, this.textColor);
      this.f249.setXPosition(var3);
      this.f249.setYPosition(var4);
      this.f249.setWidth(var5);
      this.f249.setHeight(var6);
      this.f249.setOutline(this.settingRectColor.brighter().brighter().brighter());
      this.f249.setFill(this.settingRectColor.brighter());
      this.f249.drawTextBox();
      if (!this.typing) {
         this.typing = this.f249.isFocused();
      }

      this.countSize = 2.0F;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.f249.mouseClicked(var1, var2, var3);
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
