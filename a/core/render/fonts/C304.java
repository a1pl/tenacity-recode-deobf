package a.core.render.fonts;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class C304 extends C450 {
   public List<C137> modules;
   public C148 expandAnim;
   public C148 expandAnim2;
   C431 settingScroll = new C431();
   private HashMap<C72, C277> f1787;
   private HashMap<C16, C431> f1788;
   private boolean f1789 = false;
   public C16 currentCategory;
   private boolean f1790 = false;
   private C137 f1791;

   @Override
   public void initGui() {
      this.expandAnim2 = new C324(300, 1.0, C155.FORWARDS);
      this.expandAnim2.setDirection(C155.BACKWARDS);
      if (this.f1788 == null) {
         this.f1788 = new HashMap<>();

         for (C16 var4 : C16.values()) {
            this.f1788.put(var4, new C431());
         }

         this.f1788.put(null, new C431());
      }

      this.refreshSettingMap();
   }

   public void refreshSettingMap() {
      if (this.f1787 != null && !C342.reloadModules) {
         this.f1787.forEach((var0, var1) -> var1.initGui());
      } else {
         this.f1787 = new HashMap<>();

         for (C72 var2 : C359.INSTANCE.getModuleCollection().getModules()) {
            C277 var3 = new C277(var2);
            var3.initGui();
            this.f1787.put(var2, var3);
         }
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      this.modules.forEach(var2x -> var2x.keyTyped(var1, var2));
      if (this.f1791 != null) {
         this.f1787.get(this.f1791.module).keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f1790 = false;
      if (C342.reloadModules) {
         this.initGui();
         C342.reloadModules = false;
      } else {
         this.expandAnim2.setDirection(this.f1789 ? C155.FORWARDS : C155.BACKWARDS);
         byte var3 = 0;
         C431 var4 = this.f1788.get(this.currentCategory);
         if ((!C424.isHovering(this.x + (250.0F + 55.0F * this.expandAnim.getOutput().floatValue()), this.y, 135.0F, 250.0F, var1, var2) || this.f1791 == null)
            && !C359.INSTANCE.getSideGui().isFocused()) {
            var4.onScroll(25);
         }

         double var5 = C42.roundToHalf(var4.getScroll());
         tenacityFont18.drawCenteredString(
            "Click your scroll wheel while hovering a module to change a keybind",
            this.x + 152.5F,
            (float)(this.y - 15.0F + var5),
            new Color(128, 134, 141, 150)
         );
         var4.setMaxScroll(Math.max(0, (this.modules.size() - 4) * 50));

         for (C137 var8 : this.modules) {
            var8.rectWidth = 305.0F;
            var8.x = this.x;
            var8.y = (float)(this.y + var3 + var5);
            var8.bigRecty = this.bigRecty;
            if (!this.f1790) {
               this.f1790 = var8.binding != null;
            }

            var8.drawSettingThing = this.f1791 == var8;
            var8.drawScreen(var1, var2);
            var3 += 50;
            if (var8.rightClicked) {
               if (this.f1791 == var8) {
                  this.f1789 = false;
                  this.f1791 = null;
                  var8.rightClicked = false;
               } else {
                  this.f1789 = true;
                  this.settingScroll = new C431();
                  this.f1791 = var8;
                  var8.rightClicked = false;
               }
            }
         }

         if (this.f1791 != null) {
            if (C424.isHovering(this.x + 305.0F, this.y, 135.0F, 250.0F, var1, var2)) {
               this.settingScroll.onScroll(25);
            }

            float var9 = this.x + 5.0F + 305.0F;
            C438.drawRound(var9, this.y - 20.0F, 130.0F, 255.0F, 8.0F, new Color(47, 49, 54));
            C333.setAlphaLimit(0.0F);
            Gui.drawGradientRect2(var9 - 0.5F, this.y, 130.5, 8.0, new Color(0, 0, 0, 70).getRGB(), new Color(0, 0, 0, 0).getRGB());
            tenacityBoldFont22.drawCenteredString(this.f1791.module.getName(), var9 + 62.5F, this.y - 15.0F, -1);
            GL11.glEnable(3089);
            C333.scissor(var9, this.y + 0.5F, 135.0, 255.0);
            C277 var10 = this.f1787.get(this.f1791.module);
            this.settingScroll.setMaxScroll(Math.max(0.0F, var10.maxScroll - 100.0F));
            var10.x = this.x + 305.0F;
            var10.y = (float)(this.y - 20.0F + C42.roundToHalf(this.settingScroll.getScroll()));
            var10.drawScreen(var1, var2);
            if (!this.f1790) {
               this.f1790 = var10.typing;
            }

            GL11.glDisable(3089);
         }

         C451.modernClickGui.adjustWidth(125.0F * this.expandAnim2.getOutput().floatValue());
      }
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      this.modules.forEach(var3x -> var3x.mouseClicked(var1, var2, var3));
      if (this.f1791 != null) {
         this.f1787.get(this.f1791.module).mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      this.modules.forEach(var3x -> var3x.mouseReleased(var1, var2, var3));
      if (this.f1791 != null) {
         this.f1787.get(this.f1791.module).mouseReleased(var1, var2, var3);
      }
   }

   public boolean isTyping() {
      return this.f1790;
   }
}
