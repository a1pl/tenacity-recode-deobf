package dev.tenacity.module.impl.display;


import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.ui.clickguis.modern.ModernClickGui;
import dev.tenacity.utils.render.blur.KawaseBloom;
import dev.tenacity.utils.render.blur.KawaseBlur;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;

public class PostProcessing extends Module {
    public final BooleanSetting blur = new BooleanSetting("Blur", true);
    private final NumberSetting f1276 = new NumberSetting("Blur Iterations", 2.0, 8.0, 1.0, 1.0);
    private final NumberSetting f1277 = new NumberSetting("Blur Offset", 3.0, 10.0, 1.0, 1.0);
    private final BooleanSetting f1278 = new BooleanSetting("Bloom", true);
    public static MultipleBoolSetting glowOptions = new MultipleBoolSetting(
        "Glow Options",
        new BooleanSetting("Arraylist", true),
        new BooleanSetting("ClickGui", false),
        new BooleanSetting("Watermark", true),
        new BooleanSetting("Statistics", true),
        new BooleanSetting("Radar", true),
        new BooleanSetting("TargetHud", true),
        new BooleanSetting("Spotify", true),
        new BooleanSetting("Notifications", false),
        new BooleanSetting("Keystrokes", false)
    );
    private final NumberSetting f1279 = new NumberSetting("Bloom Iterations", 3.0, 8.0, 1.0, 1.0);
    private final NumberSetting f1280 = new NumberSetting("Bloom Offset", 1.0, 10.0, 1.0, 1.0);
    private String f1281;
    private Framebuffer f1282 = new Framebuffer(1, 1, false);

    public PostProcessing() {
        super("PostProcessing", Category.RENDER, "blurs shit");
        this.f1279.addParent(this.f1278, ParentAttribute.BOOLEAN_CONDITION);
        this.f1280.addParent(this.f1278, ParentAttribute.BOOLEAN_CONDITION);
        glowOptions.addParent(this.f1278, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(this.blur, this.f1276, this.f1277, this.f1278, glowOptions, this.f1279, this.f1280);
    }

    public void stuffToBlur(boolean par0) {
        ScaledResolution var2 = new ScaledResolution(mc);
        if (mc.currentScreen instanceof GuiChat) {
            Gui.drawRect2(
                2.0,
                var2.getScaledHeight() - 14.0F * GuiChat.openingAnimation.getOutput().floatValue(),
                var2.getScaledWidth() - 4,
                12.0,
                Color.BLACK.getRGB()
            );
        }

        if (mc.currentScreen == ClickGUIMod.dropdownClickGui) {
            ClickGUIMod.dropdownClickGui.renderEffects();
        }

        if (mc.currentScreen == ClickGUIMod.dropdownClickGui
            || mc.currentScreen == ClickGUIMod.modernClickGui
            || mc.currentScreen == ClickGUIMod.compactClickgui) {
            Client.INSTANCE.getSideGui().drawForEffects(par0);
            Client.INSTANCE.getSearchBar().drawEffects();
        }

        RenderUtil.resetColor();
        mc.ingameGUI.getChatGUI().renderChatBox();
        RenderUtil.resetColor();
        mc.ingameGUI.renderScoreboardBlur(var2);
        RenderUtil.resetColor();
        NotificationsMod var3 = Client.INSTANCE.getModuleCollection().getModule(NotificationsMod.class);
        if (var3.isEnabled()) {
            var3.renderEffects(glowOptions.getSetting("Notifications").isEnabled());
        }

        if (par0 && mc.currentScreen instanceof ModernClickGui) {
            ClickGUIMod.modernClickGui.drawBigRect();
        }
    }

    public void blurScreen() {
        if (this.enabled) {
            if (this.blur.isEnabled()) {
                this.f1282 = RenderUtil.createFrameBuffer(this.f1282);
                this.f1282.framebufferClear();
                this.f1282.bindFramebuffer(false);
                Client.INSTANCE.getEventProtocol().handleEvent(new ShaderEvent(false, glowOptions));
                this.stuffToBlur(false);
                this.f1282.unbindFramebuffer();
                KawaseBlur.renderBlur(
                    this.f1282.framebufferTexture, this.f1276.getValue().intValue(), this.f1277.getValue().intValue()
                );
            }

            if (this.f1278.isEnabled()) {
                this.f1282 = RenderUtil.createFrameBuffer(this.f1282);
                this.f1282.framebufferClear();
                this.f1282.bindFramebuffer(false);
                Client.INSTANCE.getEventProtocol().handleEvent(new ShaderEvent(true, glowOptions));
                this.stuffToBlur(true);
                this.f1282.unbindFramebuffer();
                KawaseBloom.renderBlur(
                    this.f1282.framebufferTexture, this.f1279.getValue().intValue(), this.f1280.getValue().intValue()
                );
            }
        }
    }
}
