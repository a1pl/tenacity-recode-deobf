package a.modules.impl.render;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;

public class C147 implements C292 {
   private int f838;
   public final C72 module;
   private final C148 f839 = new C324(150, 1.0);
   private final C105 f840;
   public float x;
   public float y;
   public float width;
   public float height;
   public float rectHeight;
   public float rectWidth;
   public C72 binding;
   public boolean typing;
   public final C24 tooltipObject = new C24();
   private final C311 f841 = new C311();

   public C147(C72 var1) {
      this.module = var1;
      this.f840 = new C105(var1);
   }

   @Override
   public void initGui() {
      this.f840.initGui();
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.binding != null) {
         if (var2 != 57 && var2 != 1 && var2 != 211) {
            this.binding.getKeybind().setCode(var2);
         } else {
            this.binding.getKeybind().setCode(0);
         }

         this.binding = null;
      } else {
         this.f840.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.typing = false;
      Gui.drawRect2(this.x, this.y, this.rectWidth, 20.0, new Color(39, 39, 39).getRGB());
      C296 var10000 = C359.INSTANCE.getModuleCollection().getModule(C296.class);
      C179 var4 = C296.getClientColors();
      Color var5 = (Color)var4.getFirst();
      if (this.binding != null && !this.typing) {
         this.typing = true;
      }

      tenacityBoldFont20.drawString(this.module.getName(), this.x + 5.0F, this.y + tenacityBoldFont20.getMiddleOfBox(20.0F), -1);
      C369 var6 = this.module.getKeybind();
      float var7 = tenacityFont14.getStringWidth(Keyboard.getKeyName(var6.getCode())) + 4.0F;
      boolean var8 = C424.isHovering(this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F, this.y + 6.0F, var7, 8.0F, var1, var2);
      boolean var9 = C424.isHovering(this.x, this.y, this.width, 20.0F, var1, var2);
      if (!var9) {
         this.f841.reset();
      }

      this.tooltipObject.setTip(this.module.getDescription());
      this.tooltipObject.setRound(false);
      this.tooltipObject.setHovering(this.f841.hasTimeElapsed(900L));
      Color var10 = new Color(64, 68, 75);
      Gui.drawRect2(
         this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F,
         this.y + 6.0F,
         tenacityFont14.getStringWidth(Keyboard.getKeyName(var6.getCode())) + 4.0F,
         8.0,
         var8 ? var10.brighter().getRGB() : var10.getRGB()
      );
      tenacityFont14.drawCenteredString(
         Keyboard.getKeyName(var6.getCode()), this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F + var7 / 2.0F, this.y + 8.0F, -1
      );
      Gui.drawRect2(this.x, this.y + 20.0F, this.rectWidth, this.rectHeight, new Color(35, 35, 35).getRGB());
      this.f839.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      float var11 = this.f839.getOutput().floatValue();
      C333.drawGoodCircle(this.x + this.rectWidth - 10.0F, this.y + 10.0F, 4.0F, C132.interpolateColor(new Color(64, 68, 75), var5, var11));
      GlStateManager.pushMatrix();
      GlStateManager.translate(3.5F, 2.0F, 0.0F);
      GlStateManager.scale(var11, var11, var11);
      GlStateManager.translate(-3.5F, -2.0F, 0.0F);
      C150.iconFont16
         .drawString("o", (this.x + this.rectWidth - 13.5F) / var11, (this.y + 8.0F) / var11, C132.interpolateColor(new Color(45, 45, 45), Color.WHITE, var11));
      GlStateManager.scale(1.0F, 1.0F, 1.0F);
      GlStateManager.popMatrix();
      this.f840.x = this.x;
      this.f840.y = this.y + 20.0F;
      this.f840.actualColor = var5;
      this.f840.rectWidth = this.rectWidth;
      this.f840.drawScreen(var1, var2);
      if (!this.typing) {
         this.typing = this.f840.typing;
      }

      this.rectHeight = this.f840.size > 0.0F ? this.f840.size : 0.0F;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      float var4 = tenacityFont14.getStringWidth(Keyboard.getKeyName(this.module.getKeybind().getCode())) + 4.0F;
      boolean var5 = C424.isHovering(this.x + tenacityFont20.getStringWidth(this.module.getName()) + 13.0F, this.y + 6.0F, var4, 8.0F, var1, var2);
      if (!var5 && C424.isHovering(this.x, this.y, this.rectWidth, 20.0F, var1, var2)) {
         if (var3 == 0) {
            this.module.toggleSilent();
         }
      } else if (var5) {
         this.binding = this.module;
         return;
      }

      this.f840.mouseClicked(var1, var2, var3);
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.f840.mouseReleased(var1, var2, var3);
   }

   public int getSearchScore() {
      return this.f838;
   }

   public void setSearchScore(int var1) {
      this.f838 = var1;
   }
}
