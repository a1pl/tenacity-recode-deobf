package dev.tenacity.module.impl.display;


import dev.tenacity.utils.misc.FakeIDCard;
import dev.tenacity.event.impl.render.PreRenderEvent;
import dev.tenacity.event.impl.render.Render3DEvent;
import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.tuples.Pair;
import dev.tenacity.module.impl.display.targethud.TargetHUD;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.module.impl.display.targethud.AutoDoxTargetHUD;
import dev.tenacity.module.impl.display.targethud.RiseTargetHUD;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.objects.GradientColorWheel;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.ESPUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.impl.combat.KillAura;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import java.awt.Color;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjglx.util.vector.Vector4f;

public class TargetHUDMod extends Module {
    private final ModeSetting f0 = new ModeSetting(
        "Mode",
        "Tenacity",
        "Tenacity",
        "Old Tenacity",
        "Rise",
        "Exhibition",
        "Auto-Dox",
        "Akrien",
        "Astolfo",
        "Novoline",
        "Opal",
        "New Tenacity",
        "OldNovoline"
    );
    private final BooleanSetting f1 = new BooleanSetting("Track Target", false);
    private final ModeSetting f2 = new ModeSetting("Tracking Mode", "Middle", "Middle", "Top", "Left", "Right");
    public static boolean renderLayers = true;
    private final GradientColorWheel f3 = new GradientColorWheel();
    private EntityLivingBase f4;
    private final Dragging f5 = Client.INSTANCE.createDrag(this, "targetHud", 300.0F, 300.0F);
    private final Animation f6 = new EaseOutExpo(175, 0.5);
    private KillAura f7;
    private Vector4f f8;

    public TargetHUDMod() {
        super("TargetHUD", Category.RENDER, "Displays info about the KillAura target");
        this.f2.addParent(this.f1, ParentAttribute.BOOLEAN_CONDITION);
        this.addSettings(
            this.f0, this.f1, this.f2, this.f3.createModeSetting("Color Mode", "Dark"), this.f3.getColorSetting()
        );
        TargetHUD.init();
    }

    @Override
    public void onRender3DEvent(Render3DEvent par0) {
        if (this.f1.isEnabled() && this.f4 != null) {
            for (Entity var3 : mc.theWorld.loadedEntityList) {
                if (var3 instanceof EntityLivingBase) {
                    EntityLivingBase var4 = (EntityLivingBase)var3;
                    if (this.f4.equals(var4)) {
                        this.f8 = ESPUtil.getEntityPositionsOn2D(var3);
                    }
                }
            }
        }
    }

    @Override
    public void onPreRenderEvent(PreRenderEvent par0) {
        TargetHUD var2 = TargetHUD.get(this.f0.getMode());
        this.f5.setWidth(var2.getWidth());
        this.f5.setHeight(var2.getHeight());
        if (this.f7 == null) {
            this.f7 = (KillAura)Client.INSTANCE.getModuleCollection().get(KillAura.class);
        }

        AutoDoxTargetHUD var3 = TargetHUD.get(AutoDoxTargetHUD.class);
        if (!(mc.currentScreen instanceof GuiChat)) {
            if (!this.f7.isEnabled()) {
                this.f6.setDirection(Direction.BACKWARDS);
                if (this.f6.finished(Direction.BACKWARDS)) {
                    var3.doxMap.clear();
                }
            }

            if (this.f4 == null && KillAura.target != null) {
                this.f4 = KillAura.target;
                this.f6.setDirection(Direction.FORWARDS);
                if (!var3.doxMap.containsKey(this.f4)) {
                    var3.doxMap.put(this.f4, new FakeIDCard(this.f4));
                }
            } else if (KillAura.target == null || this.f4 != KillAura.target) {
                this.f6.setDirection(Direction.BACKWARDS);
            }

            if (this.f6.finished(Direction.BACKWARDS)) {
                TargetHUD.get(RiseTargetHUD.class).particles.clear();
                this.f4 = null;
            }
        } else {
            this.f6.setDirection(Direction.FORWARDS);
            this.f4 = mc.thePlayer;
            if (!var3.doxMap.containsKey(this.f4)) {
                var3.doxMap.put(this.f4, var3.thePlayerDox);
            }
        }

        if (this.f4 != null) {
            this.f3.setColorsForMode("Dark", ColorUtil.brighter(new Color(30, 30, 30), 0.65F));
            this.f3.setColors();
            var2.setColorWheel(this.f3);
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        this.setSuffix(this.f0.getMode());
        boolean var2 = this.f1.isEnabled() && this.f8 != null && this.f4 != mc.thePlayer;
        TargetHUD var3 = TargetHUD.get(this.f0.getMode());
        if (this.f4 != null) {
            float var4 = 1.0F;
            float var5 = this.f5.getX();
            float var6 = this.f5.getY();
            if (var2) {
                float var7 = (this.f8.getZ() - this.f8.getX()) * 1.4F;
                var4 = Math.min(1.0F, var7 / var3.getWidth());
                Pair var8 = this.m0();
                var5 = (Float)var8.getFirst();
                var6 = (Float)var8.getSecond();
            }

            RenderUtil.scaleStart(
                var5 + this.f5.getWidth() / 2.0F,
                var6 + this.f5.getHeight() / 2.0F,
                (float)(0.5 + this.f6.getOutput().floatValue()) * var4
            );
            float var9 = Math.min(1.0F, this.f6.getOutput().floatValue() * 2.0F);
            var3.render(var5, var6, var9, this.f4);
            RenderUtil.scaleEnd();
        }
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        float var2 = this.f5.getX();
        float var3 = this.f5.getY();
        float var4 = 1.0F;
        TargetHUD var5 = TargetHUD.get(this.f0.getMode());
        if (this.f1.isEnabled() && this.f8 != null && this.f4 != mc.thePlayer) {
            Pair var6 = this.m0();
            var2 = (Float)var6.getFirst();
            var3 = (Float)var6.getSecond();
            float var7 = (this.f8.getZ() - this.f8.getX()) * 1.4F;
            var4 = Math.min(1.0F, var7 / var5.getWidth());
        }

        if (this.f4 != null) {
            boolean var8 = par0.getBloomOptions().getSetting("TargetHud").isEnabled();
            RenderUtil.scaleStart(
                var2 + this.f5.getWidth() / 2.0F,
                var3 + this.f5.getHeight() / 2.0F,
                (float)(0.5 + this.f6.getOutput().floatValue()) * var4
            );
            float var9 = Math.min(1.0F, this.f6.getOutput().floatValue() * 2.0F);
            var5.renderEffects(var2, var3, var9, var8);
            RenderUtil.scaleEnd();
        }
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.f4 = null;
    }

    private Pair<Float, Float> m0() {
        new ScaledResolution(mc);
        float var2 = this.f5.getWidth();
        float var3 = this.f5.getHeight();
        float var4 = this.f8.getX();
        float var5 = this.f8.getY();
        float var6 = this.f8.getZ() - this.f8.getX();
        float var7 = this.f8.getW() - this.f8.getY();
        float var8 = var4 + var6 / 2.0F - var2 / 2.0F;
        float var9 = var5 + var7 / 2.0F - var3 / 2.0F;
        switch (this.f2.getMode()) {
            case "Middle":
                return Pair.of(var8, var9);
            case "Top":
                return Pair.of(var8, var5 - (var3 / 2.0F + var3 / 4.0F));
            case "Left":
                return Pair.of(var4 - (var2 / 2.0F + var2 / 4.0F), var9);
            default:
                return Pair.of(var4 + var6 - var2 / 4.0F, var9);
        }
    }
}
