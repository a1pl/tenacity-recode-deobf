package a.core.render.fonts;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;

public class C227 implements C292 {
   public final C72 module;
   private int f1302;
   private final C148 f1303 = new C74(300, 1.0);
   private final C148 f1304 = new C15(400, 1.0, C155.BACKWARDS);
   private final C148 f1305 = new C324(200, 1.0, C155.BACKWARDS);
   private final C148 f1306 = new C324(250, 1.0).setDirection(C155.BACKWARDS);
   public final C24 tooltipObject = new C24();
   private final C311 f1307 = new C311();
   private boolean f1308;
   public float x;
   public float y;
   public float width;
   public float height;
   public float panelLimitY;
   public float alpha;
   private double f1309 = 1.0;
   private final List<C114> f1310;
   private double f1311;

   public C227(C72 var1) {
      this.module = var1;
      this.f1310 = new ArrayList<>();

      for (C41 var3 : var1.getSettingsList()) {
         if (var3 instanceof C369) {
            this.f1310.add(new C426((C369)var3));
         }

         if (var3 instanceof C295) {
            this.f1310.add(new C89((C295)var3));
         }

         if (var3 instanceof C52) {
            this.f1310.add(new C465((C52)var3));
         }

         if (var3 instanceof C60) {
            this.f1310.add(new C261((C60)var3));
         }

         if (var3 instanceof C214) {
            this.f1310.add(new C444((C214)var3));
         }

         if (var3 instanceof C466) {
            this.f1310.add(new C53((C466)var3));
         }

         if (var3 instanceof C96) {
            this.f1310.add(new C84((C96)var3));
         }
      }
   }

   @Override
   public void initGui() {
      this.f1306.setDirection(C155.BACKWARDS);
      this.f1303.setDirection(C155.BACKWARDS);
      if (this.f1310 != null) {
         this.f1310.forEach(C292::initGui);
      }
   }

   @Override
   public void keyTyped(char var1, int var2) {
      if (this.module.isExpanded()) {
         for (C114 var4 : this.f1310) {
            if (!var4.getSetting().cannotBeShown()) {
               var4.keyTyped(var1, var2);
            }
         }
      }
   }

   @Override
   public void drawScreen(int var1, int var2) {
      this.f1303.setDirection(this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
      this.f1306.setDirection(this.module.isExpanded() ? C155.FORWARDS : C155.BACKWARDS);
      boolean var3 = C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      this.f1304.setDirection(var3 ? C155.FORWARDS : C155.BACKWARDS);
      this.f1304.setDuration(var3 ? 250 : 400);
      boolean var4 = C424.isHovering(
         this.x + 5.0F,
         this.y + tenacityFont18.getMiddleOfBox(this.height),
         tenacityFont18.getStringWidth(this.module.getName()),
         tenacityFont18.getHeight(),
         var1,
         var2
      );
      this.tooltipObject.setTip(this.module.getDescription());
      this.tooltipObject.setHovering(var4);
      C429 var5 = C429.getCurrentTheme();
      C179 var6 = var5.getColors().apply((var1x, var2x) -> C179.of(C132.applyOpacity(var1x, this.alpha), C132.applyOpacity(var2x, this.alpha)));
      Color var7 = new Color(35, 37, 43, (int)(255.0F * this.alpha));
      Color var8 = C132.applyOpacity(Color.WHITE, this.alpha);
      Color var10 = C132.applyOpacity(var8, 0.5F + 0.4F * this.f1303.getOutput().floatValue());
      if (this.module.isEnabled() || !this.f1303.isDone()) {
         Color var11 = (Color)var6.getSecond();
         if (C224.gradient) {
            var11 = C132.interpolateColorC(C132.applyOpacity(Color.BLACK, 0.15F), C132.applyOpacity(Color.WHITE, 0.12F), this.f1304.getOutput().floatValue());
         }

         var7 = C132.interpolateColorC(var7, var11, this.f1303.getOutput().floatValue());
      }

      C333.resetColor();
      Gui.drawRect2(this.x, this.y, this.width, this.height, C132.interpolateColor(var7, C132.brighter(var7, 0.8F), this.f1304.getOutput().floatValue()));
      C333.resetColor();
      tenacityFont18.drawString(
         (this.module.isEnabled() ? "§l" : "") + this.module.getName(), this.x + 5.0F, this.y + tenacityFont18.getMiddleOfBox(this.height), var10
      );
      Color var19 = C132.tripleColor(32, this.alpha);
      float var12 = this.x + this.width - 12.0F;
      if (this.f1310.size() > 0) {
         float var13 = this.y + iconFont20.getMiddleOfBox(this.height) + 1.0F;
         C333.rotateStart(var12, var13, iconFont20.getStringWidth("z"), iconFont20.getHeight(), 180.0F * this.f1306.getOutput().floatValue());
         iconFont20.drawString("z", var12, var13, C132.applyOpacity(var8, 0.5F));
         C333.rotateEnd();
      }

      double var20 = this.f1311 * this.f1306.getOutput();
      this.f1311 = 0.0;
      if (this.module.isExpanded() || !this.f1306.isDone()) {
         Gui.drawRect2(this.x, this.y + this.height, this.width, (float)(var20 * 16.0), var19.getRGB());
         if (!this.f1306.isDone()) {
            C333.scissorStart(this.x, this.y + this.height, this.width, var20 * 16.0);
         }

         this.f1308 = false;

         for (C114 var17 : this.f1310) {
            if (!var17.getSetting().cannotBeShown()) {
               var17.panelLimitY = this.panelLimitY;
               var17.settingRectColor = var19;
               var17.textColor = var8;
               var17.clientColors = var6;
               var17.alpha = this.alpha;
               var17.x = this.x;
               var17.y = (float)(this.y + this.height + this.f1311 * 16.0);
               var17.width = this.width;
               var17.typing = this.f1308;
               if (var17 instanceof C465) {
                  C465 var18 = (C465)var17;
                  var18.realHeight = 16.0F * var18.normalCount;
               }

               if (var17 instanceof C444) {
                  C444 var21 = (C444)var17;
                  var21.realHeight = 16.0F * var21.normalCount;
               }

               if (var17 instanceof C84) {
                  C84 var22 = (C84)var17;
                  var22.realHeight = 16.0F;
               }

               var17.height = 16.0F * var17.countSize;
               var17.drawScreen(var1, var2);
               if (var17.typing) {
                  this.f1308 = true;
               }

               this.f1311 = this.f1311 + var17.countSize;
            }
         }

         if (!this.f1306.isDone() || GL11.glIsEnabled(3089)) {
            C333.scissorEnd();
         }
      }

      this.f1309 = var20;
   }

   @Override
   public void mouseClicked(int var1, int var2, int var3) {
      boolean var4 = this.isClickable(this.y, this.panelLimitY) && C424.isHovering(this.x, this.y, this.width, this.height, var1, var2);
      if (this.module.isExpanded() && this.f1306.finished(C155.FORWARDS)) {
         for (C114 var6 : this.f1310) {
            if (!var6.getSetting().cannotBeShown()) {
               var6.mouseClicked(var1, var2, var3);
            }
         }
      }

      if (var4) {
         switch (var3) {
            case 0:
               this.f1303.setDirection(!this.module.isEnabled() ? C155.FORWARDS : C155.BACKWARDS);
               this.module.toggleSilent();
               break;
            case 1:
               this.module.setExpanded(!this.module.isExpanded());
         }
      }
   }

   @Override
   public void mouseReleased(int var1, int var2, int var3) {
      if (this.module.isExpanded()) {
         for (C114 var5 : this.f1310) {
            if (!var5.getSetting().cannotBeShown()) {
               var5.mouseReleased(var1, var2, var3);
            }
         }
      }
   }

   public boolean isClickable(float var1, float var2) {
      return var1 > var2 && var1 < var2 + C72.allowedClickGuiHeight;
   }

   public int getSearchScore() {
      return this.f1302;
   }

   public void setSearchScore(int var1) {
      this.f1302 = var1;
   }

   public boolean isTyping() {
      return this.f1308;
   }

   public double getSettingSize() {
      return this.f1309;
   }
}
