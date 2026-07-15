package a.modules.impl.render;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;

public class C260 implements C292 {
   private C148 f1521;
   private final String f1522;
   public final String name;
   public float x;
   public float y;
   public float iconAdjustY;
   public Color color;
   public float width;
   public float height;
   public Runnable clickAction;

   public C260(String var1, String var2) {
      this.f1522 = var1;
      this.name = var2;
   }

   public C260(String var1) {
      this.f1522 = null;
      this.name = var1;
   }

   @Override
   public void initGui() {
      this.f1521 = new C324(250, 1.0);
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f1521.setDirection(C424.isHovering(this.x, this.y, this.width, this.height, var1, var2) ? C155.FORWARDS : C155.BACKWARDS);
      C438.drawRound(this.x - 69.0F, this.y, this.width + 69.0F, this.height, 6.0F, C132.applyOpacity(Color.BLACK, 0.2F));
      C438.drawRound(this.x - 10.0F, this.y, (this.width + 10.0F) * this.f1521.getOutput().floatValue(), this.height, 6.0F, C132.applyOpacity(this.color, 0.5F));
      Gui.drawRect2(this.x, this.y, 3.0, this.height, C132.applyOpacity(this.color, this.f1521.getOutput().floatValue()).getRGB());
      float var3 = this.y + tenacityBoldFont40.getMiddleOfBox(this.height);
      tenacityBoldFont40.drawString(this.name, this.x + 60.0F, this.y + tenacityBoldFont40.getMiddleOfBox(this.height), -1);
      if (this.f1522 != null) {
         C150.iconFont40.drawString(this.f1522, this.x + 20.0F, var3 + this.iconAdjustY, -1);
      } else {
         C258.startBlend();
         mc.getTextureManager().bindTexture(new ResourceLocation("Tenacity/MainMenu/discord.png"));
         Gui.drawModalRectWithCustomSizedTexture(this.x + 20.0F, var3 + this.iconAdjustY, 0.0F, 0.0F, 19.0F, 13.5F, 19.0F, 13.5F);
         C258.endBlend();
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (var3 == 0 && C424.isHovering(this.x, this.y, this.width, this.height, var1, var2)) {
         this.clickAction.run();
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
   }
}
