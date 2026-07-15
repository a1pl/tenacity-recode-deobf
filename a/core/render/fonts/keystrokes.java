package a.core.render.fonts;

import java.awt.Color;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;

public class C151 extends C72 {
   private final C60 f848 = new C60("Offset", 3.0, 10.0, 2.5, 0.5);
   private final C60 f849 = new C60("Size", 25.0, 35.0, 15.0, 1.0);
   private static final C60 f850 = new C60("Opacity", 0.5, 1.0, 0.0, 0.05);
   private static final C60 f851 = new C60("Radius", 3.0, 17.5, 1.0, 0.5);
   private final C336 f852 = C359.INSTANCE.createDrag(this, "keystrokes", 10.0F, 300.0F);
   private C151.Button f853;
   private C151.Button f854;
   private C151.Button f855;
   private C151.Button f856;
   private C151.Button f857;

   public C151() {
      super("Keystrokes", C16.RENDER, "Shows keystrokes");
      this.addSettings(this.f849, this.f848, f850, f851);
   }

   @Override
   public void onShaderEvent(C212 var1) {
      if (this.f853 != null) {
         float var2 = this.f848.getValue().floatValue();
         float var3 = this.f852.getX();
         float var4 = this.f852.getY();
         float var5 = this.f852.getWidth();
         this.f852.getHeight();
         float var7 = this.f849.getValue().floatValue();
         float var8 = var7 + var2;
         this.f853.renderForEffects(var3 + var5 / 2.0F - var7 / 2.0F, var4, var7, var1);
         this.f854.renderForEffects(var3, var4 + var8, var7, var1);
         this.f855.renderForEffects(var3 + var8, var4 + var8, var7, var1);
         this.f856.renderForEffects(var3 + var8 * 2.0F, var4 + var8, var7, var1);
         this.f857.renderForEffects(var3, var4 + var8 * 2.0F, var5, var7, var1);
      }
   }

   @Override
   public void onRender2DEvent(C435 var1) {
      float var2 = this.f848.getValue().floatValue();
      this.f852.setHeight((float)((this.f849.getValue() + var2) * 3.0) - var2);
      this.f852.setWidth((float)((this.f849.getValue() + var2) * 3.0) - var2);
      if (this.f853 == null) {
         this.f853 = new C151.Button(mc.gameSettings.keyBindForward);
         this.f854 = new C151.Button(mc.gameSettings.keyBindLeft);
         this.f855 = new C151.Button(mc.gameSettings.keyBindBack);
         this.f856 = new C151.Button(mc.gameSettings.keyBindRight);
         this.f857 = new C151.Button(mc.gameSettings.keyBindJump);
      }

      float var3 = this.f852.getX();
      float var4 = this.f852.getY();
      float var5 = this.f852.getWidth();
      this.f852.getHeight();
      float var7 = this.f849.getValue().floatValue();
      if (C296.customFont.isEnabled()) {
         C151.Button.f978 = tenacityFont22;
      } else {
         C151.Button.f978 = mc.fontRendererObj;
      }

      float var8 = var7 + var2;
      this.f853.render(var3 + var5 / 2.0F - var7 / 2.0F, var4, var7);
      this.f854.render(var3, var4 + var8, var7);
      this.f855.render(var3 + var8, var4 + var8, var7);
      this.f856.render(var3 + var8 * 2.0F, var4 + var8, var7);
      this.f857.render(var3, var4 + var8 * 2.0F, var5, var7);
   }

   public static class Button {
      private static C407 f978;
      private final KeyBinding f979;
      private final C148 f980 = new C324(125, 1.0);

      public Button(KeyBinding var1) {
         this.f979 = var1;
      }

      public void renderForEffects(float var1, float var2, float var3, C212 var4) {
         this.renderForEffects(var1, var2, var3, var3, var4);
      }

      public void renderForEffects(float var1, float var2, float var3, float var4, C212 var5) {
         Color var6 = Color.BLACK;
         if (var5.getBloomOptions().getSetting("Keystrokes").isEnabled()) {
            var6 = C132.interpolateColorC(Color.BLACK, Color.WHITE, this.f980.getOutput().floatValue());
         }

         C438.drawRound(var1, var2, var3, var4, C151.f851.getValue().floatValue(), var6);
      }

      public void render(float var1, float var2, float var3) {
         this.render(var1, var2, var3, var3);
      }

      public void render(float var1, float var2, float var3, float var4) {
         Color var5 = C132.applyOpacity(Color.BLACK, C151.f850.getValue().floatValue());
         this.f980.setDirection(this.f979.isKeyDown() ? C155.FORWARDS : C155.BACKWARDS);
         C438.drawRound(var1, var2, var3, var4, C151.f851.getValue().floatValue(), var5);
         float var6 = f978 instanceof C213 ? 0.0F : 0.5F;
         int var7 = f978 instanceof C213 ? 0 : 1;
         f978.drawCenteredString(
            Keyboard.getKeyName(this.f979.getKeyCode()), var1 + var3 / 2.0F + var6, var2 + var4 / 2.0F - f978.getHeight() / 2.0F + var7, Color.WHITE
         );
         if (!this.f980.finished(C155.BACKWARDS)) {
            float var8 = this.f980.getOutput().floatValue();
            Color var9 = C132.applyOpacity(Color.WHITE, 0.5F * var8);
            C333.scaleStart(var1 + var3 / 2.0F, var2 + var4 / 2.0F, var8);
            float var10 = var4 / 2.0F - C151.f851.getValue().floatValue();
            C438.drawRound(var1, var2, var3, var4, var4 / 2.0F - var10 * var8, var9);
            C333.scaleEnd();
         }
      }
   }
}
