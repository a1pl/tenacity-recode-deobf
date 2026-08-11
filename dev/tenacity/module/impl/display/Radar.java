package dev.tenacity.module.impl.display;


import dev.tenacity.event.impl.render.ShaderEvent;
import dev.tenacity.utils.misc.MathUtils;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.Client;
import dev.tenacity.utils.objects.Dragging;
import dev.tenacity.utils.objects.GradientColorWheel;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.utils.render.RoundedUtil;
import dev.tenacity.utils.render.StencilUtil;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.MultipleBoolSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;

public class Radar extends Module {
    public final NumberSetting size = new NumberSetting("Size", 90.0, 125.0, 75.0, 1.0);
    private final ColorSetting f2328 = new ColorSetting("Player Color", Color.RED);
    private final ColorSetting f2329 = new ColorSetting("Mob Color", Color.ORANGE);
    private final ColorSetting f2330 = new ColorSetting("Animal Color", Color.BLUE);
    private final ColorSetting f2331 = new ColorSetting("Item Color", Color.YELLOW);
    public final MultipleBoolSetting targets = new MultipleBoolSetting(
        "Entities",
        new BooleanSetting("Players", true),
        new BooleanSetting("Mobs", true),
        new BooleanSetting("Animals", true),
        new BooleanSetting("Items", true)
    );
    public final Dragging drag = Client.INSTANCE.createDrag(this, "radar", 5.0F, 40.0F);
    private final List<Entity> f2332 = new ArrayList<>();
    private final GradientColorWheel f2333 = new GradientColorWheel();

    public Radar() {
        super("Radar", Category.RENDER, "Shows entites on a gui");
        this.f2328.addParent(this.targets, par0 -> par0.getSetting("Players").isEnabled());
        this.f2329.addParent(this.targets, par0 -> par0.getSetting("Mobs").isEnabled());
        this.f2330.addParent(this.targets, par0 -> par0.getSetting("Animals").isEnabled());
        this.f2331.addParent(this.targets, par0 -> par0.getSetting("Items").isEnabled());
        this.addSettings(
            this.targets,
            this.f2333.createModeSetting("Color Mode"),
            this.f2333.getColorSetting(),
            this.size,
            this.f2328,
            this.f2329,
            this.f2330,
            this.f2331
        );
    }

    @Override
    public void onShaderEvent(ShaderEvent par0) {
        float var2 = this.drag.getX();
        float var3 = this.drag.getY();
        float var4 = this.size.getValue().floatValue();
        float var5 = var2 + var4 / 2.0F;
        float var6 = var3 + var4 / 2.0F;
        if (par0.getBloomOptions().getSetting("Radar").isEnabled()) {
            RoundedUtil.drawGradientRound(
                var2,
                var3,
                var4,
                var4,
                6.0F,
                this.f2333.getColor1(),
                this.f2333.getColor4(),
                this.f2333.getColor2(),
                this.f2333.getColor3()
            );
        } else {
            RoundedUtil.drawRound(var2, var3, var4, var4, 6.0F, Color.BLACK);
        }
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        this.getEntities();
        float var2 = this.drag.getX();
        float var3 = this.drag.getY();
        float var4 = this.size.getValue().floatValue();
        float var5 = var2 + var4 / 2.0F;
        float var6 = var3 + var4 / 2.0F;
        this.drag.setWidth(var4);
        this.drag.setHeight(var4);
        Color var7 = new Color(255, 255, 255, 180);
        this.f2333.setColors();
        float var8 = 0.85F;
        RoundedUtil.drawGradientRound(
            var2,
            var3,
            var4,
            var4,
            6.0F,
            ColorUtil.applyOpacity(this.f2333.getColor1(), var8),
            ColorUtil.applyOpacity(this.f2333.getColor4(), var8),
            ColorUtil.applyOpacity(this.f2333.getColor2(), var8),
            ColorUtil.applyOpacity(this.f2333.getColor3(), var8)
        );
        Gui.drawRect2(var2 - 1.0F, var3 + (var4 / 2.0F - 0.5), var4 + 2.0F, 1.0, var7.getRGB());
        Gui.drawRect2(var2 + (var4 / 2.0F - 0.5), var3 - 1.0F, 1.0, var4 + 2.0F, var7.getRGB());
        StencilUtil.initStencilToWrite();
        RenderUtil.renderRoundedRect(var2, var3, var4, var4, 6.0F, -1);
        StencilUtil.readStencilBuffer(1);
        GLUtil.startRotate(var5, var6, mc.thePlayer.rotationYaw);

        for (Entity var10 : this.f2332) {
            double var11 = MathUtils.interpolate(var10.prevPosX, var10.posX, mc.timer.renderPartialTicks)
                - MathUtils.interpolate(mc.thePlayer.prevPosX, mc.thePlayer.posX, mc.timer.renderPartialTicks);
            double var13 = MathUtils.interpolate(var10.prevPosZ, var10.posZ, mc.timer.renderPartialTicks)
                - MathUtils.interpolate(mc.thePlayer.prevPosZ, mc.thePlayer.posZ, mc.timer.renderPartialTicks);
            if (var11 + var13 < var4 / 2.0F) {
                float var15 = (float)(var5 - var11);
                float var16 = (float)(var6 - var13);
                RoundedUtil.drawRound(var15, var16, 3.0F, 3.0F, 1.0F, this.getColor(var10));
            }
        }

        GLUtil.endRotate();
        StencilUtil.uninitStencilBuffer();
    }

    public Color getColor(Entity par0) {
        Color var2 = Color.WHITE;
        if (par0 instanceof EntityPlayer) {
            var2 = this.f2328.getColor();
        }

        if (par0 instanceof EntityMob || par0 instanceof EntityWaterMob) {
            var2 = this.f2329.getColor();
        }

        if (par0 instanceof EntityAnimal) {
            var2 = this.f2330.getColor();
        }

        if (par0 instanceof EntityItem) {
            var2 = this.f2331.getColor();
        }

        return var2;
    }

    public void getEntities() {
        this.f2332.clear();

        for (Entity var2 : mc.theWorld.loadedEntityList) {
            if (var2 instanceof EntityPlayer
                && this.targets.getSetting("Players").isEnabled()
                && var2 != mc.thePlayer
                && !var2.isInvisible()) {
                this.f2332.add(var2);
            }

            if ((var2 instanceof EntityMob || var2 instanceof EntityWaterMob)
                && this.targets.getSetting("Mobs").isEnabled()) {
                this.f2332.add(var2);
            }

            if (var2 instanceof EntityAnimal && this.targets.getSetting("Animals").isEnabled()) {
                this.f2332.add(var2);
            }

            if (var2 instanceof EntityItem && this.targets.getSetting("Items").isEnabled()) {
                this.f2332.add(var2);
            }
        }
    }
}
