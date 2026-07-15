package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class C137 extends C441 {
   private int f773 = 0;
   public final C72 module;
   public C148 settingAnimation;
   public C148 hoverDescriptionAnimation;
   public C72 binding;
   public float rectOffset = 0.0F;
   public boolean rightClicked = false;
   public boolean drawSettingThing = false;
   private C148 f774;
   private C148 f775;

   public C137(C72 var1) {
      this.module = var1;
   }

   @Override
   public void initGui() {
      this.hoverDescriptionAnimation = new C324(250, 1.0);
      this.hoverDescriptionAnimation.setDirection(C155.BACKWARDS);
      this.settingAnimation = new C324(400, 1.0);
      this.settingAnimation.setDirection(C155.BACKWARDS);
      this.f774 = new C324(250, 1.0);
      this.f774.setDirection(C155.BACKWARDS);
      this.f775 = new C279(550, 1.0, 3.8F, 2.0F, false);
      this.f775.setDirection(C155.BACKWARDS);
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
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      C438.drawRound(this.x + 0.5F, this.y + 0.5F, this.rectWidth - 1.0F, 34.0F, 5.0F, new Color(47, 49, 54));
      if (this.f774 == null) {
         System.out.println("CRAZXy " + this.module.getName());
      }

      this.f774.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      this.f775.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      this.f775.setDuration(this.module.isEnabled() ? 550 : 250);
      C296 var10000 = C359.INSTANCE.getModuleCollection().getModule(C296.class);
      C179 var6 = C296.getClientColors();
      C438.drawRound(this.x + 0.5F, this.y + 0.5F, 34.0F, 34.0F, 5.0F, new Color(68, 71, 78));
      C333.drawGoodCircle(this.x + 17.5F, this.y + 17.5F, 5.0F, new Color(47, 49, 54).getRGB());
      float var7 = this.f774.getOutput().floatValue();
      GL11.glPushMatrix();
      GL11.glTranslatef(this.x + 17.0F, this.y + 17.0F, 0.0F);
      GL11.glScaled(var7, var7, 0.0);
      GL11.glTranslatef(-(this.x + 17.0F), -(this.y + 17.0F), 0.0F);
      GL11.glEnable(3042);
      C438.drawGradientCornerLR(
         this.x + 0.5F, this.y + 0.5F, 34.0F, 34.0F, 5.0F, C132.applyOpacity((Color)var6.getFirst(), var7), C132.applyOpacity((Color)var6.getSecond(), var7)
      );
      GL11.glPopMatrix();
      float var10 = this.x + (18.0F - C150.iconFont35.getStringWidth("o") / 2.0F);
      float var11 = (float)(this.y + 18.5 - C150.iconFont35.getHeight() / 2.0F);
      GL11.glPushMatrix();
      GL11.glTranslatef(var10 + 9.0F, var11 + 9.0F, 0.0F);
      GL11.glScaled(Math.max(0.0F, this.f775.getOutput().floatValue()), Math.max(0.0F, this.f775.getOutput().floatValue()), 0.0);
      GL11.glTranslatef(-(var10 + 9.0F), -(var11 + 9.0F), 0.0F);
      C150.iconFont35.drawSmoothString("o", var10, var11, C132.applyOpacity(-1, this.f775.getOutput().floatValue()));
      GL11.glPopMatrix();
      boolean var12 = C424.isHovering(this.x, this.y, this.rectWidth, 35.0F, var1, var2);
      this.hoverDescriptionAnimation.setDirection(var12 ? C155.FORWARDS : C155.BACKWARDS);
      this.hoverDescriptionAnimation.setDuration(var12 ? 300 : 400);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      float var13 = this.x + 55.0F + tenacityFont24.getStringWidth(this.module.getName());
      float var14 = this.y + 17.5F - tenacityFont18.getHeight() / 2.0F;
      if (this.module.getCategory().equals(C16.SCRIPTS)) {
         var14 -= 6.0F;
      }

      if (this.binding == this.module || this.hoverDescriptionAnimation.isDone() && !this.hoverDescriptionAnimation.finished(C155.FORWARDS)) {
         if (this.binding == this.module) {
            tenacityFont18.drawString(
               "Currently bound to " + Keyboard.getKeyName(this.module.getKeybind().getCode()), var13, var14, new Color(128, 134, 141).getRGB()
            );
         }
      } else {
         float var15 = this.hoverDescriptionAnimation.getOutput().floatValue();
         float var16 = 305.0F - (55.0F + tenacityFont24.getStringWidth(this.module.getName()) + 15.0F);
         tenacityFont18.drawWrappedText(this.module.getDescription(), var13, var14, new Color(128, 134, 141, (int)(255.0F * var15)).getRGB(), var16, 3.0F);
      }

      if (this.module.getCategory().equals(C16.SCRIPTS)) {
         tenacityFont24.drawString(this.module.getName(), this.x + 42.0F, this.y + (17.5F - tenacityFont24.getHeight() / 2.0F) - 6.0F, -1);
         tenacityFont18.drawString(
            this.module.getAuthor(), this.x + 42.0F, this.y + (17.5F - tenacityFont24.getHeight() / 2.0F) + 9.0F, new Color(255, 65, 65).getRGB()
         );
      } else {
         tenacityFont24.drawString(this.module.getName(), this.x + 42.0F, this.y + 17.5F - tenacityFont24.getHeight() / 2.0F, -1);
      }

      this.settingAnimation.setDirection(this.drawSettingThing ? C155.FORWARDS : C155.BACKWARDS);
      int var17 = C132.interpolateColorsBackAndForth(40, 1, (Color)var6.getFirst(), (Color)var6.getSecond(), false).getRGB();
      C438.drawRound(
         this.x + this.rectWidth - 14.5F,
         this.y + 0.5F,
         14.0F,
         34.0F,
         5.0F,
         C132.interpolateColorC(new Color(47, 49, 54), new Color(var17), this.settingAnimation.getOutput().floatValue())
      );
      C333.drawGoodCircle(this.x + this.rectWidth - 7.5, this.y + 7.5, 2.5F, -1);
      C333.drawGoodCircle(this.x + this.rectWidth - 7.5, this.y + 17.5, 2.5F, -1);
      C333.drawGoodCircle(this.x + this.rectWidth - 7.5, this.y + 27.5, 2.5F, -1);
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      if (C424.isHovering(this.x, this.y, this.rectWidth, 35.0F, var1, var2) && this.y > this.bigRecty + this.rectOffset && this.y < this.bigRecty + 255.0F) {
         if (var3 == 0) {
            this.module.toggleSilent();
         }

         if (var3 == 2) {
            this.binding = this.module;
         }

         this.rightClicked = var3 == 1;
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.binding = null;
      }
   }

   public int getSearchScore() {
      return this.f773;
   }

   public void setSearchScore(int var1) {
      this.f773 = var1;
   }
}
