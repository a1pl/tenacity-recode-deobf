package dev.tenacity.module.impl.display;


import dev.tenacity.utils.font.AbstractFontRenderer;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.font.CustomFont;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import net.minecraft.client.settings.KeyBinding;
import org.lwjglx.input.Keyboard;

public class Keystrokes extends Module {
    private final NumberSetting f882 = new NumberSetting("Offset", 3.0, 10.0, 2.5, 0.5);
    private final NumberSetting f883 = new NumberSetting("Size", 25.0, 35.0, 15.0, 1.0);
    private static final NumberSetting f884 = new NumberSetting("Opacity", 0.5, 1.0, 0.0, 0.05);
    private static final NumberSetting f885 = new NumberSetting("Radius", 3.0, 17.5, 1.0, 0.5);
    private final Dragging f886 = Client.INSTANCE.createDrag(this, "keystrokes", 10.0F, 300.0F);
    private Keystrokes.Button f887;
    private Keystrokes.Button f888;
    private Keystrokes.Button f889;
    private Keystrokes.Button f890;
    private Keystrokes.Button f891;

    public Keystrokes() {
        super("Keystrokes", Category.RENDER, "Shows keystrokes");
        this.addSettings(this.f883, this.f882, f884, f885);
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        if (this.f887 != null) {
            float var2 = this.f882.getValue().floatValue();
            float var3 = this.f886.getX();
            float var4 = this.f886.getY();
            float var5 = this.f886.getWidth();
            float var6 = this.f886.getHeight();
            float var7 = this.f883.getValue().floatValue();
            float var8 = var7 + var2;
            this.f887.renderForEffects(var3 + var5 / 2.0F - var7 / 2.0F, var4, var7, par0);
            this.f888.renderForEffects(var3, var4 + var8, var7, par0);
            this.f889.renderForEffects(var3 + var8, var4 + var8, var7, par0);
            this.f890.renderForEffects(var3 + var8 * 2.0F, var4 + var8, var7, par0);
            this.f891.renderForEffects(var3, var4 + var8 * 2.0F, var5, var7, par0);
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        float var2 = this.f882.getValue().floatValue();
        this.f886.setHeight((float)((this.f883.getValue() + var2) * 3.0) - var2);
        this.f886.setWidth((float)((this.f883.getValue() + var2) * 3.0) - var2);
        if (this.f887 == null) {
            this.f887 = new Keystrokes.Button(mc.gameSettings.keyBindForward);
            this.f888 = new Keystrokes.Button(mc.gameSettings.keyBindLeft);
            this.f889 = new Keystrokes.Button(mc.gameSettings.keyBindBack);
            this.f890 = new Keystrokes.Button(mc.gameSettings.keyBindRight);
            this.f891 = new Keystrokes.Button(mc.gameSettings.keyBindJump);
        }

        float var3 = this.f886.getX();
        float var4 = this.f886.getY();
        float var5 = this.f886.getWidth();
        float var6 = this.f886.getHeight();
        float var7 = this.f883.getValue().floatValue();
        if (HUDMod.customFont.isEnabled()) {
            Keystrokes.Button.f1012 = tenacityFont22;
        } else {
            Keystrokes.Button.f1012 = mc.fontRendererObj;
        }

        float var8 = var7 + var2;
        this.f887.render(var3 + var5 / 2.0F - var7 / 2.0F, var4, var7);
        this.f888.render(var3, var4 + var8, var7);
        this.f889.render(var3 + var8, var4 + var8, var7);
        this.f890.render(var3 + var8 * 2.0F, var4 + var8, var7);
        this.f891.render(var3, var4 + var8 * 2.0F, var5, var7);
    }

    public static class Button {
        private static AbstractFontRenderer f1012;
        private final KeyBinding f1013;
        private final Animation f1014 = new EaseOutExpo(125, 1.0);

        public Button(KeyBinding par0) {
            this.f1013 = par0;
        }

        public void renderForEffects(float par0, float par1, float par2, ShaderEvent par3) {
            this.renderForEffects(par0, par1, par2, par2, par3);
        }

        public void renderForEffects(float par0, float par1, float par2, float par3, ShaderEvent par4) {
            Color var6 = Color.BLACK;
            if (par4.getBloomOptions().getSetting("Keystrokes").isEnabled()) {
                var6 = ColorUtil.interpolateColorC(Color.BLACK, Color.WHITE, this.f1014.getOutput().floatValue());
            }

            RoundedUtil.drawRound(par0, par1, par2, par3, Keystrokes.f885.getValue().floatValue(), var6);
        }

        public void render(float par0, float par1, float par2) {
            this.render(par0, par1, par2, par2);
        }

        public void render(float par0, float par1, float par2, float par3) {
            Color var5 = ColorUtil.applyOpacity(Color.BLACK, Keystrokes.f884.getValue().floatValue());
            this.f1014.setDirection(this.f1013.isKeyDown() ? Direction.FORWARDS : Direction.BACKWARDS);
            RoundedUtil.drawRound(par0, par1, par2, par3, Keystrokes.f885.getValue().floatValue(), var5);
            float var6 = f1012 instanceof CustomFont ? 0.0F : 0.5F;
            int var7 = f1012 instanceof CustomFont ? 0 : 1;
            f1012.drawCenteredString(
                Keyboard.getKeyName(this.f1013.getKeyCode()),
                par0 + par2 / 2.0F + var6,
                par1 + par3 / 2.0F - f1012.getHeight() / 2.0F + var7,
                Color.WHITE
            );
            if (!this.f1014.finished(Direction.BACKWARDS)) {
                float var8 = this.f1014.getOutput().floatValue();
                Color var9 = ColorUtil.applyOpacity(Color.WHITE, 0.5F * var8);
                RenderUtil.scaleStart(par0 + par2 / 2.0F, par1 + par3 / 2.0F, var8);
                float var10 = par3 / 2.0F - Keystrokes.f885.getValue().floatValue();
                RoundedUtil.drawRound(par0, par1, par2, par3, par3 / 2.0F - var10 * var8, var9);
                RenderUtil.scaleEnd();
            }
        }
    }
}
