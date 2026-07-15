package a.core.render.colors;

import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;

public class C215 extends C72 {
   public final C295 blur = new C295("Blur", true);
   private final C60 f1223 = new C60("Blur Iterations", 2.0, 8.0, 1.0, 1.0);
   private final C60 f1224 = new C60("Blur Offset", 3.0, 10.0, 1.0, 1.0);
   private final C295 f1225 = new C295("Bloom", true);
   public static C214 glowOptions = new C214(
      "Glow Options",
      new C295("Arraylist", true),
      new C295("ClickGui", false),
      new C295("Watermark", true),
      new C295("Statistics", true),
      new C295("Radar", true),
      new C295("TargetHud", true),
      new C295("Spotify", true),
      new C295("Notifications", false),
      new C295("Keystrokes", false)
   );
   private final C60 f1226 = new C60("Bloom Iterations", 3.0, 8.0, 1.0, 1.0);
   private final C60 f1227 = new C60("Bloom Offset", 1.0, 10.0, 1.0, 1.0);
   private String f1228;
   private Framebuffer f1229 = new Framebuffer(1, 1, false);

   public C215() {
      super("PostProcessing", C16.RENDER, "blurs shit");
      this.f1226.addParent(this.f1225, C381.BOOLEAN_CONDITION);
      this.f1227.addParent(this.f1225, C381.BOOLEAN_CONDITION);
      glowOptions.addParent(this.f1225, C381.BOOLEAN_CONDITION);
      this.addSettings(this.blur, this.f1223, this.f1224, this.f1225, glowOptions, this.f1226, this.f1227);
   }

   public void stuffToBlur(boolean var1) {
      ScaledResolution var2 = new ScaledResolution(mc);
      if (mc.currentScreen instanceof GuiChat) {
         Gui.drawRect2(
            2.0, var2.getScaledHeight() - 14.0F * GuiChat.openingAnimation.getOutput().floatValue(), var2.getScaledWidth() - 4, 12.0, Color.BLACK.getRGB()
         );
      }

      if (mc.currentScreen == C451.dropdownClickGui) {
         C451.dropdownClickGui.renderEffects();
      }

      if (mc.currentScreen == C451.dropdownClickGui || mc.currentScreen == C451.modernClickGui || mc.currentScreen == C451.compactClickgui) {
         C359.INSTANCE.getSideGui().drawForEffects(var1);
         C359.INSTANCE.getSearchBar().drawEffects();
      }

      C333.resetColor();
      mc.ingameGUI.getChatGUI().renderChatBox();
      C333.resetColor();
      mc.ingameGUI.renderScoreboardBlur(var2);
      C333.resetColor();
      C386 var3 = C359.INSTANCE.getModuleCollection().getModule(C386.class);
      if (var3.isEnabled()) {
         var3.renderEffects(glowOptions.getSetting("Notifications").isEnabled());
      }

      if (var1 && mc.currentScreen instanceof C6) {
         C451.modernClickGui.drawBigRect();
      }
   }

   public void blurScreen() {
      if (this.enabled) {
         if (this.blur.isEnabled()) {
            this.f1229 = C333.createFrameBuffer(this.f1229);
            this.f1229.framebufferClear();
            this.f1229.bindFramebuffer(false);
            C359.INSTANCE.getEventProtocol().handleEvent(new C212(false, glowOptions));
            this.stuffToBlur(false);
            this.f1229.unbindFramebuffer();
            C191.renderBlur(this.f1229.framebufferTexture, this.f1223.getValue().intValue(), this.f1224.getValue().intValue());
         }

         if (this.f1225.isEnabled()) {
            this.f1229 = C333.createFrameBuffer(this.f1229);
            this.f1229.framebufferClear();
            this.f1229.bindFramebuffer(false);
            C359.INSTANCE.getEventProtocol().handleEvent(new C212(true, glowOptions));
            this.stuffToBlur(true);
            this.f1229.unbindFramebuffer();
            C180.renderBlur(this.f1229.framebufferTexture, this.f1226.getValue().intValue(), this.f1227.getValue().intValue());
         }
      }
   }
}
