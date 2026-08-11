package dev.tenacity.module.impl.render;


import dev.tenacity.event.impl.player.AttackEvent;
import dev.tenacity.utils.animations.impl.EaseOutExpo;
import dev.tenacity.utils.render.LockedResolution;
import dev.tenacity.module.Category;
import dev.tenacity.utils.animations.Animation;
import dev.tenacity.utils.animations.Direction;
import dev.tenacity.utils.client.addons.rise.Location;
import dev.tenacity.utils.misc.SoundUtils;
import dev.tenacity.utils.render.ColorUtil;
import dev.tenacity.utils.render.GLUtil;
import dev.tenacity.utils.render.RenderUtil;
import dev.tenacity.module.impl.display.HUDMod;
import dev.tenacity.module.Module;
import dev.tenacity.module.settings.ParentAttribute;
import dev.tenacity.module.settings.impl.BooleanSetting;
import dev.tenacity.module.settings.impl.ColorSetting;
import dev.tenacity.module.settings.impl.ModeSetting;
import dev.tenacity.module.settings.impl.NumberSetting;
import java.awt.Color;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class Hitmarkers extends Module {
    private final BooleanSetting f908 = new BooleanSetting("Play Sound", false);
    private final ModeSetting f909 = new ModeSetting("Sound", "Skeet", "Skeet");
    private final NumberSetting f910 = new NumberSetting("Volume", 0.75, 1.0, 0.0, 0.05);
    private final NumberSetting f911 = new NumberSetting("Spacing", 2.0, 10.0, 1.0, 0.5);
    private final NumberSetting f912 = new NumberSetting("Thickness", 2.0, 10.0, 1.0, 0.5);
    private final NumberSetting f913 = new NumberSetting("Length", 3.0, 10.0, 2.0, 0.5);
    private final BooleanSetting f914 = new BooleanSetting("Outline", true);
    private final ModeSetting f915 = new ModeSetting("Color Mode", "Sync", "Sync", "Custom");
    private final ColorSetting f916 = new ColorSetting("Hit Color", new Color(255, 200, 0));
    private final Animation f917 = new EaseOutExpo(200, 1.0);
    private final ResourceLocation f918 = new ResourceLocation("Tenacity/Sounds/skeethit.wav");
    private Entity f919;

    public Hitmarkers() {
        super("Hitmarkers", Category.RENDER, "Entity attack indicators");
        this.f909.addParent(this.f908, ParentAttribute.BOOLEAN_CONDITION);
        this.f910.addParent(this.f908, ParentAttribute.BOOLEAN_CONDITION);
        this.f916.addParent(this.f915, par0 -> par0.is("Custom"));
        this.addSettings(
            this.f908, this.f909, this.f910, this.f911, this.f912, this.f913, this.f914, this.f915, this.f916
        );
    }

    @Override
    public void onRender2DEvent(LockedResolution par0) {
        if (this.f917.finished(Direction.FORWARDS)) {
            this.f917.changeDirection();
        }

        Color var2 = this.f916.getColor();
        if (this.f915.is("Sync")) {
            var2 = HUDMod.getClientColors().getFirst();
        }

        var2 = ColorUtil.applyOpacity(var2, this.f917.getOutput().floatValue());
        if (this.f914.isEnabled()) {
            float var3 = 1.0F;
            this.m753(
                this.f911.getValue().floatValue() - 0.25F,
                this.f912.getValue().floatValue() + var3,
                this.f913.getValue().floatValue() + 0.5F,
                ColorUtil.applyOpacity(Color.BLACK, this.f917.getOutput().floatValue()).getRGB()
            );
        }

        this.m753(
            this.f911.getValue().floatValue(),
            this.f912.getValue().floatValue(),
            this.f913.getValue().floatValue(),
            var2.getRGB()
        );
    }

    @Override
    public void onAttackEvent(AttackEvent par0) {
        this.f917.setDirection(Direction.FORWARDS);
        if (this.f908.isEnabled()) {
            this.f919 = par0.getTargetEntity();
        }
    }

    @Override
    public void onMotionEvent(Location par0) {
        if (par0.isPre() && this.f908.isEnabled() && this.f919 != null && this.f919.hurtResistantTime == 19) {
            if (mc.thePlayer.getDistanceToEntity(this.f919) < 10.0F) {
                switch (this.f909.getMode()) {
                    case "Skeet":
                        SoundUtils.playSound(this.f918, this.f910.getValue().floatValue());
                }
            }

            this.f919 = null;
        }
    }

    private void m753(float par0, float par1, float par2, int par3) {
        ScaledResolution var5 = new ScaledResolution(mc);
        float var6 = var5.getScaledWidth() / 2.0F;
        float var7 = var5.getScaledHeight() / 2.0F;
        float var8 = var6 - par0;
        float var9 = var7 - par0 - 0.5F;
        this.m754(var8, var9, var8 - par2, var9 - par2, par1, par3);
        float var10 = var6 + par0 + 1.0F;
        float var11 = var7 - par0 - 0.5F;
        this.m754(var10, var11, var10 + par2, var11 - par2, par1, par3);
        float var12 = var6 - par0;
        float var13 = var7 + par0 + 0.5F;
        this.m754(var12, var13, var12 - par2, var13 + par2, par1, par3);
        float var14 = var6 + par0 + 1.0F;
        float var15 = var7 + par0 + 0.5F;
        this.m754(var14, var15, var14 + par2, var15 + par2, par1, par3);
    }

    private void m754(float par0, float par1, float par2, float par3, float par4, int par5) {
        RenderUtil.setAlphaLimit(0.0F);
        RenderUtil.resetColor();
        GLUtil.setup2DRendering();
        GL11.glLineWidth(par4);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        RenderUtil.color(par5);
        GL11.glBegin(3);
        GL11.glVertex2f(par0, par1);
        GL11.glVertex2f(par2, par3);
        GL11.glEnd();
        GL11.glDisable(2848);
        GLUtil.end2DRendering();
    }
}
