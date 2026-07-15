package a.core.render.shaders;

import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;

public class C217 extends C72 {
   public static final String MONKEY = "Monkey Blur";
   public static final String PHOSPHOR = "Phosphor Blur";
   public static final String MOULBERRY = "Moulberry Blur";
   private static C217 f1233;
   private final C52 f1234 = new C52("Blur Mode", "Phosphor Blur", "Monkey Blur", "Phosphor Blur", "Moulberry Blur");
   private final C60 f1235 = new C60("Blur Strength", 3.0, 10.0, 1.0, 1.0);
   private final C200 f1236 = new C200();
   private final C208 f1237 = new C208();
   private final C412 f1238 = new C412();
   private String f1239;

   public C217() {
      super("Motion Blur", C16.RENDER, "Blends consecutive frames to make movement appear smoother");
      f1233 = this;
      this.addSettings(this.f1234, this.f1235);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.f1239 = null;
   }

   @Override
   public void onDisable() {
      this.m1045();
      super.onDisable();
   }

   @Override
   public void onWorldEvent(C102 var1) {
      if (var1 instanceof C102.Load) {
         this.m1045();
      }
   }

   private void m1044() {
      String var1 = this.f1234.getMode();
      if (!var1.equals(this.f1239)) {
         this.m1045();
         this.f1239 = var1;
      }

      if ("Phosphor Blur".equals(this.f1239)) {
         this.f1237.ensureLoaded(phosphorWeight(this.f1235.getValue()));
      }
   }

   private void m1045() {
      this.f1236.cleanup();
      this.f1237.cleanup();
      this.f1238.cleanup();
      this.f1239 = null;
   }

   private static C217 m1046() {
      return f1233 != null && f1233.isEnabled() ? f1233 : null;
   }

   public static void beginWorldFrame() {
      C217 var0 = m1046();
      if (var0 != null) {
         var0.m1044();
         if ("Monkey Blur".equals(var0.f1239)) {
            var0.f1236.startFrame();
         }
      }
   }

   public static void captureCamera(float var0) {
      C217 var1 = m1046();
      if (var1 != null && "Monkey Blur".equals(var1.f1239)) {
         var1.f1236.captureCamera(var0);
      }
   }

   public static void endWorldFrame() {
      C217 var0 = m1046();
      if (var0 != null && "Monkey Blur".equals(var0.f1239)) {
         var0.f1236.endFrame((float)var0.f1235.getValue().doubleValue());
      }
   }

   public static void endMoulberryFrame() {
      C217 var0 = m1046();
      if (var0 != null) {
         var0.m1044();
         if ("Moulberry Blur".equals(var0.f1239)) {
            var0.f1238.render(moulberryOpacity(var0.f1235.getValue()));
         }
      }
   }

   public static void renderPhosphor(float var0) {
      C217 var1 = m1046();
      if (var1 != null && "Phosphor Blur".equals(var1.f1239)) {
         var1.f1237.render(var0);
      }
   }

   public static void onFramebufferBound(Framebuffer var0) {
      C217 var1 = m1046();
      if (var1 != null && "Monkey Blur".equals(var1.f1239)) {
         var1.f1236.onFramebufferBound(var0);
      }
   }

   public static void onResize(int var0, int var1) {
      if (f1233 != null) {
         f1233.f1236.onResize();
         f1233.f1238.cleanup();
         f1233.f1237.resize(var0, var1);
      }
   }

   public static boolean isPhosphorActive() {
      return f1233 != null && f1233.f1237.isActive();
   }

   public static ShaderGroup getPhosphorShader() {
      return f1233 == null ? null : f1233.f1237.getShaderGroup();
   }

   public static void reloadShader() {
      if (f1233 != null) {
         f1233.m1045();
      }
   }

   static float phosphorWeight(double var0) {
      return Math.max(Math.min(1.0F - (float)var0 / 10.0F + 0.1F, 1.0F), 0.1F);
   }

   static float moulberryOpacity(double var0) {
      return Math.min(0.1F + (float)var0 * 0.1F, 0.9F);
   }
}
