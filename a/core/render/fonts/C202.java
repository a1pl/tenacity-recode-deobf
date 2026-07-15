package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class C202 implements C292 {
   public final C72 module;
   private final C82 f1161;
   private final C148 f1162 = new C74(300, 1.0, C155.BACKWARDS);
   private final C148 f1163 = new C74(250, 1.0, C155.BACKWARDS);
   private final C148 f1164 = new C324(250, 1.0, C155.BACKWARDS);
   public C148 settingAnimation;
   public C148 openingAnimation;
   public float x;
   public float y;
   public float width;
   public float height;
   public float panelLimitY;
   public int alphaAnimation;
   private boolean f1165;
   private double f1166;

   public C202(C72 var1) {
      this.module = var1;
      this.f1161 = new C82(var1);
   }

   @Override
   public void initGui() {
      this.f1162.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      this.f1161.initGui();
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.module.isExpanded()) {
         this.f1161.keyTyped(var1, var2);
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      float var3 = this.alphaAnimation / 255.0F;
      Color var4 = new Color(43, 45, 50, this.alphaAnimation);
      Color var5 = new Color(255, 255, 255, this.alphaAnimation);
      C179 var6 = C296.getClientColors();
      Color var7 = C132.applyOpacity((Color)var6.getFirst(), var3);
      Color var8 = C132.applyOpacity((Color)var6.getSecond(), var3);
      boolean var9 = C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      this.f1164.setDirection(var9 ? C155.FORWARDS : C155.BACKWARDS);
      Gui.drawRect2(this.x, this.y, this.width, this.height, C132.interpolateColor(var4, C132.brighter(var4, 0.8F), this.f1164.getOutput().floatValue()));
      C475.drawGradientLR(this.x, this.y, this.width, this.height, this.f1162.getOutput().floatValue() * var3, var7, var8);
      tenacityFont20.drawString(this.module.getName(), this.x + 5.0F, this.y + tenacityFont20.getMiddleOfBox(this.height), var5.getRGB());
      if (Keyboard.isKeyDown(15) && this.module.getKeybind().getCode() != 0) {
         String var10 = Keyboard.getKeyName(this.module.getKeybind().getCode());
         tenacityFont20.drawString(
            var10, this.x + this.width - tenacityFont20.getStringWidth(var10) - 5.0F, this.y + tenacityFont20.getMiddleOfBox(this.height), var5.getRGB()
         );
      } else {
         this.f1163.setDirection(this.module.isExpanded() ? C155.FORWARDS : C155.BACKWARDS);
         C333.resetColor();
         C333.drawClickGuiArrow(this.x + this.width - 11.0F, this.y + this.height / 2.0F - 2.0F, 6.0F, this.f1163, var5.getRGB());
      }

      Color var14 = new Color(32, 32, 32, this.alphaAnimation);
      double var11 = this.f1161.settingSize * this.settingAnimation.getOutput();
      if (this.module.isExpanded() || !this.settingAnimation.isDone()) {
         Gui.drawRect2(this.x, this.y + this.height, this.width, (float)(var11 * this.height), var14.getRGB());
         float var13 = (float)(0.85 * this.f1162.getOutput()) * var3;
         C475.drawGradientLR(this.x, this.y + this.height, this.width, (float)(var11 * this.height), var13, var7, var8);
         this.f1161.x = this.x;
         this.f1161.y = this.y + this.height;
         this.f1161.width = this.width;
         this.f1161.rectHeight = this.height;
         this.f1161.panelLimitY = this.panelLimitY;
         this.f1161.alphaAnimation = this.alphaAnimation;
         this.f1161.settingHeightScissor = this.settingAnimation;
         if (!this.settingAnimation.isDone()) {
            GL11.glEnable(3089);
            C333.scissorStart(this.x, this.y + this.height, this.width, var11 * this.height);
            this.f1161.drawScreen(var1, var2);
            this.m1013(this.x, this.y, var11);
            C333.scissorEnd();
         } else {
            this.f1161.drawScreen(var1, var2);
            this.m1013(this.x, this.y, var11);
         }

         this.f1165 = this.f1161.isTyping();
      }

      this.f1166 = var11;
   }

   private void m1013(float var1, float var2, double var3) {
      Gui.drawGradientRect2(var1, var2 + this.height, this.width, 6.0, new Color(0, 0, 0, 60).getRGB(), new Color(0, 0, 0, 0).getRGB());
      Gui.drawGradientRect2(var1, var2 + 11.0F + (float)(var3 * this.height), this.width, 6.0, new Color(0, 0, 0, 0).getRGB(), new Color(0, 0, 0, 60).getRGB());
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = this.isClickable(this.y, this.panelLimitY) && C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      if (var4) {
         switch (var3) {
            case 0:
               this.f1162.setDirection(!this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
               this.module.toggleSilent();
               break;
            case 1:
               this.module.setExpanded(!this.module.isExpanded());
         }
      }

      if (this.module.isExpanded()) {
         this.f1161.mouseClicked(var1, var2, var3);
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      if (this.module.isExpanded()) {
         this.f1161.mouseReleased(var1, var2, var3);
      }
   }

   public double getSettingSize() {
      return this.f1166;
   }

   public boolean isClickable(float var1, float var2) {
      return var1 > var2 && var1 < var2 + C72.allowedClickGuiHeight + 17.0F;
   }

   public boolean isTyping() {
      return this.f1165;
   }
}
