package a.core.render.fonts;

import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;

public class C386 extends C72 {
   private final C60 f2342 = new C60("Time on Screen", 2.0, 10.0, 1.0, 0.5);
   public static final C52 mode = new C52("Mode", "Default", "Default", "SuicideX", "Exhibition");
   public static final C295 onlyTitle = new C295("Only Title", false);
   public static final C295 toggleNotifications = new C295("Show Toggle", true);

   public C386() {
      super("Notifications", C16.RENDER, "Allows you to customize the client notifications");
      onlyTitle.addParent(mode, var0 -> var0.is("Default"));
      this.addSettings(this.f2342, mode, onlyTitle, toggleNotifications);
      if (!this.enabled) {
         this.toggleSilent();
      }
   }

   public void render() {
      float var1 = 0.0F;
      byte var2 = 0;
      byte var4 = 0;
      ScaledResolution var5 = new ScaledResolution(mc);
      C432.setToggleTime(this.f2342.getValue().floatValue());

      for (C242 var7 : C432.getNotifications()) {
         C148 var8 = var7.getAnimation();
         var8.setDirection(var7.getTimerUtil().hasTimeElapsed((long)var7.getTime()) ? C155.BACKWARDS : C155.FORWARDS);
         if (var8.finished(C155.BACKWARDS)) {
            C432.getNotifications().remove(var7);
         } else {
            String var11 = mode.getMode();
            switch (var11) {
               case "Default":
                  var8.setDuration(250);
                  var4 = 8;
                  int var15;
                  if (onlyTitle.isEnabled()) {
                     var2 = 19;
                     var15 = (int)tenacityBoldFont22.getStringWidth(var7.getTitle()) + 35;
                  } else {
                     var2 = 28;
                     var15 = (int)Math.max(tenacityBoldFont22.getStringWidth(var7.getTitle()), tenacityFont18.getStringWidth(var7.getDescription())) + 35;
                  }

                  float var17 = var5.getScaledWidth() - (var15 + 5) * var8.getOutput().floatValue();
                  float var19 = var5.getScaledHeight() - (var1 + 18.0F + C296.offsetValue + var2 + 15.0F * GuiChat.openingAnimation.getOutput().floatValue());
                  var7.drawDefault(var17, var19, var15, var2, var8.getOutput().floatValue(), onlyTitle.isEnabled());
                  break;
               case "SuicideX":
                  var8.setDuration(200);
                  var4 = 3;
                  var2 = 16;
                  String var13 = var7.getTitle() + (!var7.getTitle().endsWith(".") && !var7.getTitle().endsWith("/") ? ". " : " ") + var7.getDescription();
                  int var14 = (int)tenacityBoldFont22.getStringWidth(var13) + 5;
                  float var16 = var5.getScaledWidth() - (var14 + 5);
                  float var18 = var5.getScaledHeight() - (var1 + 18.0F + C296.offsetValue + 16.0F + 15.0F * GuiChat.openingAnimation.getOutput().floatValue());
                  var7.drawSuicideX(var16, var18, var14, 16.0F, var8.getOutput().floatValue());
                  break;
               case "Exhibition":
                  var8.setDuration(125);
                  var4 = 3;
                  var2 = 25;
                  int var3 = (int)Math.max(tahomaFont.size(18).getStringWidth(var7.getTitle()), tahomaFont.size(14).getStringWidth(var7.getDescription())) + 30;
                  float var9 = var5.getScaledWidth() - (var5.getScaledWidth() / 2.0F + var3 / 2.0F) * var8.getOutput().floatValue();
                  float var10 = var5.getScaledHeight() / 2.0F - 12.5F + 40.0F + var1;
                  var7.drawExhi(var9, var10, var3, 25.0F);
            }

            var1 += (var2 + var4) * var8.getOutput().floatValue();
         }
      }
   }

   public void renderEffects(boolean var1) {
      float var2 = 0.0F;
      byte var3 = 0;
      byte var5 = 0;
      ScaledResolution var6 = new ScaledResolution(mc);

      for (C242 var8 : C432.getNotifications()) {
         C148 var9 = var8.getAnimation();
         var9.setDirection(var8.getTimerUtil().hasTimeElapsed((long)var8.getTime()) ? C155.BACKWARDS : C155.FORWARDS);
         if (var9.finished(C155.BACKWARDS)) {
            C432.getNotifications().remove(var8);
         } else {
            String var12 = mode.getMode();
            switch (var12) {
               case "Default":
                  var5 = 8;
                  int var16;
                  if (onlyTitle.isEnabled()) {
                     var3 = 19;
                     var16 = (int)tenacityBoldFont22.getStringWidth(var8.getTitle()) + 35;
                  } else {
                     var3 = 28;
                     var16 = (int)Math.max(tenacityBoldFont22.getStringWidth(var8.getTitle()), tenacityFont18.getStringWidth(var8.getDescription())) + 35;
                  }

                  float var18 = var6.getScaledWidth() - (var16 + 5) * var9.getOutput().floatValue();
                  float var20 = var6.getScaledHeight() - (var2 + 18.0F + C296.offsetValue + var3 + 15.0F * GuiChat.openingAnimation.getOutput().floatValue());
                  var8.blurDefault(var18, var20, var16, var3, var9.getOutput().floatValue(), var1);
                  break;
               case "SuicideX":
                  var5 = 3;
                  var3 = 16;
                  String var14 = var8.getTitle() + (!var8.getTitle().endsWith(".") && !var8.getTitle().endsWith("/") ? ". " : " ") + var8.getDescription();
                  int var15 = (int)tenacityBoldFont22.getStringWidth(var14) + 5;
                  float var17 = var6.getScaledWidth() - (var15 + 5);
                  float var19 = var6.getScaledHeight() - (var2 + 18.0F + C296.offsetValue + 16.0F + 15.0F * GuiChat.openingAnimation.getOutput().floatValue());
                  var8.blurSuicideX(var17, var19, var15, 16.0F, var9.getOutput().floatValue());
                  break;
               case "Exhibition":
                  var5 = 3;
                  var3 = 25;
                  int var4 = (int)Math.max(tahomaFont.size(18).getStringWidth(var8.getTitle()), tahomaFont.size(14).getStringWidth(var8.getDescription())) + 30;
                  float var10 = var6.getScaledWidth() - (var6.getScaledWidth() / 2.0F + var4 / 2.0F) * var9.getOutput().floatValue();
                  float var11 = var6.getScaledHeight() / 2.0F - 12.5F + 40.0F + var2;
                  var8.blurExhi(var10, var11, var4, 25.0F);
            }

            var2 += (var3 + var5) * var9.getOutput().floatValue();
         }
      }
   }
}
