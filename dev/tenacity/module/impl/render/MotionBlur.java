package dev.tenacity.module.impl.render;


import dev.tenacity.utils.render.MotionBlurFrame;
import dev.tenacity.utils.render.MotionBlurRenderer;
import dev.tenacity.utils.client.addons.mobends.client.model.ModelBoxBends;
import dev.tenacity.module.Category;
import dev.tenacity.event.impl.game.WorldEvent;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;

public class MotionBlur extends Module {
    public static final String MONKEY = "Monkey Blur";
    public static final String PHOSPHOR = "Phosphor Blur";
    public static final String MOULBERRY = "Moulberry Blur";
    private static MotionBlur f1286;
    private final ModeSetting f1287 = new ModeSetting("Blur Mode", "Phosphor Blur", "Monkey Blur", "Phosphor Blur", "Moulberry Blur");
    private final NumberSetting f1288 = new NumberSetting("Blur Strength", 3.0, 10.0, 1.0, 1.0);
    private final MotionBlurRenderer f1289 = new MotionBlurRenderer();
    private final ModelBoxBends f1290 = new ModelBoxBends();
    private final MotionBlurFrame f1291 = new MotionBlurFrame();
    private String f1292;

    public MotionBlur() {
        super("Motion Blur", Category.RENDER, "Blends consecutive frames to make movement appear smoother");
        f1286 = this;
        this.addSettings(this.f1287, this.f1288);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.f1292 = null;
    }

    @Override
    public void onDisable() {
        this.m1083();
        super.onDisable();
    }

    @Override
    public void onWorldEvent(WorldEvent par0) {
        if (par0 instanceof WorldEvent.Load) {
            this.m1083();
        }
    }

    private void m1082() {
        String var1 = this.f1287.getMode();
        if (!var1.equals(this.f1292)) {
            this.m1083();
            this.f1292 = var1;
        }

        if ("Phosphor Blur".equals(this.f1292)) {
            this.f1290.ensureLoaded(phosphorWeight(this.f1288.getValue()));
        }
    }

    private void m1083() {
        this.f1289.cleanup();
        this.f1290.cleanup();
        this.f1291.cleanup();
        this.f1292 = null;
    }

    private static MotionBlur m1084() {
        return f1286 != null && f1286.isEnabled() ? f1286 : null;
    }

    public static void beginWorldFrame() {
        MotionBlur var0 = m1084();
        if (var0 != null) {
            var0.m1082();
            if ("Monkey Blur".equals(var0.f1292)) {
                var0.f1289.startFrame();
            }
        }
    }

    public static void captureCamera(float par0) {
        MotionBlur var1 = m1084();
        if (var1 != null && "Monkey Blur".equals(var1.f1292)) {
            var1.f1289.captureCamera(par0);
        }
    }

    public static void endWorldFrame() {
        MotionBlur var0 = m1084();
        if (var0 != null && "Monkey Blur".equals(var0.f1292)) {
            var0.f1289.endFrame((float)var0.f1288.getValue().doubleValue());
        }
    }

    public static void endMoulberryFrame() {
        MotionBlur var0 = m1084();
        if (var0 != null) {
            var0.m1082();
            if ("Moulberry Blur".equals(var0.f1292)) {
                var0.f1291.render(moulberryOpacity(var0.f1288.getValue()));
            }
        }
    }

    public static void renderPhosphor(float par0) {
        MotionBlur var1 = m1084();
        if (var1 != null && "Phosphor Blur".equals(var1.f1292)) {
            var1.f1290.render(par0);
        }
    }

    public static void onFramebufferBound(Framebuffer par0) {
        MotionBlur var1 = m1084();
        if (var1 != null && "Monkey Blur".equals(var1.f1292)) {
            var1.f1289.onFramebufferBound(par0);
        }
    }

    public static void onResize(int par0, int par1) {
        if (f1286 != null) {
            f1286.f1289.onResize();
            f1286.f1291.cleanup();
            f1286.f1290.resize(par0, par1);
        }
    }

    public static boolean isPhosphorActive() {
        return f1286 != null && f1286.f1290.isActive();
    }

    public static ShaderGroup getPhosphorShader() {
        return f1286 == null ? null : f1286.f1290.getShaderGroup();
    }

    public static void reloadShader() {
        if (f1286 != null) {
            f1286.m1083();
        }
    }

    static float phosphorWeight(double par0) {
        return Math.max(Math.min(1.0F - (float)par0 / 10.0F + 0.1F, 1.0F), 0.1F);
    }

    static float moulberryOpacity(double par0) {
        return Math.min(0.1F + (float)par0 * 0.1F, 0.9F);
    }
}
