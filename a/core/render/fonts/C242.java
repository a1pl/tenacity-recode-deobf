package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.gui.Gui;

public class C242 implements C387 {
   private final C134 f1403;
   private final String f1404;
   private final String f1405;
   private final float f1406;
   private final C311 f1407;
   private final C148 f1408;

   public C242(C134 var1, String var2, String var3) {
      this(var1, var2, var3, C432.getToggleTime());
   }

   public C242(C134 var1, String var2, String var3, float var4) {
      this.f1404 = var2;
      this.f1405 = var3;
      this.f1406 = (float)((long)(var4 * 1000.0F));
      this.f1407 = new C311();
      this.f1403 = var1;
      this.f1408 = new C324(250, 1.0);
   }

   public void drawDefault(float var1, float var2, float var3, float var4, float var5, boolean var6) {
      Color var7 = C132.applyOpacity(C132.interpolateColorC(Color.BLACK, this.getNotificationType().getColor(), 0.65F), 0.7F * var5);
      C438.drawRound(var1, var2, var3, var4, 4.0F, var7);
      Color var8 = C132.applyOpacity(this.getNotificationType().getColor(), var5);
      Color var9 = C132.applyOpacity(Color.WHITE, var5);
      this.getNotificationType().getIcon();
      C150.iconFont35.drawString(this.getNotificationType().getIcon(), var1 + 5.0F, var2 + C150.iconFont35.getMiddleOfBox(var4) + 1.0F, var8);
      if (var6) {
         tenacityBoldFont22.drawString(
            this.getTitle(),
            var1 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()),
            var2 + tenacityBoldFont22.getMiddleOfBox(var4),
            var9
         );
      } else {
         tenacityBoldFont22.drawString(this.getTitle(), var1 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()), var2 + 4.0F, var9);
         tenacityFont18.drawString(
            this.getDescription(),
            var1 + 10.0F + C150.iconFont35.getStringWidth(this.getNotificationType().getIcon()),
            var2 + 7.0F + tenacityBoldFont22.getHeight(),
            var9
         );
      }
   }

   public void blurDefault(float var1, float var2, float var3, float var4, float var5, boolean var6) {
      Color var7 = C132.applyOpacity(C132.interpolateColorC(Color.BLACK, this.getNotificationType().getColor(), var6 ? 0.65F : 0.0F), var5);
      C438.drawRound(var1, var2, var3, var4, 4.0F, var7);
   }

   public void drawExhi(float var1, float var2, float var3, float var4) {
      boolean var5 = C359.INSTANCE.getModuleCollection().getModule(C215.class).isEnabled();
      Gui.drawRect2(var1, var2, var3, var4, new Color(0.1F, 0.1F, 0.1F, var5 ? 0.4F : 0.75F).getRGB());
      float var6 = Math.min((float)this.f1407.getTime() / this.getTime(), 1.0F);
      Gui.drawRect2(var1 + var3 * var6, var2 + var4 - 1.0F, var3 - var3 * var6, 1.0, this.getNotificationType().getColor().getRGB());
      C150.iconFont40
         .drawString(
            this.getNotificationType().getIcon(), var1 + 3.0F, var2 + C150.iconFont40.getMiddleOfBox(var4) + 1.0F, this.getNotificationType().getColor()
         );
      C213 var7 = tahomaFont.size(18);
      var7.drawString(this.getTitle(), var1 + 7.0F + C150.iconFont40.getStringWidth(this.getNotificationType().getIcon()), var2 + 4.0F, Color.WHITE);
      tahomaFont.size(14)
         .drawString(
            this.getDescription(),
            var1 + 7.0F + C150.iconFont40.getStringWidth(this.getNotificationType().getIcon()),
            var2 + 8.5F + var7.getHeight(),
            Color.WHITE
         );
   }

   public void blurExhi(float var1, float var2, float var3, float var4) {
      Gui.drawRect2(var1, var2, var3, var4, Color.BLACK.getRGB());
      C333.resetColor();
   }

   public void drawSuicideX(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 * var5 <= 6.0F ? 0.0F : var4 * var5;
      float var7 = var2 + var4 - var6;
      String var8 = this.getTitle() + (!this.getTitle().endsWith(".") && !this.getTitle().endsWith("/") ? ". " : " ") + this.getDescription();
      tenacityBoldFont22.drawCenteredString(
         var8, var1 + var3 / 2.0F, var7 + tenacityBoldFont22.getMiddleOfBox(var6), C132.applyOpacity(Color.WHITE, var5 - 0.5F)
      );
   }

   public void blurSuicideX(float var1, float var2, float var3, float var4, float var5) {
      float var6 = var4 * var5 <= 6.0F ? 0.0F : var4 * var5;
      float var7 = var2 + var4 - var6;
      C438.drawRound(var1, var7, var3, var6, 4.0F, Color.BLACK);
   }

   public C134 getNotificationType() {
      return this.f1403;
   }

   public String getTitle() {
      return this.f1404;
   }

   public String getDescription() {
      return this.f1405;
   }

   public float getTime() {
      return this.f1406;
   }

   public C311 getTimerUtil() {
      return this.f1407;
   }

   public C148 getAnimation() {
      return this.f1408;
   }
}
