package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.ui.notifications.NotificationManager;
import dev.tenacity.ui.notifications.NotificationType;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.event.impl.render.RenderModelEvent;
import dev.tenacity.utils.render.ESPUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.ShaderUtil;
import dev.tenacity.module.impl.display.PostProcessing;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;

public class EntityEffects extends Module {
    private final MultipleBoolSetting f1608 = new MultipleBoolSetting(
        "Valid Entities", new BooleanSetting("Players", true), new BooleanSetting("Animals", true), new BooleanSetting("Mobs", true)
    );
    private final BooleanSetting f1609 = new BooleanSetting("Blur", true);
    private final BooleanSetting f1610 = new BooleanSetting("Bloom", true);
    private final BooleanSetting f1611 = new BooleanSetting("Black Bloom", true);
    private Framebuffer f1612 = new Framebuffer(1, 1, false);
    private final List<Entity> f1613 = new ArrayList<>();

    public EntityEffects() {
        super("Entity Effects", Category.RENDER, "Very unnecessary blur of entities");
        this.f1611.addParent(this.f1610, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(this.f1608, this.f1609, this.f1610, this.f1611);
    }

    @Override
    public void onEnable() {
        if (Client.INSTANCE.isEnabled(PostProcessing.class)) {
            super.onEnable();
        } else {
            NotificationManager.post(NotificationType.WARNING, "Error", "Post Processing is not enabled");
            this.toggleSilent();
        }
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        this.f1613.clear();

        for (Entity var3 : mc.theWorld.loadedEntityList) {
            if (this.m1404(var3) && ESPUtil.isInView(var3)) {
                this.f1613.add(var3);
            }
        }
    }

    @Override
    public void onRenderModelEvent(RenderModelEvent par0) {
        if (par0.isPost() && this.f1613.contains(par0.getEntity())) {
            this.f1612.bindFramebuffer(false);
            RenderUtil.resetColor();
            GlStateManager.enableCull();
            GlowESP.renderGlint = false;
            par0.drawModel();
            par0.drawLayers();
            GlowESP.renderGlint = true;
            GlStateManager.disableCull();
            mc.getFramebuffer().bindFramebuffer(false);
        }
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        if (par0.isBloom() ? this.f1610.isEnabled() : this.f1609.isEnabled()) {
            RenderUtil.setAlphaLimit(0.0F);
            RenderUtil.resetColor();
            GLUtil.startBlend();
            if (par0.isBloom() && this.f1611.isEnabled()) {
                RenderUtil.color(Color.BLACK.getRGB());
            }

            RenderUtil.bindTexture(this.f1612.framebufferTexture);
            ShaderUtil.drawQuads();
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        this.f1612 = RenderUtil.createFrameBuffer(this.f1612);
        this.f1612.framebufferClear();
        mc.getFramebuffer().bindFramebuffer(true);
    }

    private boolean m1404(Entity par0) {
        if (par0.isDead || par0.isInvisible()) {
            return false;
        } else if (this.f1608.getSetting("Players").isEnabled() && par0 instanceof EntityPlayer) {
            return par0 == mc.thePlayer
                ? mc.gameSettings.thirdPersonView != 0
                : !par0.getDisplayName().getUnformattedText().contains("[NPC");
        } else {
            return this.f1608.getSetting("Animals").isEnabled() && par0 instanceof EntityAnimal
                ? true
                : this.f1608.getSetting("mobs").isEnabled() && par0 instanceof EntityMob;
        }
    }
}
